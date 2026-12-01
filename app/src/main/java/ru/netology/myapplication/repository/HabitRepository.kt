package ru.netology.myapplication.repository

import ru.netology.myapplication.dto.Habit

interface HabitRepository {
    // Возвращает список всех привычек
    fun getAll(): List<Habit>

    // Добавляет новую привычку по названию
    fun addHabit(name: String)

    // Удаляет привычку по её id
    fun removeHabit(id: Int)

    // Переключает статус выполнения для конкретного дня (dayIndex)
    fun toggleHabitStatus(id: Int, dayIndex: Int)
}