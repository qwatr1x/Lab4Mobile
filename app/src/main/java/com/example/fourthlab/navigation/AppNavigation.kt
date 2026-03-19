package com.example.fourthlab.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fourthlab.R
import com.example.fourthlab.data.Category
import com.example.fourthlab.ui.screens.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val scope = rememberCoroutineScope()

    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    val isTablet = screenWidthDp >= 600

    var currentDestination by rememberSaveable { mutableStateOf("home") }

    if (isTablet) {
        Row(modifier = modifier.fillMaxSize()) {

            NavigationRail(
                modifier = Modifier.width(80.dp),
            ) {

                NavigationRailItem(
                    icon = { Icon(Icons.Default.Home, null) },
                    selected = currentDestination == "home",
                    onClick = {
                        currentDestination = "home"
                        navController.navigate("home") {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )

                NavigationRailItem(
                    icon = { Icon(Icons.Default.LocationOn, null) },
                    selected = currentDestination == "category/attractions",
                    onClick = {
                        currentDestination = "category/attractions"
                        navController.navigate("category/attractions") {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )

                NavigationRailItem(
                    icon = { Icon(Icons.Default.LocationOn, null) },
                    selected = currentDestination == "category/parks",
                    onClick = {
                        currentDestination = "category/parks"
                        navController.navigate("category/parks") {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )

                NavigationRailItem(
                    icon = { Icon(Icons.Default.LocationOn, null) },
                    selected = currentDestination == "category/cafes",
                    onClick = {
                        currentDestination = "category/cafes"
                        navController.navigate("category/cafes") {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )

                NavigationRailItem(
                    icon = { Icon(Icons.Default.Info, null) },
                    selected = currentDestination == "about",
                    onClick = {
                        currentDestination = "about"
                        navController.navigate("about") {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )

                NavigationRailItem(
                    icon = { Icon(Icons.Default.Settings, null) },
                    selected = currentDestination == "settings",
                    onClick = {
                        currentDestination = "settings"
                        navController.navigate("settings") {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }

            Scaffold(
                topBar = {
                    LargeTopAppBar(
                        title = { Text(stringResource(R.string.app_name)) }
                    )
                }
            ) { paddingValues ->
                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.padding(paddingValues)
                ) {
                    composable("home") {
                        HomeScreen(onPlaceClick = { placeId ->
                            navController.navigate("detail/$placeId")
                        })
                    }
                    composable(
                        route = "category/{category}",
                        arguments = listOf(navArgument("category") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val categoryParam = backStackEntry.arguments?.getString("category") ?: "attractions"
                        val category = try {
                            Category.valueOf(categoryParam.uppercase())
                        } catch (e: IllegalArgumentException) {
                            Category.ATTRACTIONS
                        }
                        CategoryScreen(
                            key = category.name,
                            category = category,
                            onPlaceClick = { placeId ->
                                navController.navigate("detail/$placeId")
                            }
                        )
                    }
                    composable(
                        route = "detail/{placeId}",
                        arguments = listOf(navArgument("placeId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val placeId = backStackEntry.arguments?.getInt("placeId") ?: -1
                        if (placeId != -1) {
                            DetailScreen(
                                placeId = placeId,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                    composable("about") {
                        AboutScreen()
                    }
                    composable("settings") {
                        SettingsScreen()
                    }
                }
            }
        }
    } else {
        val drawerState = rememberDrawerState(DrawerValue.Closed)

        ModalNavigationDrawer(
            drawerContent = {
                AppDrawer(
                    currentDestination = currentDestination,
                    onDestinationClicked = { destination ->
                        currentDestination = destination
                        navController.navigate(destination) {
                            launchSingleTop = true
                            restoreState = true
                        }
                        scope.launch { drawerState.close() }
                    },
                    onCategoryClicked = { category ->
                        val destination = "category/${category.name.lowercase()}"
                        currentDestination = destination
                        navController.navigate(destination) {
                            launchSingleTop = true
                            restoreState = true
                        }
                        scope.launch { drawerState.close() }
                    }
                )
            },
            drawerState = drawerState,
            gesturesEnabled = drawerState.isOpen
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(stringResource(R.string.app_name)) },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, contentDescription = stringResource(R.string.cd_menu))
                            }
                        }
                    )
                },
                bottomBar = {
                    NavigationBar {
                        NavigationBarItem(
                            selected = currentDestination == "home",
                            onClick = {
                                currentDestination = "home"
                                navController.navigate("home") {
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(Icons.Default.Home, contentDescription = stringResource(R.string.cd_home)) },
                            label = { Text(stringResource(R.string.nav_home)) }
                        )

                        NavigationBarItem(
                            selected = currentDestination == "about",
                            onClick = {
                                currentDestination = "about"
                                navController.navigate("about") {
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(Icons.Default.Info, contentDescription = stringResource(R.string.cd_about)) },
                            label = { Text(stringResource(R.string.nav_about)) }
                        )

                        NavigationBarItem(
                            selected = currentDestination == "settings",
                            onClick = {
                                currentDestination = "settings"
                                navController.navigate("settings") {
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(Icons.Default.Settings, contentDescription = stringResource(R.string.cd_settings)) },
                            label = { Text(stringResource(R.string.nav_settings)) }
                        )
                    }
                }
            ) { paddingValues ->
                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = modifier.padding(paddingValues)
                ) {
                    composable("home") {
                        HomeScreen(onPlaceClick = { placeId ->
                            navController.navigate("detail/$placeId")
                        })
                    }
                    composable(
                        route = "category/{category}",
                        arguments = listOf(navArgument("category") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val categoryParam = backStackEntry.arguments?.getString("category") ?: "attractions"
                        val category = try {
                            Category.valueOf(categoryParam.uppercase())
                        } catch (e: IllegalArgumentException) {
                            Category.ATTRACTIONS
                        }
                        CategoryScreen(
                            key = category.name,
                            category = category,
                            onPlaceClick = { placeId ->
                                navController.navigate("detail/$placeId")
                            }
                        )
                    }
                    composable(
                        route = "detail/{placeId}",
                        arguments = listOf(navArgument("placeId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val placeId = backStackEntry.arguments?.getInt("placeId") ?: -1
                        if (placeId != -1) {
                            DetailScreen(
                                placeId = placeId,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                    composable("about") {
                        AboutScreen()
                    }
                    composable("settings") {
                        SettingsScreen()
                    }
                }
            }
        }
    }
}