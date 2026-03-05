package com.jj.smarttrackerapp.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jj.smarttrackerapp.viewModels.GoalViewModel
import com.jj.smarttrackerapp.views.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraphController(){
    // 1. Enable navigation (back and forward)
    val navController = rememberNavController()
    // 2. Get the exact position right now
    val backStackEntry by navController.currentBackStackEntryAsState()
    // 3. Getting the path of the current position
    val currentRoute =  backStackEntry?.destination?.route
    val sharedViewModel: GoalViewModel = viewModel()

    //Form to add my new goal
    var showBottomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState() // Allow to remember current state

    Scaffold(
        topBar = {
            Column() {
                TopAppBar()
                TopNavigationMenu(
                    currentRoute = currentRoute, // I need to share the current position
                    onTabSelected = { selectedRoute -> // Moving forward
                        navController.navigate(selectedRoute) {
                            // popUpTo, this will help me to avoid overlapping destination (moving backward)
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }

        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showBottomSheet = true }, // When this is true we should show
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Add Goal"
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { paddingValues ->

        /* Display the form to add new goals*/
        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = sheetState, // sharing the current state
                modifier = Modifier.fillMaxHeight(0.9f) // In case I need more space
            ) {
                //Calling the form
                AddGoalForm(
                    onSave = { newGoal ->
                        sharedViewModel.handleGoalNameState(newGoal.name)
                        showBottomSheet = false // Close after saving
                    },
                    onCancel = { showBottomSheet = false },
                    viewModel = sharedViewModel
                )
            }
        }

        NavHost( // Options to navigate
            navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(paddingValues)
        ){

            composable(Routes.HOME){
                Home(navController = navController, viewModel = sharedViewModel)
            }

            composable(Routes.IN_PROGRESS_GOALS){
                InProgressGoals(navController = navController, viewModel = sharedViewModel)
            }


        }

    }

}