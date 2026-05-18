package com.example.helloworld

import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.helloworld.model.Note

@Composable
fun MainScreen(navController: NavController) {

    var title by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }

    var titleError by rememberSaveable { mutableStateOf(false) }
    var descError by rememberSaveable { mutableStateOf(false) }

    // Save notes even after navigation/reload/rotation
    var notes by rememberSaveable(
        stateSaver = listSaver(
            save = { list ->
                list.flatMap { note ->
                    listOf(note.title, note.description)
                }
            },
            restore = { restored ->
                restored.chunked(2).map {
                    Note(it[0], it[1])
                }.toMutableStateList()
            }
        )
    ) {
        mutableStateOf(mutableStateListOf<Note>())
    }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Notes App",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = {
                title = it
                titleError = false
            },
            label = { Text("Title") },
            isError = titleError,
            supportingText = {
                if (titleError) {
                    Text("Title cannot be empty")
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = description,
            onValueChange = {
                description = it
                descError = false
            },
            label = { Text("Description") },
            isError = descError,
            supportingText = {
                if (descError) {
                    Text("Description cannot be empty")
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                when {
                    title.isBlank() -> titleError = true

                    description.isBlank() -> descError = true

                    else -> {

                        notes.add(
                            Note(
                                title = title,
                                description = description
                            )
                        )

                        Toast.makeText(
                            context,
                            "Note Added!",
                            Toast.LENGTH_SHORT
                        ).show()

                        title = ""
                        description = ""
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Note")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(notes) { note ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    ),

                    onClick = {

                        Toast.makeText(
                            context,
                            note.title,
                            Toast.LENGTH_SHORT
                        ).show()

                        navController.navigate(
                            "detail/${Uri.encode(note.title)}/${Uri.encode(note.description)}"
                        )
                    }
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(
                            text = note.title,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = note.description,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}