package com.jj.smarttrackerapp.views

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.jj.smarttrackerapp.viewModels.GoalViewModel

@Composable
fun InProgressGoals(
    navController: NavController,
    viewModel: GoalViewModel = viewModel()
){
    Text(
        text = "InProgress screen"
    )
}