package com.fronz.infeel.ui

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.text.StaticLayout
import android.text.TextPaint
import com.fronz.infeel.data.FeelingEntry
import com.fronz.infeel.model.colorOf
import java.text.DateFormatSymbols
import java.util.Calendar
import java.util.Locale

/**
 * Renders a shareable summary card (e.g. to take along to a therapist visit)
 * into a Bitmap using plain android.graphics — deterministic output, no
 * Compose capture APIs.
 *
 * Shows: title, a short flowing text summary (period, entry count, most
 * frequent emotions), weekday pattern, time-of-day pattern and the top-5
 * emotion frequencies.
 */
fun renderSummaryBitmap(
    entries: List<FeelingEntry>,
    days: Int,
    lang: String,
): Bitmap {

    // ---- filter by period ----
    val filtered = if (days == 0) entries
    else entries.filter { it.time >= System.currentTimeMillis() - days * 86_400_000L }

    // ---- aggregate data ----
    val weekdayOrder = listOf(2, 3, 4, 5, 6, 7, 1) // Calendar.DAY_OF_WEEK, Mon..Sun
    val weekdayCounts = IntArray(8)
    val timeCounts = IntArray(4)
    val cal = Calendar.getInstance()
    filtered.forEach { e ->
        cal.timeInMillis = e.time
        weekdayCounts[cal.get(Calendar.DAY_OF_WEEK)]++
        timeCounts[when (cal.get(Calendar.HOUR_OF_DAY)) {
            in 5..11 -> 0
            in 12..17 -> 1
            in 18..22 -> 2
            else -> 3
        }]++
    }
    val counts = filtered.groupingBy { it.level1 }.eachCount()
    val maxCount = (counts.values.maxOrNull() ?: 1).coerceAtLeast(1)
    val topEmotions = counts.entries.sortedByDescending { it.value }.take(5)
    val maxWeekday = weekdayCounts.max().coerceAtLeast(1)
    val maxTime = timeCounts.max().coerceAtLeast(1)
    val weekdayNames = DateFormatSymbols(Locale.getDefault()).shortWeekdays

    // ---- flowing text summary (period + count + primary wheel in one sentence) ----
    val intro = when (days) {
        0 -> tr(lang, "summary_period_all")
        1 -> tr(lang, "summary_period_24h")
        else -> tr(lang, "summary_period_days").replace("%1d", days.toString())
    }
    val countPhrase = when (filtered.size) {
        0 -> tr(lang, "summary_count_zero")
        1 -> tr(lang, "summary_count_one")
        else -> tr(lang, "summary_count_many").replace("%1d", filtered.size.toString())
    }
    val topSentence = if (filtered.size >= 2 && topEmotions.isNotEmpty()) {
        val first = tre(lang, topEmotions[0].key)
        val second = topEmotions.getOrNull(1)
        if (second != null) {
            tr(lang, "summary_top_two").replace("%1s", first).replace("%2s", tre(lang, second.key))
        } else {
            tr(lang, "summary_top_one").replace("%1s", first)
        }
    } else ""
    val summaryText = "$intro $countPhrase. $topSentence".trim()

    // ---- paints ----
    val ink = 0xFF1B1B1F.toInt()
    val sub = 0xFF49454F.toInt()
    val trackCol = 0xFFE7E0EC.toInt()
    val accent = 0xFF8D7358.toInt()

    val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ink
        textSize = 52f
        typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
    }
    val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        color = sub
        textSize = 34f
    }
    val labelPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        color = sub
        textSize = 34f
        typeface = Typeface.DEFAULT_BOLD
    }
    val smallPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        color = sub
        textSize = 26f
    }
    val trackPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = trackCol }
    val accentPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = accent }

    // ---- layout constants ----
    val w = 1080
    val pad = 64f
    val contentW = w - 2f * pad

    val summaryLayout = StaticLayout.Builder
        .obtain(summaryText, 0, summaryText.length, textPaint, contentW.toInt())
        .build()

    val barArea = 180f
    val rowH = 54f

    // ---- measure total height (two-pass) ----
    var y = pad
    y += 70f                                    // title
    y += 28f
    y += summaryLayout.height.toFloat()         // flowing summary text
    y += 36f
    y += 46f                                    // weekday label
    y += 14f
    y += barArea + 8f + 32f + 32f               // bars + name + count
    y += 30f
    y += 46f                                    // time label
    y += 14f
    y += 4 * rowH                               // 4 time rows
    y += 30f
    y += 46f                                    // most frequent label
    y += 14f
    y += topEmotions.size * rowH                // emotion rows
    y += pad                                    // bottom padding
    val h = y.toInt().coerceAtLeast(400)

    val bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    canvas.drawColor(Color.WHITE)

    // ---- draw ----
    y = pad
    canvas.drawText(tr(lang, "summary_title"), pad, y + 52f, titlePaint)
    y += 70f + 28f
    canvas.save()
    canvas.translate(pad, y)
    summaryLayout.draw(canvas)
    canvas.restore()
    y += summaryLayout.height + 36f

    // weekday pattern
    canvas.drawText(tr(lang, "weekday_pattern"), pad, y + 34f, labelPaint)
    y += 46f + 14f
    val colW = contentW / 7f
    val barW = 72f
    weekdayOrder.forEachIndexed { i, dow ->
        val count = weekdayCounts[dow]
        val cx = pad + colW * i + colW / 2f
        // track stub
        canvas.drawRoundRect(cx - barW / 2f, y + barArea - 6f, cx + barW / 2f, y + barArea, 6f, 6f, trackPaint)
        if (count > 0) {
            val barH = count.toFloat() / maxWeekday * barArea
            canvas.drawRoundRect(cx - barW / 2f, y + barArea - barH, cx + barW / 2f, y + barArea, 6f, 6f, accentPaint)
        }
        val name = weekdayNames[dow].take(3)
        canvas.drawText(name, cx - smallPaint.measureText(name) / 2f, y + barArea + 34f, smallPaint)
        val cs = count.toString()
        canvas.drawText(cs, cx - smallPaint.measureText(cs) / 2f, y + barArea + 66f, smallPaint)
    }
    y += barArea + 8f + 32f + 32f + 30f

    // time-of-day pattern
    canvas.drawText(tr(lang, "time_pattern"), pad, y + 34f, labelPaint)
    y += 46f + 14f
    val timeKeys = listOf("morning", "afternoon", "evening", "night")
    val timeLabelW = 220f
    val countArea = 70f
    val trackX = pad + timeLabelW
    val trackW = contentW - timeLabelW - countArea
    timeKeys.forEachIndexed { i, key ->
        val count = timeCounts[i]
        val rowY = y + i * rowH
        canvas.drawText(tr(lang, key), pad, rowY + 30f, smallPaint)
        canvas.drawRoundRect(trackX, rowY + 2f, trackX + trackW, rowY + 38f, 8f, 8f, trackPaint)
        if (count > 0) {
            val fw = count.toFloat() / maxTime * trackW
            canvas.drawRoundRect(trackX, rowY + 2f, trackX + fw, rowY + 38f, 8f, 8f, accentPaint)
        }
        val cs = count.toString()
        canvas.drawText(cs, w - pad - smallPaint.measureText(cs), rowY + 30f, smallPaint)
    }
    y += 4 * rowH + 30f

    // top-5 emotions
    canvas.drawText(tr(lang, "most_frequent"), pad, y + 34f, labelPaint)
    y += 46f + 14f
    val emoLabelW = 280f
    val emoTrackX = pad + emoLabelW
    val emoTrackW = contentW - emoLabelW - countArea
    topEmotions.forEachIndexed { i, (name, c) ->
        val rowY = y + i * rowH
        canvas.drawText(tre(lang, name), pad, rowY + 30f, smallPaint)
        val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = colorOf(name).toInt() }
        canvas.drawRoundRect(emoTrackX, rowY + 2f, emoTrackX + emoTrackW, rowY + 38f, 8f, 8f, trackPaint)
        val fw = c.toFloat() / maxCount * emoTrackW
        canvas.drawRoundRect(emoTrackX, rowY + 2f, emoTrackX + fw, rowY + 38f, 8f, 8f, fillPaint)
        val cs = c.toString()
        canvas.drawText(cs, w - pad - smallPaint.measureText(cs), rowY + 30f, smallPaint)
    }

    return bitmap
}
