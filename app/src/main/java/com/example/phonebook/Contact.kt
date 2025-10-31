package com.example.phonebook

import com.example.phonebook.database.ContactEntity

data class Contact(
    val id: Long = 0,
    val name: String,
    val phoneNumber: String,
    val avatarResId: Int
)

fun Contact.mapToEntity() = ContactEntity(
    id = id,
    name = name,
    phoneNumber = phoneNumber,
    avatarResId = avatarResId,
)
