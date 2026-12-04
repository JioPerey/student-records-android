package com.example.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Student::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            val existingInstance = instance
            if (existingInstance != null) {
                return existingInstance
            }
            return synchronized(this) {
                val checkedInstance = instance
                if (checkedInstance != null) {
                    checkedInstance
                } else {
                    val newInstance = Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "student_records.db"
                    ).build()
                    instance = newInstance
                    newInstance
                }
            }
        }
    }
}
