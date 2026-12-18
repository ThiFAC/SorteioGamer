# SorteioGamer

Aplicativo Android que guarda uma coleção pessoal de jogos e sorteia qual jogar.
Cada jogo tem nome, gênero, capa e nota de 1 a 5 estrelas. A tela inicial mostra
os últimos jogos jogados e a lista completa do acervo.

## Funcionalidades

- Cadastrar jogo com nome, gênero, capa (galeria) e nota de 1 a 5 estrelas
- Listar os jogos salvos e os últimos jogos jogados
- Sortear um jogo aleatório entre todos os cadastrados
- Excluir um jogo da lista
- Persistência local: os dados continuam disponíveis após fechar o app

## Tecnologias

- Kotlin
- Jetpack Compose (Material 3)
- Navigation Compose
- Room (SQLite) com KSP
- ViewModel + StateFlow
- Coil (exibição da capa)

## Estrutura

```text
SorteioGamer/
├── .gitignore
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── README.md
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
└── app/
    ├── build.gradle.kts
    ├── proguard-rules.pro
    └── src/
        └── main/
            ├── AndroidManifest.xml
            ├── java/com/example/sorteiogamer/
            │   ├── MainActivity.kt
            │   ├── data/
            │   │   ├── Game.kt
            │   │   ├── GameDao.kt
            │   │   └── AppDatabase.kt
            │   └── ui/
            │       ├── GameViewModel.kt
            │       ├── theme/
            │       │   └── Theme.kt
            │       └── screens/
            │           ├── GameListScreen.kt
            │           └── AddGameScreen.kt
            └── res/
                ├── drawable/
                ├── mipmap-anydpi-v26/
                ├── values/
                │   ├── colors.xml
                │   ├── strings.xml
                │   └── themes.xml
                └── xml/
                    ├── backup_rules.xml
                    └── data_extraction_rules.xml
```