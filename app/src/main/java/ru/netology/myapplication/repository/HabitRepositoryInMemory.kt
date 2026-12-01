package ru.netology.myapplication.repository

import ru.netology.myapplication.dto.Habit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HabitRepositoryInMemory : HabitRepository {
    // Внутренний список привычек (пока в памяти)
    private val habits = MutableStateFlow<List<Habit>>(emptyList())

    // Наружу отдаём только для чтения
    val habitsFlow: StateFlow<List<Habit>> = habits.asStateFlow()

    // Счётчик для генерации ID
    private var nextId = 0

    override fun getAll(): List<Habit> = habits.value

    override fun addHabit(name: String) {
        val newHabit = Habit(
            id = nextId++,
            name = name,
            progress = List(7) { false } // 7 дней по умолчанию false
        )
        habits.value = habits.value + newHabit
    }

    override fun removeHabit(id: Int) {
        habits.value = habits.value.filterNot { it.id == id }
    }

    override fun toggleHabitStatus(id: Int, dayIndex: Int) {
        habits.value = habits.value.map { habit ->
            if (habit.id == id) {
                // Меняем статус конкретного дня на противоположный
                val newProgress = habit.progress.toMutableList()
                newProgress[dayIndex] = !newProgress[dayIndex]
                habit.copy(progress = newProgress)
            } else {
                habit
            }
        }
    }
}