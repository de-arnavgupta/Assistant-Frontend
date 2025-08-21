package com.arnavgpt.tbd_assistant.ui.home

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.arnavgpt.tbd_assistant.data.model.BirthdayItem
import com.arnavgpt.tbd_assistant.ui.components.CenterLoading
import com.arnavgpt.tbd_assistant.ui.components.EmptyCard
import com.arnavgpt.tbd_assistant.ui.components.SectionHeader
import com.arnavgpt.tbd_assistant.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userId: String,
    vm: HomeViewModel = viewModel()
) {
    val ui by vm.ui.collectAsState()
    LaunchedEffect(userId) { vm.load(userId) }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Birthdays") }) }
    ) { padding ->
        when {
            ui.loading -> CenterLoading(Modifier.padding(padding))
            ui.error != null -> ErrorView(ui.error!!) { vm.load(userId) }
            else -> {
                LazyColumn(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Today
                    item { SectionHeader("Today") }
                    item {
                        if (ui.today.isEmpty()) {
                            EmptyCard("No birthdays today", cta = "Add friend") {
                                // navigate to add friend via bottom tab
                            }
                        } else {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                items(ui.today, key = { it.friendId }) { b ->
                                    BirthdayCard(b, Modifier.widthIn(min = 220.dp).fillParentMaxWidth(0.9f))
                                }
                            }
                        }
                    }

                    // Upcoming
                    item { SectionHeader("Upcoming (next 14 days)") }
                    if (ui.upcoming.isEmpty()) {
                        item { EmptyCard("No upcoming birthdays in the next two weeks") }
                    } else {
                        items(ui.upcoming, key = { it.friendId }) { b ->
                            BirthdayRow(b)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BirthdayCard(item: BirthdayItem, modifier: Modifier = Modifier) {
    val ctx = LocalContext.current
    val clipboard = LocalClipboardManager.current

    ElevatedCard(modifier) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(item.fullName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
            Text(
                "On ${item.occursOn}" + (item.turningAge?.let { " • turning $it" } ?: ""),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = {
                    clipboard.setText(AnnotatedString("Happy Birthday, ${item.fullName}! 🎉"))
                }) { Text("Copy wish") }

                item.phone?.takeIf { it.isNotBlank() }?.let { phone ->
                    TextButton(onClick = {
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
                        ctx.startActivity(intent)
                    }) { Text("Call") }
                }
                item.email?.takeIf { it.isNotBlank() }?.let { email ->
                    TextButton(onClick = {
                        val intent = Intent(Intent.ACTION_SENDTO).apply {
                            data = Uri.parse("mailto:$email")
                            putExtra(Intent.EXTRA_SUBJECT, "Happy Birthday! 🎂")
                            putExtra(Intent.EXTRA_TEXT, "Happy Birthday, ${item.fullName}! 🎉")
                        }
                        ctx.startActivity(intent)
                    }) { Text("Message") }
                }
            }
        }
    }
}

@Composable
private fun BirthdayRow(item: BirthdayItem) {
    ElevatedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(item.fullName, style = MaterialTheme.typography.titleMedium)
            Text(
                "On ${item.occursOn}" + (item.turningAge?.let { " • turning $it" } ?: ""),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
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
