package com.example.ucp1

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.ucp1.view.MainPage
import com.example.ucp1.view.ProfilePage
import androidx.navigation.compose.composable
import com.example.ucp1.view.FormPage

enum class Navigasi {
    Login,
    Profile,
    Form
}

@Composable
fun App(
    navController: NavHostController = rememberNavController()
){
    Box() {
        NavHost(
            navController = navController,
            startDestination = Navigasi.Login.name,
            modifier = Modifier.fillMaxSize()
        ) {
            composable(route = Navigasi.Login.name) {
                MainPage(
                    onLoginBtnClick = { navController.navigate(Navigasi.Profile.name) }
                )
            }
            composable(route = Navigasi.Profile.name) {
                ProfilePage(
                    onLogoutButtonClick = { cancelAndBackToLogin(navController) },
                    onAddButtonClick = { navController.navigate(Navigasi.Form.name) }
                )
            }
            composable(route = Navigasi.Form.name) {
                FormPage(
                    onProfileBtnClick = { backToProfile(navController) },
                )
            }
        }
    }
}

private fun cancelAndBackToLogin(
    navController: NavHostController
){
    navController.popBackStack(Navigasi.Login.name, inclusive = false)
}

private fun backToProfile(
    navController: NavHostController
){
    navController.popBackStack(Navigasi.Profile.name, inclusive = false)
}