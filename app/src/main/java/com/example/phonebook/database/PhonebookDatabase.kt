package com.example.phonebook.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ContactEntity::class],
    version = 1
)
abstract class PhonebookDatabase : RoomDatabase() {

    abstract fun contactDao(): ContactDao

    companion object {
        fun createDatabase(context: Context): PhonebookDatabase {
            return Room.databaseBuilder(
                context,
                PhonebookDatabase::class.java,
                "phonebook-db"
            )
                .allowMainThreadQueries()
                .build()
        }
    }
}
