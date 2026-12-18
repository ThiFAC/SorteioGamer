package com.example.sorteiogamer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sorteiogamer.data.AppDatabase
import com.example.sorteiogamer.ui.GameViewModel
import com.example.sorteiogamer.ui.screens.AddGameScreen
import com.example.sorteiogamer.ui.screens.GameListScreen
import com.example.sorteiogamer.ui.theme.SorteioGamerTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dao = AppDatabase.getInstance(this).gameDao()

        setContent {
            SorteioGamerTheme {
                val viewModel: GameViewModel = viewModel(
                    factory = GameViewModel.factory(dao)
                )
                SorteioGamerApp(viewModel)
            }
        }
    }
}

@Composable
fun SorteioGamerApp(viewModel: GameViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "lista") {

        composable("lista") {
            GameListScreen(
                viewModel = viewModel,
                onCreateGame = { navController.navigate("cadastro") }
            )
        }

        composable("cadastro") {
            AddGameScreen(
                viewModel = viewModel,
                onSaved = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }
    }
}