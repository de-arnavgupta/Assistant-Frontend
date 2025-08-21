package com.arnavgpt.tbd_assistant.ui.friends

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.arnavgpt.tbd_assistant.data.model.FriendDto
import com.arnavgpt.tbd_assistant.ui.components.CenterLoading
import com.arnavgpt.tbd_assistant.ui.components.SectionHeader
import com.arnavgpt.tbd_assistant.viewmodel.FriendsUiState
import com.arnavgpt.tbd_assistant.viewmodel.FriendsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FriendsScreen(
    userId: String,
    onAdd: () -> Unit,
    vm: FriendsViewModel = viewModel()
) {
    val ui by vm.ui.collectAsState()
    LaunchedEffect(userId) { vm.load(userId) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Friends") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) { Icon(Icons.Default.Add, contentDescription = "Add") }
        }
    ) { padding ->
        when {
            ui.loading -> CenterLoading(Modifier.padding(padding))
            ui.error != null -> ErrorView(ui.error!!) { vm.load(userId) }
            else -> FriendList(
                ui = ui,
                onDelete = { id -> vm.delete(id, userId) },
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
private fun FriendList(ui: FriendsUiState, onDelete: (String) -> Unit, modifier: Modifier = Modifier) {
    var query by rememberSaveable { mutableStateOf("") }
    var month by rememberSaveable { mutableStateOf<Int?>(null) } // 1..12 or null (All)

    val filtered = remember(ui.friends, query, month) {
        ui.friends.filter { f ->
            (query.isBlank() || f.fullName.contains(query, ignoreCase = true)) &&
                    (month == null || f.dobMonth == month)
        }
    }

    LazyColumn(
        modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Search friends") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            MonthsChips(selected = month, onSelect = { month = it })
            Spacer(Modifier.height(8.dp))
            SectionHeader("All friends")
        }

        if (filtered.isEmpty()) {
            item { Text("No friends yet. Tap + to add.") }
        } else {
            items(filtered, key = { it.id }) { f ->
                FriendRow(f, onDelete)
            }
        }
    }
}

@Composable
private fun MonthsChips(selected: Int?, onSelect: (Int?) -> Unit) {
    val months = listOf("All") + listOf("Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec")
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(months.size) { index ->
            val label = months[index]
            val value = if (index == 0) null else index
            FilterChip(
                selected = selected == value,
                onClick = { onSelect(value) },
                label = { Text(label) }
            )
        }
    }
}

@Composable
private fun FriendRow(friend: FriendDto, onDelete: (String) -> Unit) {
    ElevatedCard {
        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(friend.fullName, style = MaterialTheme.typography.titleMedium)
                Text(
                    "DOB: ${friend.dobDay}/${friend.dobMonth}" + (friend.dobYear?.let { " • $it" } ?: ""),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                friend.email?.takeIf { it.isNotBlank() }?.let {
                    Text(it, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                friend.phone?.takeIf { it.isNotBlank() }?.let {
                    Text(it, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            TextButton(onClick = { onDelete(friend.id) }) { Text("Delete") }
        }
    }
}

@Composable
private fun ErrorView(msg: String, onRetry: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Error: $msg", color = MaterialTheme.colorScheme.error)
        Spacer(Modifier.height(12.dp))
        Button(onClick = onRetry) { Text("Retry") }
    }
}
