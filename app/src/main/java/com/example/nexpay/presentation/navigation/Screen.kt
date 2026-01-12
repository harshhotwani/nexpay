package com.example.nexpay.presentation.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Main : Screen("main")
    object OpenShift : Screen("open_shift")
    object OpeningAmount : Screen("opening_amount")

}