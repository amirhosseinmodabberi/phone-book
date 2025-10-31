package com.example.phonebook

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactListScreen(
    contactList: List<Contact>,
    navigateToAddContact: () -> Unit,
    onDeleteContact: (Contact) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Contact List")
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Menu"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navigateToAddContact() }
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Add"
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(contactList) { contact ->
                ContactItem(
                    contact = contact,
                    onDeleteContact = { onDeleteContact(it) }
                )
            }
        }
    }
}

@Composable
fun ContactItem(
    contact: Contact,
    onDeleteContact: (Contact) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFDADADA))
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(contact.avatarResId),
            contentDescription = "Avatar",
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Text(
                text = contact.name,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(text = contact.phoneNumber)
        }

        IconButton(onClick = { onDeleteContact(contact) }) {
            Icon(
                imageVector = Icons.Filled.Delete,
                contentDescription = "Delete Contact",
                tint = Color(0xFFF44336)
            )
        }
    }
}

/*
@Preview(showBackground = true)
@Composable
private fun ContactListScreenPreview() {
    ContactListScreen(
        contactList = listOf(
            Contact(
                name = "Hasan",
                phoneNumber = "0912234556",
                avatarResId = R.drawable.avatar3
            ),
            Contact(
                name = "Fateme",
                phoneNumber = "09122343333",
                avatarResId = R.drawable.avatar2
            ),
            Contact(
                name = "Amir Hossein",
                phoneNumber = "091888888",
                avatarResId = R.drawable.avatar1
            ),
        ),
        navigateToAddContact = {},
        onDeleteContact = {}
    )
}

@Preview
@Composable
private fun ContactItemPreview() {
    val contact = Contact(
        name = "Hasan",
        phoneNumber = "0912234556",
        avatarResId = R.drawable.avatar3
    )

    ContactItem(
        contact = contact,
        onDeleteContact = {}
    )
}*/
