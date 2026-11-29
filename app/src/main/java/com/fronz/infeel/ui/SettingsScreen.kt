package com.fronz.infeel.ui

import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.pm.PackageInfoCompat
import com.fronz.infeel.R
import com.fronz.infeel.io.Exports
import com.fronz.infeel.model.wheels
import com.fronz.infeel.vm.AppViewModel
import kotlinx.coroutines.launch
import java.text.DateFormat
import java.util.Date
import java.util.Locale

@Composable
fun SettingsScreen(vm: AppViewModel) {
    val ctx = LocalContext.current
    val entries by vm.entries.collectAsState()
    val themeMode by vm.themeMode.collectAsState()
    val language by vm.language.collectAsState()
    val defaultDays by vm.timelineDays.collectAsState()
    val backupFrequency by vm.backupFrequency.collectAsState()
    val lastBackup by vm.lastBackup.collectAsState()
    val showDescriptions by vm.showDescriptions.collectAsState()
    val wheelId by vm.wheelId.collectAsState()
    var confirmClear by remember { mutableStateOf(false) }
    var showWheelInfo by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val undoLabel = t("undo")
    val entriesDeletedTpl = t("entries_deleted")
    val entryDeletedMsg = t("entry_deleted")

    val restoredTemplate = t("restored")
    val invalidMsg = t("no_valid_file")
    val backupSavedMsg = t("backup_saved")

    val saveBackupLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json"),
    ) { uri ->
        if (uri != null) {
            try {
                ctx.contentResolver.openOutputStream(uri)
                    ?.bufferedWriter()?.use { it.write(Exports.json(entries)) }
                Toast.makeText(ctx, backupSavedMsg, Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(ctx, invalidMsg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent(),
    ) { uri ->
        if (uri != null) {
            try {
                val text = ctx.contentResolver.openInputStream(uri)
                    ?.bufferedReader()?.use { it.readText() } ?: ""
                val imported = Exports.parseJson(text)
                vm.import(imported)
                Toast.makeText(
                    ctx,
                    restoredTemplate.replace("%1d", imported.size.toString()),
                    Toast.LENGTH_SHORT,
                ).show()
            } catch (e: Exception) {
                Toast.makeText(ctx, invalidMsg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    Box(Modifier.fillMaxSize()) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
    ) {
        // ---- Theme ----
        SectionLabel(t("theme"))
        DropdownSelector(
            options = listOf("system" to t("system"), "materialyou" to t("material_you"), "light" to t("light"), "dark" to t("dark")),
            selected = themeMode,
            onSelect = { vm.setThemeMode(it) },
        )

        // ---- Language ----
        SectionLabel(t("language"))
        DropdownSelector(
            options = listOf("system" to t("system"), "en" to t("english"), "de" to t("german"), "es" to t("spanish"), "fr" to t("french")),
            selected = language,
            onSelect = { vm.setLanguage(it) },
        )

        // ---- Wheel ----
        SectionLabel(t("wheel_label"))
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            DropdownSelector(
                options = wheels.map { it.id to t("wheel_${it.id}") },
                selected = wheelId,
                onSelect = { vm.setWheelId(it) },
                modifier = Modifier.weight(1f),
            )
            IconButton(onClick = { showWheelInfo = true }) {
                Icon(
                    Icons.Outlined.Info,
                    contentDescription = t("wheel_info"),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        // ---- Emotion hints ----
        SectionLabel(t("emotion_hints"))
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                t("show_emotion_info"),
                Modifier
                    .weight(1f)
                    .padding(end = 12.dp),
            )
            Switch(
                checked = showDescriptions,
                onCheckedChange = { vm.setShowDescriptions(it) },
            )
        }

        // ---- Default timeline ----
        SectionLabel(t("default_timeline"))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(7 to "d7", 30 to "d30", 90 to "d90", 365 to "d365", 0 to "all").forEach { (d, key) ->
                FilterChip(
                    selected = defaultDays == d,
                    onClick = { vm.setTimelineDays(d) },
                    label = { Text(t(key)) },
                )
            }
        }

        // ---- Export & share ----
        SectionLabel(t("export_share"))
        OutlinedButton(
            onClick = { Exports.share(ctx, "feels.csv", "text/csv", Exports.csv(entries)) },
            modifier = Modifier.fillMaxWidth(),
        ) { Text(t("export_csv")) }
        OutlinedButton(
            onClick = { Exports.share(ctx, "feels.txt", "text/plain", Exports.txt(entries)) },
            modifier = Modifier.fillMaxWidth(),
        ) { Text(t("export_txt")) }
        OutlinedButton(
            onClick = { Exports.share(ctx, "feels.json", "application/json", Exports.json(entries)) },
            modifier = Modifier.fillMaxWidth(),
        ) { Text(t("export_json")) }

        // ---- Backup ----
        SectionLabel(t("backup"))
        DropdownSelector(
            options = listOf(
                "never" to t("backup_never"),
                "open" to t("backup_open"),
                "weekly" to t("backup_weekly"),
                "monthly" to t("backup_monthly"),
            ),
            selected = backupFrequency,
            onSelect = { vm.setBackupFrequency(it) },
        )
        Spacer(Modifier.height(8.dp))
        OutlinedButton(
            onClick = {
                vm.saveBackupNow { path ->
                    Toast.makeText(
                        ctx,
                        if (path != null) backupSavedMsg else invalidMsg,
                        Toast.LENGTH_SHORT,
                    ).show()
                }
            },
            modifier = Modifier.fillMaxWidth(),
        ) { Text(t("backup_now")) }
        OutlinedButton(
            onClick = { saveBackupLauncher.launch("infeel-backup.json") },
            modifier = Modifier.fillMaxWidth(),
        ) { Text(t("backup_save")) }
        OutlinedButton(
            onClick = { importLauncher.launch("application/json") },
            modifier = Modifier.fillMaxWidth(),
        ) { Text(t("backup_restore")) }
        Spacer(Modifier.height(4.dp))
        val lastText = if (lastBackup == 0L) {
            t("never")
        } else {
            DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, Locale.getDefault())
                .format(Date(lastBackup))
        }
        Text(
            "${t("last_backup")}: $lastText",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        val backupDir = ctx.getExternalFilesDir(null)?.absolutePath ?: ctx.filesDir.absolutePath
        Text(
            "${t("backup_folder")}: $backupDir",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        // ---- Clear history ----
        SectionLabel(t("clear_history"))
        OutlinedButton(
            onClick = { confirmClear = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.25f),
                contentColor = MaterialTheme.colorScheme.error,
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f)),
        ) { Text(t("clear_history")) }

        // ---- About ----
        SectionLabel(t("about"))
        Text(
            t("about_hint"),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(8.dp))
        val pm = ctx.packageManager
        val pi = if (Build.VERSION.SDK_INT >= 33) {
            pm.getPackageInfo(ctx.packageName, PackageManager.PackageInfoFlags.of(0L))
        } else {
            @Suppress("DEPRECATION")
            pm.getPackageInfo(ctx.packageName, 0)
        }
        val debugLines = listOf(
            "${stringResource(R.string.app_name)} ${pi.versionName} (${PackageInfoCompat.getLongVersionCode(pi)})",
            ctx.packageName,
            "Android ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})",
            "${Build.MANUFACTURER} ${Build.MODEL}",
        )
        debugLines.forEach {
            Text(
                it,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.height(8.dp))
        val githubUrl = "https://github.com/natrius/infeel-android"
        Text(
            t("about_github"),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.clickable {
                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(githubUrl)))
            },
        )
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text(t("confirm_clear")) },
            confirmButton = {
                TextButton(onClick = {
                    vm.clearAll { deleted ->
                        val msg = if (deleted.size == 1) entryDeletedMsg
                            else entriesDeletedTpl.replace("%1d", deleted.size.toString())
                        scope.launch {
                            val result = snackbarHostState.showSnackbar(
                                msg,
                                actionLabel = undoLabel,
                                duration = SnackbarDuration.Long,
                            )
                            if (result == SnackbarResult.ActionPerformed) vm.restoreAll(deleted)
                        }
                    }
                    confirmClear = false
                }) { Text(t("ok"), color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { confirmClear = false }) { Text(t("cancel")) }
            },
        )
    }

    if (showWheelInfo) {
        WheelInfoDialog(
            wheelId = wheelId,
            onDismiss = { showWheelInfo = false },
        )
    }

    SnackbarHost(snackbarHostState, Modifier.align(Alignment.BottomCenter))
    }
}

@Composable
private fun SectionLabel(text: String) {
    Spacer(Modifier.height(20.dp))
    Text(
        text,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontWeight = FontWeight.SemiBold,
    )
    Spacer(Modifier.height(6.dp))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DropdownSelector(
    options: List<Pair<String, String>>,
    selected: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val currentLabel = options.firstOrNull { it.first == selected }?.second ?: selected

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = currentLabel,
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            options.forEach { (value, label) ->
                DropdownMenuItem(
                    text = { Text(label) },
                    onClick = {
                        onSelect(value)
                        expanded = false
                    },
                )
            }
        }
    }
}

@Composable
private fun WheelInfoDialog(
    wheelId: String,
    onDismiss: () -> Unit,
) {
    val ctx = LocalContext.current
    val wheel = wheels.firstOrNull { it.id == wheelId } ?: wheels.first()
    val desc = t("desc_${wheel.id}")
    val url = Regex("https?://\\S+").find(desc)?.value
    val descText = url?.let { desc.substringBefore(it).trimEnd() } ?: desc
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(t("wheel_${wheel.id}")) },
        text = {
            Column {
                Text(
                    descText,
                    style = MaterialTheme.typography.bodySmall,
                )
                if (url != null) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        url,
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.clickable {
                            ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        },
                    )
                }
                Spacer(Modifier.height(12.dp))
                val coreNames = wheel.cores.map { te(it.name) }.joinToString(", ")
                Text(
                    "${t("wheel_cores")}: $coreNames",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(t("ok")) }
        },
    )
}
