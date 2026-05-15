package com.example.arogyasahaya.navigation

import com.example.arogyasahaya.ui.bmi.BmiScreen
import com.example.arogyasahaya.ui.splash.SplashScreen
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.*
import com.example.arogyasahaya.ui.main.MainScreen
import com.example.arogyasahaya.ui.profile.ProfileScreen
import com.example.arogyasahaya.ui.reminder.ReminderScreen
import com.example.arogyasahaya.ui.sos.SOSScreen
import com.example.arogyasahaya.ui.vitals.VitalScreen
import com.example.arogyasahaya.ui.auth.LoginScreen
import com.example.arogyasahaya.ui.auth.RegisterScreen
import com.example.arogyasahaya.ui.auth.SignupScreen
@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Profile,
        BottomNavItem.Reminder,
        BottomNavItem.Vitals,
        BottomNavItem.SOS
    )

    Scaffold(

        bottomBar = {

            NavigationBar {

                val currentDestination =
                    navController.currentBackStackEntryAsState().value?.destination

                items.forEach { item ->

                    NavigationBarItem(

                        selected =
                            currentDestination?.route == item.route,

                        onClick = {
                            navController.navigate(item.route)
                        },

                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title
                            )
                        },

                        label = {
                            Text(item.title)
                        }
                    )
                }
            }
        }

    ) { paddingValues ->

        NavHost(

            navController = navController,
            startDestination = "splash"
        ) {
            composable("splash") {
                SplashScreen(navController)
            }

            composable("signup") {
                SignupScreen(navController)
            }

            composable("login") {
                LoginScreen(navController)
            }

            composable("register") {
                RegisterScreen(navController)
            }
            composable("bmi") {
                BmiScreen()
            }

            composable("main") {
                MainScreen(navController)
            }

            composable("profile") {
                ProfileScreen()
            }

            composable("reminder") {
                ReminderScreen()
            }

            composable("vitals") {
                VitalScreen()
            }

            composable("sos") {
                SOSScreen()
            }
        }
    }
}