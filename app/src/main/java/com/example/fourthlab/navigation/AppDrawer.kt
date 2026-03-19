package com.example.fourthlab.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.fourthlab.R
import com.example.fourthlab.data.Category

@Composable
fun AppDrawer(
    currentDestination: String,
    onDestinationClicked: (String) -> Unit,
    onCategoryClicked: (Category) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.surface)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(Color(0xFF0D47A1)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 24.dp)
            ) {
                Text(
                    text = stringResource(R.string.drawer_header_title),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1
                )

                Text(
                    text = stringResource(R.string.drawer_header_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.92f),
                    modifier = Modifier.padding(top = 6.dp),
                    maxLines = 2,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        NavigationDrawerItem(
            icon = { Icon(Icons.Default.Home, contentDescription = null, tint = if (currentDestination == "home") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant) },
            label = { Text(stringResource(R.string.nav_home), fontWeight = if (currentDestination == "home") FontWeight.Medium else FontWeight.Normal) },
            selected = currentDestination == "home",
            onClick = { onDestinationClicked("home") },
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )

        Text(
            text = stringResource(R.string.drawer_section_categories),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(start = 24.dp, top = 16.dp, bottom = 12.dp)
        )

        listOf(
            Category.ATTRACTIONS to R.string.nav_attractions,
            Category.PARKS to R.string.nav_parks,
            Category.CAFES to R.string.nav_cafes
        ).forEach { (category, labelRes) ->
            val isSelected = currentDestination.contains(category.name.lowercase())
            NavigationDrawerItem(
                icon = {
                    val icon = when (category) {
                        Category.ATTRACTIONS -> Icons.Default.LocationOn
                        Category.PARKS -> Icons.Default.LocationOn
                        Category.CAFES -> Icons.Default.LocationOn
                    }
                    Icon(
                        icon,
                        contentDescription = null,
                        tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                label = {
                    Text(
                        text = stringResource(labelRes),
                        fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    )
                },
                selected = isSelected,
                onClick = { onCategoryClicked(category) },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),

                colors = NavigationDrawerItemDefaults.colors(
                    selectedContainerColor = Color.Transparent,
                    unselectedContainerColor = Color.Transparent
                )
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Divider(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp),
            color = MaterialTheme.colorScheme.outlineVariant
        )

        NavigationDrawerItem(
            icon = { Icon(Icons.Default.Info, contentDescription = null, tint = if (currentDestination == "about") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant) },
            label = { Text(stringResource(R.string.nav_about), fontWeight = if (currentDestination == "about") FontWeight.Medium else FontWeight.Normal) },
            selected = currentDestination == "about",
            onClick = { onDestinationClicked("about") },
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )

        NavigationDrawerItem(
            icon = { Icon(Icons.Default.Settings, contentDescription = null) },
            label = { Text(stringResource(R.string.nav_settings)) },
            selected = currentDestination == "settings",
            onClick = { onDestinationClicked("settings") },
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}