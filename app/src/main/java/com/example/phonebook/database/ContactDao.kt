package com.example.phonebook.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactDao {

    @Query("SELECT * FROM contacts")
    fun getContactEntities(): Flow<List<ContactEntity>>

    @Insert
    fun insert(contactEntity: ContactEntity)

    @Delete
    fun delete(contactEntity: ContactEntity)
}