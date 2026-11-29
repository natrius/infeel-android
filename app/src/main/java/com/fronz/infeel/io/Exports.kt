package com.fronz.infeel.io

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.fronz.infeel.data.FeelingEntry
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Exports {

    private fun dateTime(millis: Long): String =
        SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date(millis))

    fun csv(entries: List<FeelingEntry>): String = buildString {
        appendLine("timestamp,datetime,level1,level2,level3,note")
        entries.sortedByDescending { it.time }.forEach {
            appendLine(
                listOf(
                    it.time.toString(),
                    dateTime(it.time),
                    it.level1,
                    it.level2 ?: "",
                    it.level3 ?: "",
                    it.note ?: "",
                ).joinToString(",") { v -> "\"" + v.replace("\"", "\"\"") + "\"" },
            )
        }
    }

    fun json(entries: List<FeelingEntry>): String {
        val arr = JSONArray()
        entries.forEach {
            val o = JSONObject()
            o.put("time", it.time)
            o.put("level1", it.level1)
            it.level2?.let { v -> o.put("level2", v) }
            it.level3?.let { v -> o.put("level3", v) }
            it.note?.let { v -> o.put("note", v) }
            arr.put(o)
        }
        return arr.toString(2)
    }

    fun txt(entries: List<FeelingEntry>): String = buildString {
        appendLine("Infeel - feeling history")
        appendLine("Exported: ${dateTime(System.currentTimeMillis())}")
        appendLine()
        entries.sortedByDescending { it.time }.forEach {
            appendLine("${dateTime(it.time)}  -  ${listOfNotNull(it.level1, it.level2, it.level3).joinToString(" › ")}")
            it.note?.let { n -> appendLine("    $n") }
        }
    }

    fun parseJson(text: String): List<FeelingEntry> {
        val arr = JSONArray(text.trim())
        val out = ArrayList<FeelingEntry>()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            if (!o.has("time") || !o.has("level1")) continue
            out.add(
                FeelingEntry(
                    time = o.getLong("time"),
                    level1 = o.getString("level1"),
                    level2 = if (o.has("level2") && !o.isNull("level2")) o.getString("level2") else null,
                    level3 = if (o.has("level3") && !o.isNull("level3")) o.getString("level3") else null,
                    note = if (o.has("note") && !o.isNull("note")) o.getString("note") else null,
                ),
            )
        }
        return out
    }

    /** Writes [content] into the cache and opens the system share sheet. */
    fun share(context: Context, fileName: String, mime: String, content: String) {
        val dir = File(context.cacheDir, "exports").apply { mkdirs() }
        val file = File(dir, fileName)
        file.writeText(content)
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = mime
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, null))
    }

    /** Saves a bitmap as PNG into the cache and opens the system share sheet. */
    fun shareImage(context: Context, bitmap: android.graphics.Bitmap, fileName: String) {
        val dir = File(context.cacheDir, "exports").apply { mkdirs() }
        val file = File(dir, fileName)
        file.outputStream().use { bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, it) }
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, null))
    }
}
