package br.edu.ifsp.scl.prdm.sc090578.persistentcontactlist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import br.edu.ifsp.scl.prdm.sc090578.persistentcontactlist.ContactViewModel

@Composable
fun MainNavHost(
    navHostController: NavHostController,
    contactViewModel: ContactViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navHostController,
        startDestination = Screen.List.route,
        modifier = modifier
    ) {
        composable(route = Screen.List.route) {
            ListRoute(
                contactViewModel = contactViewModel,
                onNavigate = { navHostController.navigate(Screen.Contact.route) }
            )
        }
        composable(route = Screen.Contact.route) {
            ContactRoute(
                contactViewModel = contactViewModel,
                onDone = { navHostController.popBackStack() }
            )
        }
    }
}