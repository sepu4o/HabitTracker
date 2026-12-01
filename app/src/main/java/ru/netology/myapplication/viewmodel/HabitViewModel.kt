package ru.netology.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import ru.netology.myapplication.repository.HabitRepository
import ru.netology.myapplication.repository.HabitRepositoryInMemory
import kotlinx.coroutines.flow.StateFlow
import ru.netology.myapplication.dto.Habit

class HabitViewModel : ViewModel() {
    // Создаём экземпляр репозитория
    private val repository: HabitRepository = HabitRepositoryInMemory()

    // Отдаём наружу поток данных для UI
    val habits: StateFlow<List<Habit>> = (repository as HabitRepositoryInMemory).habitsFlow

    // Функции для UI
    fun addHabit(name: String) {
        if (name.isNotBlank()) { // Проверка на пустое название
            repository.addHabit(name)
        }
    }

    fun removeHabit(id: Int) {
        repository.removeHabit(id)
    }

    fun toggleHabit(id: Int, dayIndex: Int) {
        repository.toggleHabitStatus(id, dayIndex)
    }
}