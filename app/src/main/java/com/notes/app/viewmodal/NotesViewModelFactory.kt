package com.notes.app.viewmodal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.notes.app.repo.roomdb.NotesDao

class NotesViewModelFactory(private val notesDao: NotesDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NoteslistViewmodal::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NoteslistViewmodal(notesDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}