package com.notes.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Database
import androidx.room.Room
import com.notes.app.modal.Notes
import com.notes.app.repo.roomdb.NotesDatabase
import com.notes.app.ui.theme.NotesAppTheme
import com.notes.app.utils.Routes
import com.notes.app.viewmodal.NotesViewModelFactory
import com.notes.app.viewmodal.NoteslistViewmodal
import com.notes.app.views.AddNode
import com.notes.app.views.NotesList
import com.notes.app.views.SplashScreen
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity()
{


    // ✅ create ViewModel once with Factory — survives recomposition
    private val notesViewModel: NoteslistViewmodal by viewModels {
        val dao = NotesDatabase.getDbInstance(applicationContext).notesDao()
        NotesViewModelFactory(dao)
    }
    lateinit var contactDatabase: NotesDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        contactDatabase= NotesDatabase.getDbInstance(this)
        setContent {
            NotesAppTheme {
                App(notesViewModel)
            }
        }
    }
}


@Composable
fun App(notesViewModel: NoteslistViewmodal)
{
    val navController= rememberNavController()
    // ✅ Single instance tied to NavHost lifecycle

    NavHost(navController = navController, startDestination = Routes.splashScreen)
    {

        composable(route = Routes.splashScreen)
        {
            SplashScreen(navController)
        }
        composable(route = Routes.notesList)
        {
            NotesList(navController=navController,noteslistViewmodal = notesViewModel)
        }
        composable(route = Routes.Addnotes){

            AddNode(noteId=null,navController=navController,noteslistViewmodal = notesViewModel)
        }
        composable(route = "${Routes.Addnotes}/{noteId}"){ backStackEntry->
            val noteId=backStackEntry.arguments?.getString("noteId")?.toIntOrNull()
            AddNode(
                noteId=noteId,
                navController=navController,
                noteslistViewmodal = notesViewModel)
        }
//        composable(route="category"){
//            CategoryScreens(onClick = {
//                navController.navigate("tweetdetails/${it}")
//            })
//        }

//    }



    }



}