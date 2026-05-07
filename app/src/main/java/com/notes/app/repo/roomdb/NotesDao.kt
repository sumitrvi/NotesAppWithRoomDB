package com.notes.app.repo.roomdb

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.notes.app.modal.Notes

@Dao
interface NotesDao
{

    @Insert
    suspend fun insert(notes: Notes)

    @Delete
    suspend fun delete(notes: Notes)

    @Update
    suspend fun update(notes: Notes)

    @Query("DELETE FROM notes")
    suspend fun deleteAllItems()


    @Query("SELECT * FROM notes")
    fun getNotes(): LiveData<List<Notes>>


}