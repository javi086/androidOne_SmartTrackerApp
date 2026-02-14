package com.jj.smarttrackerapp.viewModels

import androidx.lifecycle.ViewModel
import com.jj.smarttrackerapp.models.Goal
import com.jj.smarttrackerapp.models.sampleGoals
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class GoalViewModel : ViewModel() {
    private val _goals = MutableStateFlow(sampleGoals())

    val goals : StateFlow<List<Goal>> = _goals






}