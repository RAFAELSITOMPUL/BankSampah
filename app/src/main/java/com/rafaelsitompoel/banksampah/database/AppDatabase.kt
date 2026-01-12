package com.rafaelsitompoel.banksampah.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.rafaelsitompoel.banksampah.database.dao.DatabaseDao
import com.rafaelsitompoel.banksampah.model.ModelDatabase

@Database(entities = [ModelDatabase::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun databaseDao(): DatabaseDao
}
