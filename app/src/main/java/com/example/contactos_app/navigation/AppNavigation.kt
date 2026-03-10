package com.example.contactos_app.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.contactos_app.screens.ContactDetailScreen
import com.example.contactos_app.screens.ContactFormScreen
import com.example.contactos_app.screens.ContactListScreen
import com.example.contactos_app.viewmodel.ContactViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val contactViewModel: ContactViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "contact_list"
    ) {
        composable("contact_list") {
            ContactListScreen(
                viewModel = contactViewModel,
                onAddClick = {
                    navController.navigate("contact_form")
                },
                onContactClick = { contactId ->
                    navController.navigate("contact_detail/$contactId")
                }
            )
        }

        composable("contact_form") {
            ContactFormScreen(
                viewModel = contactViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onSaveSuccess = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "contact_form/{contactId}",
            arguments = listOf(
                navArgument("contactId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getInt("contactId")

            ContactFormScreen(
                viewModel = contactViewModel,
                contactId = contactId,
                onBackClick = {
                    navController.popBackStack()
                },
                onSaveSuccess = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "contact_detail/{contactId}",
            arguments = listOf(
                navArgument("contactId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getInt("contactId") ?: 0

            ContactDetailScreen(
                contactId = contactId,
                viewModel = contactViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onEditClick = { id ->
                    navController.navigate("contact_form/$id")
                }
            )
        }
    }
}