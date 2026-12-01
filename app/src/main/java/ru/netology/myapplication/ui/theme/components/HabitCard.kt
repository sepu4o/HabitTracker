package ru.netology.myapplication.ui.theme.components


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ru.netology.myapplication.dto.Habit

// Список названий дней недели для отображения
val daysOfWeek = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")

// 1. Элемент дня недели (кружок)
@Composable
fun DayItem(
    dayName: String,
    isCompleted: Boolean,
    isToday: Boolean,
    onDayClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(4.dp)
            // Кликабельным делаем только сегодняшний день
            .clickable(enabled = isToday) { onDayClick() }
    ) {
        Text(
            text = dayName,
            style = MaterialTheme.typography.bodySmall,
            color = if (isToday) MaterialTheme.colorScheme.primary else Color.Gray
        )
        Spacer(modifier = Modifier.height(4.dp))

        // Кружок прогресса
        Surface(
            shape = CircleShape,
            color = if (isCompleted) MaterialTheme.colorScheme.primary else Color.LightGray,
            modifier = Modifier.size(32.dp)
        ) {
            // Внутри можно добавить иконку галочки, если выполнено, но пока просто цвет
        }
    }
}

// 2. Сама карточка привычки
@Composable
fun HabitCard(
    habit: Habit,
    isTodayIndex: Int, // Индекс сегодняшнего дня (0 - Пн, 6 - Вс)
    onDayClick: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Заголовок: Название и общий прогресс
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = habit.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                // Считаем общий прогресс (сколько выполнено из 7)
                val completedCount = habit.progress.count { it }
                Text(
                    text = "$completedCount/7",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Ряд с днями недели
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                daysOfWeek.forEachIndexed { index, dayName ->
                    DayItem(
                        dayName = dayName,
                        isCompleted = habit.progress[index],
                        isToday = index == isTodayIndex,
                        onDayClick = { onDayClick(index) }
                    )
                }
            }
        }
    }
}