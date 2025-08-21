package com.arnavgpt.tbd_assistant.ui.friends

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.arnavgpt.tbd_assistant.data.model.CreateFriendCommand
import com.arnavgpt.tbd_assistant.viewmodel.FriendsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditFriendScreen(
    userId: String,
    onDone: () -> Unit,
    vm: FriendsViewModel = viewModel()
) {
    var fullName by remember { mutableStateOf("") }
    var day by remember { mutableStateOf("") }
    var month by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var saving by remember { mutableStateOf(false) }

    fun save() {
        error = null
        val d = day.toIntOrNull()
        val m = month.toIntOrNull()
        val y = year.toIntOrNull()

        if (fullName.isBlank() || d == null || m == null) {
            error = "Name, Day and Month are required"
            return
        }

        saving = true
        val cmd = CreateFriendCommand(
            userId = userId,                 // <- REQUIRED by backend
            fullName = fullName.trim(),
            dobMonth = m,
            dobDay = d,
            dobYear = y,
            phone = phone.ifBlank { null },
            email = email.ifBlank { null },
            notes = notes.ifBlank { null }
        )

        // You can use either overload; this one is shortest:
        vm.create(cmd) {
            saving = false
            onDone()
        }
    }

    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text("Add Friend") }) }) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

            OutlinedTextField(
                value = fullName, onValueChange = { fullName = it },
                label = { Text("Full name *") }, singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = day, onValueChange = { day = it.filter { ch -> ch.isDigit() }.take(2) },
                    label = { Text("Day *") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true, modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = month, onValueChange = { month = it.filter { ch -> ch.isDigit() }.take(2) },
                    label = { Text("Month *") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true, modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = year, onValueChange = { year = it.filter { ch -> ch.isDigit() }.take(4) },
                    label = { Text("Year (optional)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true, modifier = Modifier.weight(1f)
                )
            }

            OutlinedTextField(
                value = email, onValueChange = { email = it },
                label = { Text("Email (optional)") }, singleLine = true, modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = phone, onValueChange = { phone = it.filter { ch -> ch.isDigit() || ch == '+' }.take(16) },
                label = { Text("Phone (optional)") }, singleLine = true, modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = notes, onValueChange = { notes = it },
                label = { Text("Notes (optional)") },
                modifier = Modifier.fillMaxWidth(), minLines = 3
            )

            Spacer(Modifier.height(8.dp))
            Button(
                onClick = { if (!saving) save() },
                enabled = !saving,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (saving) "Saving…" else "Save")
            }
        }
    }
}
