package com.fronz.infeel.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fronz.infeel.data.FeelingEntry
import com.fronz.infeel.model.colorOf
import com.fronz.infeel.vm.AppViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(vm: AppViewModel) {
    val entries by vm.entries.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var noteEntry by remember { mutableStateOf<FeelingEntry?>(null) }
    val undoLabel = t("undo")
    val entriesDeletedTpl = t("entries_deleted")
    val entryDeletedMsg = t("entry_deleted")

    // Collect deleted entries for batched undo
    val deletedBuffer = remember { mutableListOf<FeelingEntry>() }
    var deleteCount by remember { mutableStateOf(0) }
    var snackbarJob by remember { mutableStateOf<Job?>(null) }

    Box(Modifier.fillMaxSize()) {
        if (entries.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    t("empty_history"),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        } else {
            val dayFormat = DateFormat.getDateInstance(DateFormat.MEDIUM, Locale.getDefault())
            val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
            val grouped = entries.groupBy { dayFormat.format(Date(it.time)) }

            LazyColumn(
                Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                contentPadding = PaddingValues(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                grouped.forEach { (day, dayEntries) ->
                    item(key = "header_$day") {
                        Text(
                            day,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 10.dp, bottom = 2.dp),
                        )
                    }
                    items(dayEntries, key = { it.id }) { entry ->
                        EntryRow(
                            entry,
                            timeFormat,
                            onClick = { noteEntry = entry },
                            onDelete = {
                                vm.delete(entry)
                                deletedBuffer.add(entry)
                                deleteCount++
                                snackbarJob?.cancel()
                                snackbarJob = scope.launch {
                                    delay(400)
                                    val count = deleteCount
                                    val msg = if (count == 1) entryDeletedMsg
                                        else entriesDeletedTpl.replace("%1d", count.toString())
                                    val result = snackbarHostState.showSnackbar(
                                        msg,
                                        actionLabel = undoLabel,
                                        duration = SnackbarDuration.Long,
                                    )
                                    if (result == SnackbarResult.ActionPerformed) {
                                        vm.restoreAll(deletedBuffer.toList())
                                    }
                                    deletedBuffer.clear()
                                    deleteCount = 0
                                }
                            },
                        )
                    }
                }
            }
        }
        SnackbarHost(snackbarHostState, Modifier.align(Alignment.BottomCenter))
    }

    noteEntry?.let { e ->
        NoteDialog(
            title = t("why_felt").replace("%1s", te(e.level3 ?: e.level2 ?: e.level1).lowercase()),
            initialNote = e.note ?: "",
            onSave = { vm.updateNote(e.id, it) },
            onDismiss = { noteEntry = null },
        )
    }
}

@Composable
private fun EntryRow(
    entry: FeelingEntry,
    timeFormat: SimpleDateFormat,
    onClick: () -> Unit,
    onDelete: () -> Unit,
) {
    val color = Color(colorOf(entry.level1))
    val translatedLevels = listOfNotNull(entry.level1, entry.level2, entry.level3).map { te(it) }
    val path = translatedLevels.joinToString("  ›  ")
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        FaceIcon(emotion = entry.level1, color = color, sizeDp = 20.dp)
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(path, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
            if (!entry.note.isNullOrBlank()) {
                Text(
                    entry.note,
                    style = MaterialTheme.typography.labelSmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                timeFormat.format(Date(entry.time)),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        IconButton(
            onClick = onDelete,
            modifier = Modifier.size(32.dp),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.35f),
            ),
        ) {
            Icon(
                Icons.Outlined.Delete,
                contentDescription = t("delete_entry"),
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}
