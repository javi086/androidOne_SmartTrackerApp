package com.jj.smarttrackerapp.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.jj.smarttrackerapp.viewModels.GoalViewModel

@Composable
fun Home(
    navController: NavController,
    viewModel: GoalViewModel = viewModel()
 ){
    Column(
        modifier = Modifier
        .padding(1.dp)
    ) {
        Text(
            text = "Home screen",
            style = MaterialTheme.typography.bodyMedium
        )
    }


}