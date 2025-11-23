package com.example.second_app

import android.graphics.BlendModeColorFilter
import androidx.compose.ui.graphics.Color
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesApp() {
    var notes by remember { mutableStateOf(listOf<OneNote>() ) }
    var showDialogAlert by remember { mutableStateOf(false) }
    var nameNote by remember { mutableStateOf("") }
    var descriptionNote by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {

        LazyColumn(
            modifier = Modifier.padding(12.dp)
        ) {
            items(notes) {
                NoteView(it, {}, {})
            }
        }

        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = {
                    showDialogAlert = true
                }
            ) {
                Text("+")
            }
        }
    }

    if (showDialogAlert) {
        AlertDialog(
            title = { Text("Add new note") },
            onDismissRequest = {
                showDialogAlert = false
                nameNote = ""
                descriptionNote = ""
            },
            confirmButton = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ){
                    Button(
                        onClick = {
                            if(nameNote.isNotBlank()) {
                                showDialogAlert = false
                                val newNote = OneNote(
                                    id = notes.size + 1,
                                    name = nameNote,
                                    description = descriptionNote)
                                notes = notes + newNote
                                nameNote = ""
                                descriptionNote = ""
                            }

                        },
                        modifier = Modifier.padding(6.dp)
                            .width(100.dp)
                        ) {
                        Text("OK")
                    }

                    Button(
                        onClick = {
                            showDialogAlert = false
                            nameNote = ""
                            descriptionNote = ""
                        },
                        modifier = Modifier.padding(6.dp)
                            .width(100.dp)
                    ) {
                        Text("Cancel")
                    }
                }
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = nameNote,
                        onValueChange = { nameNote = it},
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                            .padding(6.dp)
                    )
                    OutlinedTextField(
                        value = descriptionNote,
                        onValueChange = { descriptionNote = it },
                        minLines = 3,
                        maxLines = 7,
                        modifier = Modifier.fillMaxWidth()
                            .padding(6.dp)
                    )

                }
            }
        )
    }
}


data class OneNote(
    val id: Int,
    var name: String,
    var description: String,
    var isEditing: Boolean = false
)

@Composable
fun NoteView(
    item: OneNote,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
   Column(
       modifier = Modifier.fillMaxWidth()
           .padding(4.dp)
           .border(
               border = BorderStroke(2.dp, Color.White),
               shape = RoundedCornerShape(15.dp)
           )
   ) {
       Row(
           horizontalArrangement = Arrangement.SpaceBetween,
           verticalAlignment = Alignment.CenterVertically,
           modifier = Modifier
               .padding(8.dp)
               .fillMaxWidth()
       ) {
           Row(
               verticalAlignment = Alignment.CenterVertically,
               horizontalArrangement = Arrangement.Center
           ) {
               Text(
                   item.name,
                   maxLines = 1,
                   fontWeight = FontWeight.Bold,
                   fontStyle = FontStyle.Italic,
                   fontSize = 24.sp
               )
           }
            Row(
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {onEditClick}
                ) {
                    Icon(imageVector = Icons.Default.Edit, contentDescription = "Edit")
                }
                IconButton(
                    onClick = {onDeleteClick}
                ) {
                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete")
                }
            }
       }

       HorizontalDivider(
           modifier = Modifier.padding(horizontal = 8.dp),
           thickness = 1.dp,
           color = Color.White
       )

       Row(
           modifier = Modifier
               .padding(8.dp)
               .fillMaxWidth()
       ) {
           Text(
               item.description,
               maxLines = 4
           )
       }
   }
}
