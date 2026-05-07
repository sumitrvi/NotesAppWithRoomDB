package com.notes.app.viewmodal

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.notes.app.modal.Notes
import com.notes.app.repo.roomdb.NotesDao
import kotlinx.coroutines.launch

class NoteslistViewmodal(private val notesDao: NotesDao): ViewModel() {

    private var nextId = 1
    private val _noteslist = MutableLiveData<List<Notes>>(emptyList())
    val noteslist: LiveData<List<Notes>> = _noteslist

    init {
        viewModelScope.launch {
            notesDao.getNotes().observeForever {
                _noteslist.value = it
            }
        }
    }


    fun createNotes(title: String, desc: String) {
//         _noteslist.value= _noteslist.value?.plus(Notes(id = nextId++,
//             title=title, desc=desc))
        viewModelScope.launch {
            notesDao.insert(Notes(title = title, desc = desc))
        }

    }

    fun deleteNotes(Id: Int) {
        Log.d("Delete node", "${Id}")
        viewModelScope.launch {
            notesDao.delete(Notes(id = Id, title = "", desc = ""))
        }
        //  _noteslist.value= _noteslist.value.orEmpty().filter { it.id != Id }
    }

    fun update(title: String, desc: String, id: Int) {
        viewModelScope.launch {
            notesDao.update(Notes(id = id, title = title, desc = desc))
        }
    }
    fun deleteAllItems()
    {
        viewModelScope.launch {
            notesDao.deleteAllItems()
        }
        //notesDao.deleteAllItems()
        // _noteslist.value = emptyList()
    }
}
//    fun createNotes(title: String, desc: String) {
//        if (title.isBlank()) return
//        val newNote = Notes(id = nextId++, title = title, desc = desc)
//        _noteslist.value = _noteslist.value.orEmpty() + newNote
//    }
