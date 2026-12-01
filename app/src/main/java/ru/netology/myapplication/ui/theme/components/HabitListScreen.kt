package ru.netology.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ru.netology.myapplication.dto.Habit
import ru.netology.myapplication.ui.theme.components.HabitCard
import ru.netology.myapplication.viewmodel.HabitViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitListScreen(
    viewModel: HabitViewModel,
    onAddHabitClick: () -> Unit
) {
    // Подписываемся на изменения в ViewModel
    val habits by viewModel.habits.collectAsState()

    // Состояние для хранения привычки, которую хотим удалить (для диалога)
    var habitToDelete by remember { mutableStateOf<Habit?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Мои привычки") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddHabitClick) {
                Icon(Icons.Default.Add, contentDescription = "Добавить привычку")
            }
        }
    ) { paddingValues ->
        // LazyColumn для списка
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(habits, key = { it.id }) { habit ->
                // Обертка для свайпа (удаления)
                val dismissState = rememberSwipeToDismissBoxState(
                    confirmValueChange = {
                        if (it == SwipeToDismissBoxValue.EndToStart) {
                            // Вместо удаления сразу — запоминаем привычку и показываем диалог
                            habitToDelete = habit
                            false // Возвращаем false, чтобы карточка не исчезала визуально
                        } else {
                            false
                        }
                    }
                )

                SwipeToDismissBox(
                    state = dismissState,
                    backgroundContent = {
                        // Фон при свайпе (красный с иконкой удаления)
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(vertical = 8.dp)
                                .background(Color.Red, shape = MaterialTheme.shapes.medium),
                            contentAlignment = Alignment.CenterEnd
                        ) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Удалить",
                                tint = Color.White,
                                modifier = Modifier.padding(end = 16.dp)
                            )
                        }
                    },
                    content = {
                        // Вычисляем сегодняшний день (0 - Пн, 6 - Вс)
                        val todayIndex = java.time.LocalDate.now().dayOfWeek.value - 1

                        // Сама карточка
                        HabitCard(
                            habit = habit,
                            isTodayIndex = todayIndex,
                            onDayClick = { dayIndex ->
                                viewModel.toggleHabit(habit.id, dayIndex)
                            }
                        )
                    }
                )
            }
        }
    }

    // ДИАЛОГ ПОДТВЕРЖДЕНИЯ УДАЛЕНИЯ
    habitToDelete?.let { habit ->
        AlertDialog(
            onDismissRequest = { habitToDelete = null }, // Закрыть, если кликнули мимо
            title = { Text("Удалить привычку?") },
            text = { Text("Вы уверены, что хотите удалить '${habit.name}'?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.removeHabit(habit.id) // Удаляем
                        habitToDelete = null // Закрываем диалог
                    }
                ) {
                    Text("Удалить", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { habitToDelete = null } // Просто закрываем диалог
                ) {
                    Text("Отмена")
                }
            }
        )
    }
}