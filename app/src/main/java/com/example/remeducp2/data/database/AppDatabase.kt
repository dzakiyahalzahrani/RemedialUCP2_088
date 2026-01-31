package com.example.remeducp2.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.remeducp2.data.entity.BookEntity
import com.example.remeducp2.data.entity.BookCopyEntity
import com.example.remeducp2.data.entity.CategoryEntity
import com.example.remeducp2.data.entity.BookCategoryCrossRef
import com.example.remeducp2.data.entity.AuditLogEntity
import com.example.remeducp2.data.dao.AuditLogDao
import com.example.remeducp2.data.dao.BookDao
import com.example.remeducp2.data.dao.CategoryDao


@Database(
    entities = [
        BookEntity::class,
        BookCopyEntity::class,
        CategoryEntity::class,
        BookCategoryCrossRef::class,
        AuditLogEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun categoryDao(): CategoryDao
    abstract fun auditLogDao(): AuditLogDao
    abstract fun bookDao(): BookDao


    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "library_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}