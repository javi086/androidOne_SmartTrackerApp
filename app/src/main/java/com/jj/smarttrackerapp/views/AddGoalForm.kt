package com.jj.smarttrackerapp.views

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jj.smarttrackerapp.models.GoalModel
import com.jj.smarttrackerapp.ui.theme.SmartTrackerAppTheme
import com.jj.smarttrackerapp.viewModels.GoalViewModel

@Composable
fun AddGoalForm(
    onSave: (GoalModel) -> Unit,
    onCancel: () -> Unit,
    viewModel: GoalViewModel = viewModel()
) {
    val uiGoalState by viewModel.uiGoalSate.collectAsState()

    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
            .fillMaxWidth(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Add new goal",
            style = MaterialTheme.typography.bodyLarge
        )

        /*********************************************
         * Goal Name
         *********************************************/
        Text(
            text = "Goal Name.",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.semantics { heading() }
        )
        OutlinedTextField(
            value = uiGoalState.name,
            onValueChange = { newName ->
                viewModel.handleGoalNameState(newName)
            },
            label = { Text("Goal Name") }
        )

        /*********************************************
         * Category
         *********************************************/

        Text(
            text = "Category.",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.semantics { heading() }
        )

        Box(modifier = Modifier){
            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {viewModel.handleCategoryDropdown()}//Once is clicked, the menu will expand
            ) {
                Text(text = uiGoalState.selectedCategory)
            }//OutlinedButton
        }

        /*********************************************
         * Save Button
         *********************************************/
        Button(onClick = { onSave(uiGoalState) }) {
            Text("Save Goal")
        }
    }

} // AddGoalScreen

@Preview(showBackground = true, heightDp = 600)
@Composable
fun AddGoalFormPreview() {
    val previewViewModel = GoalViewModel()

    // We wrap it in your Theme so colors look correct
    SmartTrackerAppTheme {
        AddGoalForm(
            onSave = { /* Do nothing in preview */ },
            onCancel = { /* Do nothing in preview */ },
            viewModel = previewViewModel
        )
    }
}

