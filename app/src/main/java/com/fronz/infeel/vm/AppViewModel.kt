package com.fronz.infeel.vm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.fronz.infeel.data.InfeelDatabase
import com.fronz.infeel.data.FeelingEntry
import com.fronz.infeel.data.Prefs
import com.fronz.infeel.io.Exports
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AppViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = InfeelDatabase.get(app).dao()
    private val ctx get() = getApplication<Application>()

    /** Newest first. */
    val entries: StateFlow<List<FeelingEntry>> =
        dao.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    // ------- prefs -------

    private val _themeMode = MutableStateFlow(Prefs.readString(ctx, "themeMode", "system"))
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    private val _language = MutableStateFlow(Prefs.readString(ctx, "language", "system"))
    val language: StateFlow<String> = _language.asStateFlow()

    private val _timelineDays = MutableStateFlow(Prefs.readInt(ctx, "timelineDays", 30))
    val timelineDays: StateFlow<Int> = _timelineDays.asStateFlow()

    fun setThemeMode(value: String) {
        _themeMode.value = value
        Prefs.writeString(ctx, "themeMode", value)
    }

    fun setLanguage(value: String) {
        _language.value = value
        Prefs.writeString(ctx, "language", value)
    }

    fun setTimelineDays(value: Int) {
        _timelineDays.value = value
        Prefs.writeInt(ctx, "timelineDays", value)
    }

    private val _showDescriptions = MutableStateFlow(Prefs.readString(ctx, "showDescriptions", "true") == "true")
    val showDescriptions: StateFlow<Boolean> = _showDescriptions.asStateFlow()

    fun setShowDescriptions(value: Boolean) {
        _showDescriptions.value = value
        Prefs.writeString(ctx, "showDescriptions", value.toString())
    }

    private val _wheelId = MutableStateFlow(Prefs.readString(ctx, "wheelId", "zeiger2026"))
    val wheelId: StateFlow<String> = _wheelId.asStateFlow()

    fun setWheelId(value: String) {
        _wheelId.value = value
        Prefs.writeString(ctx, "wheelId", value)
    }

    private val _backupFrequency = MutableStateFlow(Prefs.readString(ctx, "backupFrequency", "never"))
    val backupFrequency: StateFlow<String> = _backupFrequency.asStateFlow()

    private val _lastBackup = MutableStateFlow(Prefs.readLong(ctx, "lastBackup", 0L))
    val lastBackup: StateFlow<Long> = _lastBackup.asStateFlow()

    fun setBackupFrequency(value: String) {
        _backupFrequency.value = value
        Prefs.writeString(ctx, "backupFrequency", value)
    }

    /** Saves a JSON backup into the app's own external files dir. Calls [onDone] with the file path (null on error). */
    fun saveBackupNow(onDone: (String?) -> Unit) {
        viewModelScope.launch {
            val path = try {
                val dir = ctx.getExternalFilesDir(null) ?: ctx.filesDir
                val stamp = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(Date())
                val file = File(dir, "infeel-backup-$stamp.json")
                withContext(Dispatchers.IO) {
                    file.writeText(Exports.json(dao.all()))
                }
                val now = System.currentTimeMillis()
                Prefs.writeLong(ctx, "lastBackup", now)
                _lastBackup.value = now
                file.absolutePath
            } catch (e: Exception) {
                null
            }
            onDone(path)
        }
    }

    /** Returns true (and triggers a backup) when an automatic backup is due per the configured frequency. */
    fun maybeAutoBackup(): Boolean {
        val freq = _backupFrequency.value
        if (freq == "never") return false
        val last = _lastBackup.value
        val now = System.currentTimeMillis()
        val due = when (freq) {
            "open" -> true
            "weekly" -> last == 0L || now - last >= 7L * 24 * 3600 * 1000
            "monthly" -> last == 0L || now - last >= 30L * 24 * 3600 * 1000
            else -> false
        }
        if (!due) return false
        saveBackupNow { }
        return true
    }

    // ------- actions -------

    fun save(level1: String, level2: String?, level3: String?, onSaved: (Long) -> Unit = {}) {
        viewModelScope.launch {
            val id = dao.insert(
                FeelingEntry(
                    time = System.currentTimeMillis(),
                    level1 = level1,
                    level2 = level2,
                    level3 = level3,
                ),
            )
            onSaved(id)
        }
    }

    fun delete(entry: FeelingEntry) {
        viewModelScope.launch { dao.delete(entry) }
    }

    /** Re-inserts a previously deleted entry (undo). */
    fun restore(entry: FeelingEntry) {
        viewModelScope.launch { dao.insert(entry) }
    }

    fun updateNote(id: Long, note: String?) {
        viewModelScope.launch { dao.updateNote(id, note?.ifBlank { null }) }
    }

    /** Deletes all entries and calls [onDone] with the deleted entries (for undo). */
    fun clearAll(onDone: (List<FeelingEntry>) -> Unit = {}) {
        viewModelScope.launch {
            val deleted = dao.all()
            dao.clear()
            onDone(deleted)
        }
    }

    /** Re-inserts a list of previously deleted entries (undo). */
    fun restoreAll(entries: List<FeelingEntry>) {
        viewModelScope.launch { dao.insertAll(entries) }
    }

    fun import(entries: List<FeelingEntry>) {
        viewModelScope.launch { dao.insertAll(entries) }
    }
}
