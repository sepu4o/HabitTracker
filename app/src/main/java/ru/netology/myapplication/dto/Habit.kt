package ru.netology.myapplication.dto

data class Habit (
    val id : Int,
    val name : String,
    val progress: List<Boolean> = List(7){false}
)