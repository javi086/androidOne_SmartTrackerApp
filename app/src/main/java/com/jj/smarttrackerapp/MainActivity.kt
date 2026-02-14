package com.jj.smarttrackerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jj.smarttrackerapp.ui.theme.SmartTrackerAppTheme
import com.jj.smarttrackerapp.viewModels.GoalDetail
import com.jj.smarttrackerapp.views.GoalListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmartTrackerAppTheme {
                Scaffold(
                    topBar = {
                        Column() {
                            TopAppBar()
                            TopNavigationBar()
                        }

                         }
                ) { innerPadding ->
                    MainBodyContainer(
                        modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(modifier: Modifier = Modifier) {
        // This is the main tittle and subTittle of the app
        CenterAlignedTopAppBar(
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Smart Daily Routine App", style = MaterialTheme.typography.titleLarge)
                    Text("Feb 13, 2026", style = MaterialTheme.typography.bodySmall) // I need to remove this HARDCODE
                }//Column
            },// title
            navigationIcon = {
                IconButton(onClick = { /* Pending Logic */ }) {
                    Icon(Icons.Default.Menu, contentDescription = "Menu")
                }// IconButton
            },// navigationIcon
            actions = {
                IconButton(onClick = { /* Pending Logic  */ }) {
                    Icon(Icons.Default.AccountCircle, contentDescription = "Profile")
                }// IconButton
            }// actions
        ) //CenterAlignedTopAppBar
}


@Composable
fun TopNavigationBar(modifier: Modifier = Modifier) {
    var state by remember { mutableIntStateOf(0) }
    val titles = listOf("In progress", "Calendar", "Option 3")
    TabRow(selectedTabIndex = state) {
        titles.forEachIndexed { index, title ->
            Tab(selected = state == index, onClick = { state = index }, text = { Text(title) })
        }//titles
    }//TabRow
}//TopNavigationBar


@Composable
fun MainBodyContainer(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(5.dp),
        ) {
        GoalListScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SmartTrackerAppTheme {
        Column() {
            TopAppBar()
            TopNavigationBar()
            MainBodyContainer()
        }
    }
}
