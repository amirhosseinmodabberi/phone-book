package com.example.phonebook

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.phonebook.database.PhonebookDatabase
import com.example.phonebook.database.mapToContact
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable

@Composable
fun MyNavHost() {
    val navController = rememberNavController()

    val context = LocalContext.current
    val database = remember { PhonebookDatabase.createDatabase(context.applicationContext) }
    val contactDao = remember { database.contactDao() }

    val contacts by contactDao.getContactEntities()
        .map { entities -> entities.map { it.mapToContact() } }
        .collectAsState(emptyList())

    NavHost(
        navController = navController,
        startDestination = ContactListRoute
    ) {
        composable<ContactListRoute> {
            ContactListScreen(
                contactList = contacts,
                navigateToAddContact = {
                    navController.navigate(AddContactRoute)
                },
                onDeleteContact = { contactDao.delete(it.mapToEntity()) }
            )
        }

        composable<AddContactRoute> {
            AddContactScreen(
                onAddContact = { contact ->
                    contactDao.insert(contact.mapToEntity())
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Serializable
data object ContactListRoute

@Serializable
data object AddContactRoute