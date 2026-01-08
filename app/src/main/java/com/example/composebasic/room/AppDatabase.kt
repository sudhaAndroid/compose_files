package com.example.composebasic.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [UserEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase :RoomDatabase(){
    abstract fun userDao() : UserDao

    companion object {
        @Volatile private var instance : AppDatabase?=null

        fun getDatabase(context : Context) : AppDatabase{

                return instance ?: synchronized(this) {
                    Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "user_db"
                    ).build().also { instance = it }
                }
            }
        }
    }
