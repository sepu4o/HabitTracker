package ru.netology.myapplication.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ru.netology.myapplication.ui.components.HabitListScreen
import ru.netology.myapplication.ui.theme.components.AddHabitScreen
import ru.netology.myapplication.ui.theme.MyApplicationTheme
import ru.netology.myapplication.viewmodel.HabitViewModel

class MainActivity : ComponentActivity() {
    // Создаём ViewModel на уровне Activity, чтобы она была общей для обоих экранов
    private val viewModel: HabitViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                AppNavigation(viewModel)
            }
        }
    }
}

@Composable
fun AppNavigation(viewModel: HabitViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        // Экран 1: Список
        composable("list") {
            HabitListScreen(
                viewModel = viewModel,
                onAddHabitClick = { navController.navigate("add") }
            )
        }
        // Экран 2: Создание
        composable("add") {
            AddHabitScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}