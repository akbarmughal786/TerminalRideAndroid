package uk.co.terminalride.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import uk.co.terminalride.app.data.RideStatus
import uk.co.terminalride.app.data.TerminalRideAppState
import uk.co.terminalride.app.ui.screens.*
import uk.co.terminalride.app.ui.theme.*

sealed class AppRoute(val route: String, val label: String, val icon: ImageVector) {
    data object Home : AppRoute("home", "Ride", Icons.Default.Explore)
    data object Fleet : AppRoute("fleet", "Fleet", Icons.Default.DirectionsCar)
    data object Trips : AppRoute("trips", "Trips", Icons.Default.ReceiptLong)
    data object Support : AppRoute("support", "Support", Icons.Default.SupportAgent)
    data object Booking : AppRoute("booking", "Book", Icons.Default.DirectionsCar)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TerminalRideTheme {
                TerminalRideApp()
            }
        }
    }
}

@Composable
fun TerminalRideApp() {
    val navController = rememberNavController()
    val appState = remember { TerminalRideAppState() }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomTabs = listOf(AppRoute.Home, AppRoute.Fleet, AppRoute.Trips, AppRoute.Support)
    val activeTripsCount = appState.bookings.count {
        it.status != RideStatus.COMPLETED && it.status != RideStatus.CANCELLED
    }

    Scaffold(
        containerColor = Paper,
        bottomBar = {
            NavigationBar(containerColor = Ink, contentColor = TextOnInk) {
                bottomTabs.forEach { tab ->
                    val selected = currentRoute == tab.route ||
                        (tab == AppRoute.Home && currentRoute == AppRoute.Booking.route)
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(AppRoute.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            if (tab == AppRoute.Trips && activeTripsCount > 0) {
                                BadgedBox(
                                    badge = {
                                        Badge(containerColor = Amber, contentColor = Ink) {
                                            Text("$activeTripsCount", fontWeight = FontWeight.ExtraBold)
                                        }
                                    }
                                ) {
                                    Icon(tab.icon, contentDescription = tab.label)
                                }
                            } else {
                                Icon(tab.icon, contentDescription = tab.label)
                            }
                        },
                        label = { Text(tab.label, fontWeight = FontWeight.Bold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Ink,
                            selectedTextColor = Amber,
                            indicatorColor = Amber,
                            unselectedIconColor = TextOnInkMuted,
                            unselectedTextColor = TextOnInkMuted
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())) {
            NavHost(navController = navController, startDestination = AppRoute.Home.route) {
                composable(AppRoute.Home.route) {
                    HomeScreen(
                        state = appState,
                        onContinueToBook = { navController.navigate(AppRoute.Booking.route) },
                        onOpenFleet = { navController.navigate(AppRoute.Fleet.route) }
                    )
                }
                composable(AppRoute.Booking.route) {
                    BookingScreen(
                        state = appState,
                        onBack = { navController.popBackStack() },
                        onBookingConfirmed = {
                            navController.navigate(AppRoute.Trips.route) {
                                popUpTo(AppRoute.Home.route)
                            }
                        }
                    )
                }
                composable(AppRoute.Fleet.route) {
                    FleetScreen(
                        state = appState,
                        onSelectAndBook = { navController.navigate(AppRoute.Booking.route) }
                    )
                }
                composable(AppRoute.Trips.route) {
                    TripsScreen(
                        state = appState,
                        onBookNewRide = { navController.navigate(AppRoute.Home.route) }
                    )
                }
                composable(AppRoute.Support.route) {
                    SupportScreen()
                }
            }
        }
    }
}
