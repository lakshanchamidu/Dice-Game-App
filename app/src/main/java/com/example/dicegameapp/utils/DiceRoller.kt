package com.example.dicegameapp.utils

fun rollDice(): List<Int> {
    return List(5) { (1..6).random() }
}

