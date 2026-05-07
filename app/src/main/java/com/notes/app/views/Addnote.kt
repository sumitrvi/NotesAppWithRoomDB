package com.notes.app.views

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.notes.app.utils.Routes
import com.notes.app.viewmodal.NoteslistViewmodal

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AddNode(noteId: Int?, noteslistViewmodal: NoteslistViewmodal, navController: NavController) {

    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }

    val notesList by noteslistViewmodal.noteslist.observeAsState(emptyList())

    val esitingNote = notesList.find {
        it.id == noteId
    }

    LaunchedEffect(esitingNote) {
        title = esitingNote?.title ?: ""
        desc = esitingNote?.desc ?: ""
    }

    //editingNOtes is null then false
    //editingNOtes is not null then true
    val isEditing = esitingNote != null

    Scaffold {
        Box(
            contentAlignment = Alignment.Center, modifier = Modifier.padding(top = 0.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxSize(1f)
                    .padding(horizontal = 15.dp)
            ) {
                Text(text = if (isEditing) "Edit Note" else "Add Note"
                , style = MaterialTheme.typography.labelLarge)
                Spacer(Modifier.height(20.dp))
                TextField(
                    modifier = Modifier.fillMaxWidth(1f),
                    value = title,
                    onValueChange = {
                        title = it
                    },
                    placeholder = { Text("Title") },
                    leadingIcon = {
                        Icon(
                            Icons.Default.AccountBox, contentDescription = null
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(5.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                )
                Spacer(Modifier.height(10.dp))
                TextField(
                    modifier = Modifier.fillMaxWidth(1f),
                    value = desc,
                    onValueChange = {
                        desc = it
                    },
                    placeholder = { Text("Description") },
                    minLines = 1,
                    maxLines = 5,
                    leadingIcon = {
                        Icon(
                            Icons.Default.Description, contentDescription = null
                        )
                    },
                    singleLine = false,
                    shape = RoundedCornerShape(5.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,

                        )
                )
                Spacer(Modifier.height(20.dp))
                val context = LocalContext.current
                Button(
                    onClick = {
                    if (title.isEmpty()) {
                        Toast.makeText(context, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
                    }else if(desc.isEmpty()){
                        Toast.makeText(context, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
                    } else {
                        if (!isEditing) {
                            noteslistViewmodal.createNotes(title, desc)
                            navController.navigate(Routes.notesList)
                        } else {
                            noteslistViewmodal.update(title, desc, noteId!!)
                            navController.navigate(Routes.notesList)
                        }
                    }


                }, shape = ShapeDefaults.ExtraSmall) {
                    Text(text = "Submit")
                }

            }
        }

    }


}
