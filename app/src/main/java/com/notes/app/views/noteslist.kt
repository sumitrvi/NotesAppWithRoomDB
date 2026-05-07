package com.notes.app.views

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.notes.app.utils.Routes
import com.notes.app.viewmodal.NoteslistViewmodal

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun NotesList(noteslistViewmodal: NoteslistViewmodal, navController: NavController) {

    val notesLis by noteslistViewmodal.noteslist.observeAsState(emptyList())
    var showDeleteAllDialog by remember { mutableStateOf(false) }


    //Delete Dialog
    if (showDeleteAllDialog) {
        AlertDialog(onDismissRequest = { showDeleteAllDialog = false }, title = {
            Text("Delete Note")
        }, confirmButton = {
            TextButton(onClick = {
                noteslistViewmodal.deleteAllItems()
                showDeleteAllDialog = false
            }) {
                Text(text = "Confirm")
            }
        }, dismissButton = {
            TextButton(onClick = { showDeleteAllDialog = false }) {
                Text(text = "Cancel")
            }
        }, text = {
            Text(text = "Are you sure you want to delete all the note?")
        })

    }

    Scaffold(topBar = {
        TopAppBar(
            title = {
            Text(text = "Notes")
        }, actions = {
            Icon(
                tint = Color.White,
                imageVector = Icons.Default.Delete,
                contentDescription = "Add",
                modifier = Modifier
                    .size(24.dp)
                    .clickable(
                        onClick = {
                            if (notesLis.isNotEmpty()) showDeleteAllDialog = true
                        })
            )
        },

            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primary,
                titleContentColor = MaterialTheme.colorScheme.onPrimary
            )
        )


    }, bottomBar = {

    }, floatingActionButton = {
        FloatingActionButton(
            onClick = {
                navController.navigate("addnote")
            },
            shape = MaterialTheme.shapes.extraLarge,
            containerColor = MaterialTheme.colorScheme.primary
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add",
                modifier = Modifier.size(24.dp)
            )
        }
    }

    ) {
        if (notesLis.isEmpty()) Box(
            modifier = Modifier.fillMaxSize(1f), contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No Notes Found", style = TextStyle(
                    color = Color.Black
                ), modifier = Modifier.padding(top = 100.dp)
            )

        }
        LazyColumn(modifier = Modifier.padding(top = 100.dp)) {
            items(items = notesLis, key = { it.id }) { note ->
                Notesitems(
                    title = note.title,
                    desc = note.desc,
                    noteslistViewmodal,
                    noteId = note.id,
                    navController = navController,
                    onDelete = { noteslistViewmodal.deleteNotes(note.id) },
                    onEdit = {
                        navController.navigate("${Routes.Addnotes}/${note.id}")
                    },

                    )
            }
        }


    }


}

/*@Preview
@Composable
fun Notesitems() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        modifier = Modifier
            .fillMaxWidth(1f)
            .padding(5.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(1f)
        ) {
            Column(
                modifier = Modifier
                    .padding(5.dp).weight(1f)
            ) {
                Text(text = "titletitletitletitletitletitletitletitletitletitletitletitletitletitletitletitletitle")
                Spacer(Modifier.height(10.dp))
                Text(text = "descdescdescdescdescdescdescdescdescdescdescdescdescdescdescdescdescdescdescdescdescdescdescdescdesc")

            }
            Column() {
                Icon(
                modifier = Modifier.padding(end = 10.dp)
                    .clickable(onClick = {

                    }),
                imageVector = Icons.Default.Delete, contentDescription = "Delete"
            )
                Icon(
                    modifier = Modifier.padding(end = 10.dp)
                        .clickable(onClick = {

                        }),
                    imageVector = Icons.Default.Delete, contentDescription = "Delete"
                ) }

        }

    }
}*/

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Notesitems(
    title: String,
    desc: String,
    noteslistViewmodal: NoteslistViewmodal,
    noteId: Int,
    navController: NavController,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {

    var showDialog by remember { mutableStateOf(false) }

    var showDialogForUpdate by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(onDismissRequest = { showDialog = false }, title = {
            Text("Delete Note")
        }, confirmButton = {
            TextButton(onClick = {
                onDelete()
                showDialog = false
            }) {
                Text(text = "Confirm")
            }
        }, dismissButton = {
            TextButton(onClick = { showDialog = false }) {
                Text(text = "Cancel")
            }
        }, text = {
            Text(text = "Are you sure you want to delete this note?")
        })

    }

    if (showDialogForUpdate) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Update Note") },
            confirmButton = {
                TextButton(onClick = {
                    onEdit()
                    showDialogForUpdate = false
                }) {
                    Text(text = "Confirm")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showDialogForUpdate = false
                }) {
                    Text(text = "Cancel")
                }
            },
            text = {
                Text(text = "Are you sure you want to update this note?")
            },
        )
    }


    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        modifier = Modifier
            .fillMaxSize(1f)
            .padding(10.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(1f)
        ) {
            Column(
                modifier = Modifier
                    .padding(5.dp)
                    .weight(1f)
            ) {
                Text(text = title)
                Spacer(Modifier.height(10.dp))
                Text(text = desc)

            }
            Column {
                Icon(
                    tint = Color.Green, modifier = Modifier
                        .padding(end = 10.dp)
                        .clickable(
                            onClick = {
                                showDialogForUpdate = true
                                //navController.navigate("addnote/${noteId}")
                            }), imageVector = Icons.Default.Edit, contentDescription = "Edit"
                )
                Spacer(Modifier.height(5.dp))
                Icon(
                    tint = Color.Red, modifier = Modifier
                        .padding(end = 10.dp)
                        .clickable(onClick = {
                            showDialog = true
//                            Log.d("Delete node", "${noteId}")
//                            noteslistViewmodal.deleteNotes(noteId)
                        }), imageVector = Icons.Default.Delete, contentDescription = "Delete"

                )
            }

        }

    }
}
