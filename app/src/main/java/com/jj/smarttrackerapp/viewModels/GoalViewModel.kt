package com.jj.smarttrackerapp.viewModels

import androidx.lifecycle.ViewModel
import com.jj.smarttrackerapp.models.GoalModel
import com.jj.smarttrackerapp.models.GoalCategories
import com.jj.smarttrackerapp.models.GoalFrequencies
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GoalViewModel : ViewModel() {
    private val _uiSampleGoalsState = MutableStateFlow(GoalModel()) // Getting the sample goals from the model
    val goals : StateFlow<GoalModel> = _uiSampleGoalsState // This is listening the view, for sample data is a list
    private val _uiGoalState = MutableStateFlow(GoalModel()) // Getting the current state of the fields from model
    val uiGoalSate: StateFlow<GoalModel> = _uiGoalState.asStateFlow()

    val categories = GoalCategories.entries


   /* fun addGoal(newGoal : GoalModel) {
        val currentGoalList = _uiSampleGoalsState.value.toMutableList() // This creates a list with the current goals
        currentGoalList.add(newGoal)
        _uiSampleGoalsState.value = currentGoalList // This updates the list of goals in model
    }*/

    /*********************************************
     * Goal Name (TextField)
     *********************************************/
    fun handleGoalNameState(newGoal: String) {
        _uiGoalState.update { currentGoalState ->
            currentGoalState.copy(name = newGoal)
        }
    }

    /*********************************************
     * Categories (DropdownMenu)
     *********************************************/
    fun handleCategoryDropdown(){
        // 1. Handle the dropDown menu (Expand/Collapse)
        _uiGoalState.update {
        it.copy(isCategoryExpanded = !it.isCategoryExpanded)
        }
    }

    fun updateSelectedCategory(category: GoalCategories){
        _uiGoalState.update {
            it.copy(
                selectedCategory = category,
                isCategoryExpanded = false
            )

        }
    }

    /*********************************************
     * Frequencies (DropdownMenu)
     *********************************************/
    fun handleFrequencyDropdown(){
        // 1. Handle the dropDown menu (Expand/Collapse)
        _uiGoalState.update {
            it.copy(isFrequencyExpanded = !it.isFrequencyExpanded)
        }
    }

    fun updateFrequencySelected(frequency: GoalFrequencies){
        _uiGoalState.update {
            it.copy(
                selectedFrequency = frequency,
                isFrequencyExpanded = false
            )
        }
    }





}