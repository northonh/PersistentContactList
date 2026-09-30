package br.edu.ifsp.scl.prdm.sc090578.persistentcontactlist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.edu.ifsp.scl.prdm.sc090578.persistentcontactlist.ContactViewModel
import br.edu.ifsp.scl.prdm.sc090578.persistentcontactlist.ui.composable.screen.ListScreen

@Composable
fun ListRoute(contactViewModel: ContactViewModel, modifier: Modifier = Modifier, onNavigate: () -> Unit) {
    ListScreen(contactViewModel = contactViewModel, modifier = modifier, onNavigate = onNavigate)
}