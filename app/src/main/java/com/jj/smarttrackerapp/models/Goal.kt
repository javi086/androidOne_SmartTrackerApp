package com.jj.smarttrackerapp.models

data class Goal(
    val id : Int,
    val name : String,
    val category : String
)

fun sampleGoals(): List<Goal> = listOf(
    Goal(1, "Walk", "Health"),
    Goal(2, "Read", "Culture"),
    Goal(3, "Save money", "Finances")
)