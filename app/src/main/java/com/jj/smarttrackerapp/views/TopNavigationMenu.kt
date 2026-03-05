package com.jj.smarttrackerapp.views

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.jj.smarttrackerapp.views.navigation.Routes

@Composable
fun TopNavigationMenu(
    currentRoute: String?,
    onTabSelected: (String) -> Unit
) {
    val tabs = listOf(Routes.HOME, Routes.IN_PROGRESS_GOALS, Routes.CALENDAR)

    TabRow(
        selectedTabIndex = tabs.indexOf(currentRoute).coerceAtLeast(0), // Identifying the current tab selected
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        tabs.forEach { route ->
            Tab(
                selected = currentRoute == route,
                onClick = { onTabSelected(route) },
                text = { Text(text = route) }
            )
        }
    }
}