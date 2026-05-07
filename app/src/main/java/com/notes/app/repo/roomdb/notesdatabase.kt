package com.notes.app.repo.roomdb

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.notes.app.modal.Notes

@Database(entities=[Notes::class], version = 1)
abstract class NotesDatabase: RoomDatabase()
{

    abstract fun notesDao(): NotesDao


    companion object {
        @Volatile
        private var INSTANCE:NotesDatabase?=null


        fun getDbInstance(context: Context):NotesDatabase {
            if (INSTANCE == null)
            {
                synchronized(this) {
                    INSTANCE = Room.databaseBuilder(
                        context.applicationContext,
                        NotesDatabase::class.java,
                        "notesdb"
                    ).build()
                }
            }
            return INSTANCE!!
        }

    }

}

