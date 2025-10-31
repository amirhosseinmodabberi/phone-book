package com.example.phonebook

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.phonebook.database.PhonebookDatabase

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddContactScreen(
    onAddContact: (Contact) -> Unit,
    onBackClick: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Add Contact")
                },
                navigationIcon = {
                    IconButton(
                        onClick = { onBackClick() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },
    ) { innerPadding ->
        AddContactContent(
            onAddContact = onAddContact,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun AddContactContent(
    onAddContact: (Contact) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var selectedAvatar by remember { mutableIntStateOf(R.drawable.avatar1) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = {
                Text("Name")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            placeholder = {
                Text("Enter phone number here")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            avatarList.forEach { avatar ->
                AvatarItem(
                    avatarResId = avatar,
                    selectedAvatar = selectedAvatar,
                    onClick = { selectedAvatar = avatar }
                )
            }
        }

        Button(
            onClick = {
                onAddContact(
                    Contact(
                        name = name,
                        phoneNumber = phoneNumber,
                        avatarResId = selectedAvatar
                    )
                )
            },
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Add contact")
        }
    }
}

@Composable
fun AvatarItem(
    avatarResId: Int,
    selectedAvatar: Int,
    onClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(avatarResId),
        contentDescription = "Avatar",
        modifier = modifier
            .size(60.dp)
            .clip(CircleShape)
            .then(
                if (selectedAvatar == avatarResId) {
                    Modifier.border(
                        width = 2.dp,
                        color = Color(0xFFF44336),
                        shape = CircleShape
                    )
                } else {
                    Modifier
                }
            )
            .clickable {
                onClick(avatarResId)
            }
    )
}

private val avatarList = listOf(
    R.drawable.avatar1,
    R.drawable.avatar2,
    R.drawable.avatar3,
)

@Preview(locale = "en")
@Composable
private fun AddContactScreenPreview() {
    AddContactScreen(
        onAddContact = {},
        onBackClick = {}
    )
}