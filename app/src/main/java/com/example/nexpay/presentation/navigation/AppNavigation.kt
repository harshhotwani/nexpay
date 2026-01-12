package com.example.nexpay.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nexpay.presentation.auth.LoginScreen
import com.example.nexpay.presentation.components.AppDrawer
import com.example.nexpay.presentation.components.CommonToolBar
import com.example.nexpay.presentation.shift.OpenShiftScreen
import com.example.nexpay.presentation.shift.OpeningAmountScreen
import kotlinx.coroutines.launch

@Composable
fun AppNavigation(){

    val navController = rememberNavController()
    var initialRoute by remember { mutableStateOf(Screen.Login.route) }

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {

        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Main.route) {
            MainContainer()
        }
    }
}

@Composable
fun MainContainer() {

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navController = rememberNavController()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            AppDrawer(
                onClose = { scope.launch { drawerState.close() } }
            )
        }
    ) {
        Scaffold(
            topBar = {
                CommonToolBar(
                    onMenuClick = {
                        scope.launch { drawerState.open() }
                    }
                )
            }
        ) { padding ->

            NavHost(
                navController = navController,
                startDestination = Screen.OpenShift.route,
                modifier = Modifier.padding(padding)
            ) {

                composable(Screen.OpenShift.route) {
                    OpenShiftScreen(
                        onMenuClick = {
                            scope.launch { drawerState.open() }
                        },
                        onOpenShift = {
                            navController.navigate(Screen.OpeningAmount.route)
                        }
                    )
                }


                composable(Screen.OpeningAmount.route) {
                    OpeningAmountScreen(
                        onConfirm = { amount ->
                            println("Opening amount confirmed: $amount")
                        },
                        onCancel = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}