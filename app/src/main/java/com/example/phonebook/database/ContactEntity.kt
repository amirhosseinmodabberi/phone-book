package com.example.phonebook.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.phonebook.Contact

@Entity(tableName = "contacts")
data class ContactEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val phoneNumber: String,
    val avatarResId: Int
)

fun ContactEntity.mapToContact() = Contact(
    id = id,
    name = name,
    phoneNumber = phoneNumber,
    avatarResId = avatarResId
)
