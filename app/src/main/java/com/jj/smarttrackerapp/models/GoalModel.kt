package com.jj.smarttrackerapp.models



data class GoalModel(
    val id : Int = 0,
    val name : String = "", //Name of our goals

   // val selectedCategory : String = "", // Category of our goals
    val selectedCategory: GoalCategories = GoalCategories.NONE,
    var isCategoryExpanded: Boolean = false,

    val selectedFrequency : GoalFrequencies = GoalFrequencies.DAILY, // Frequency of our goals daily, weekly, etc
    var isFrequencyExpanded: Boolean = false,

    val target : Float = 0.0f, // Target of our goals I can be 1.5 weeks or kilometers, etc
    val reminder : Boolean = false, // This could be user to send reminders, true send reminder, false do not send reminder
   // val startDate : LocalDate, // This is the start date of our goal
   // val endDate : LocalDate // This is the end date of our goal

)






/*
fun sampleGoals(): List<GoalModel> = listOf(
    GoalModel(1, "Walk", "Health", "Daily", 1.5f, true),
    GoalModel(2, "Read", "Culture", "Daily", 1.5f, true),
    GoalModel(3, "Save money", "Finances", "Weekly", 1.5f, true)

)*/
