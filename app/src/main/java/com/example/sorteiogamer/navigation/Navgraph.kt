package com.example.sorteiogamer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.sorteiogamer.ui.BibliotecaScreen
import com.example.sorteiogamer.ui.FormularioJogoScreen
import com.example.sorteiogamer.ui.SorteioScreen

object Rotas {
    const val BIBLIOTECA = "biblioteca"
    const val SORTEIO = "sorteio"
    const val FORMULARIO = "formulario?jogoId={jogoId}"

    fun formulario(jogoId: Long = 0L) = "formulario?jogoId=$jogoId"
}

@Composable
fun NavGraph() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Rotas.BIBLIOTECA) {

        composable(Rotas.BIBLIOTECA) {
            BibliotecaScreen(
                onNovoJogo = { nav.navigate(Rotas.formulario()) },
                onEditar = { id -> nav.navigate(Rotas.formulario(id)) },
                onIrParaSorteio = { nav.navigate(Rotas.SORTEIO) }
            )
        }

        composable(Rotas.SORTEIO) {
            SorteioScreen(onVoltar = { nav.popBackStack() })
        }

        composable(
            route = Rotas.FORMULARIO,
            arguments = listOf(
                navArgument("jogoId") {
                    type = NavType.LongType
                    defaultValue = 0L
                }
            )
        ) { entrada ->
            val jogoId = entrada.arguments?.getLong("jogoId") ?: 0L
            FormularioJogoScreen(
                jogoId = jogoId,
                onSalvar = { nav.popBackStack() },
                onCancelar = { nav.popBackStack() }
            )
        }
    }
}