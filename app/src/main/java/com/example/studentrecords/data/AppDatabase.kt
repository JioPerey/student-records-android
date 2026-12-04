package com.example.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Student::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        private val sampleDataCallback = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                insertSampleStudent(db, "Ana Reyes", "BSIT", 1)
                insertSampleStudent(db, "Ben Santos", "BSCS", 2)
                insertSampleStudent(db, "Carla Mendoza", "BSIT", 3)
                insertSampleStudent(db, "Diego Cruz", "BSIS", 4)
                insertSampleStudent(db, "Elena Garcia", "BSCS", 5)
            }
        }

        private fun insertSampleStudent(
            database: SupportSQLiteDatabase,
            name: String,
            course: String,
            yearLevel: Int
        ) {
            database.execSQL(
                "INSERT INTO students (name, course, yearLevel) VALUES (?, ?, ?)",
                arrayOf<Any>(name, course, yearLevel)
            )
        }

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
                    )
                        .addCallback(sampleDataCallback)
                        .build()
                    instance = newInstance
                    newInstance
                }
            }
        }
    }
}
