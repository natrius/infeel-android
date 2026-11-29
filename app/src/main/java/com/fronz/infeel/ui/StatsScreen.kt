package com.fronz.infeel.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fronz.infeel.io.Exports
import com.fronz.infeel.model.wheelById
import com.fronz.infeel.vm.AppViewModel
import java.text.DateFormatSymbols
import java.util.Calendar
import java.util.Locale

private val timeframes = listOf(
    7 to "d7",
    30 to "d30",
    90 to "d90",
    365 to "d365",
    0 to "all",
)

@Composable
fun StatsScreen(vm: AppViewModel) {
    val ctx = LocalContext.current
    val lang = LocalLanguage.current
    val entries by vm.entries.collectAsState()
    val defaultDays by vm.timelineDays.collectAsState()
    val wheelId by vm.wheelId.collectAsState()
    val wheel = wheelById(wheelId)
    var days by remember(defaultDays) { mutableStateOf(defaultDays) }

    val filtered = remember(entries, days) {
        if (days == 0) entries
        else {
            val from = System.currentTimeMillis() - days * 86_400_000L
            entries.filter { it.time >= from }
        }
    }
    val counts = filtered.groupingBy { it.level1 }.eachCount()
    val maxCount = (counts.values.maxOrNull() ?: 1).coerceAtLeast(1)

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
    ) {
        Text(
            t("timeline"),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(8.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            timeframes.forEach { (d, key) ->
                FilterChip(
                    selected = days == d,
                    onClick = {
                        days = d
                        vm.setTimelineDays(d)
                    },
                    label = { Text(t(key)) },
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        Text(
            "${filtered.size} × ${t("entries")}",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
        )
        Spacer(Modifier.height(12.dp))

        // ---- trend over time (entries per day) ----
        Text(
            t("trend"),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(6.dp))
        val dayMs = 86_400_000L
        val today = System.currentTimeMillis() / dayMs
        val buckets = filtered.groupBy { it.time / dayMs }.mapValues { it.value.size }
        val maxPerDay = (buckets.values.maxOrNull() ?: 1).coerceAtLeast(1)
        val nDays = if (days == 0) buckets.size.coerceAtLeast(2) else days.coerceAtLeast(2)
        val xs = FloatArray(nDays)
        val ys = FloatArray(nDays)
        for (i in 0 until nDays) {
            val dayKey = today - (nDays - 1 - i)
            val v = (buckets[dayKey] ?: 0).toFloat()
            xs[i] = i.toFloat() / (nDays - 1)
            ys[i] = v / maxPerDay
        }
        val lineColor = MaterialTheme.colorScheme.primary
        Canvas(Modifier.fillMaxWidth().height(110.dp)) {
            val path = Path()
            for (i in 0 until nDays) {
                val x = xs[i] * size.width
                val y = size.height * 0.9f - ys[i] * size.height * 0.8f
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            drawPath(path, lineColor, style = Stroke(width = 4f, cap = StrokeCap.Round))
            for (i in 0 until nDays) {
                val x = xs[i] * size.width
                val y = size.height * 0.9f - ys[i] * size.height * 0.8f
                drawCircle(lineColor, radius = 4f, center = Offset(x, y))
            }
        }
        Spacer(Modifier.height(16.dp))

        wheel.cores.forEach { e ->
            val c = counts[e.name] ?: 0
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    te(e.name),
                    Modifier.width(84.dp),
                    color = Color(e.color),
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                )
                Box(
                    Modifier
                        .weight(1f)
                        .height(22.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                ) {
                    Box(
                        Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(c.toFloat() / maxCount)
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(e.color)),
                    )
                }
                Text(
                    " $c",
                    Modifier.padding(start = 8.dp),
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }

        // ---- top sub-emotions ----
        val subCounts = filtered.mapNotNull { it.level2 }.groupingBy { it }.eachCount()
        val topSubs = subCounts.entries.sortedByDescending { it.value }.take(5)
        if (topSubs.isNotEmpty()) {
            Spacer(Modifier.height(16.dp))
            Text(
                t("top_sub"),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(6.dp))
            topSubs.forEach { (name, c) ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(te(name), fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    Text("$c", style = MaterialTheme.typography.labelLarge)
                }
            }
        }

        // ---- weekday pattern ----
        val cal = Calendar.getInstance()
        // Calendar.DAY_OF_WEEK: 1=Sun, 2=Mon, …, 7=Sat. We want Mon..Sun order.
        val weekdayOrder = listOf(2, 3, 4, 5, 6, 7, 1) // Mon..Sun
        val weekdayCounts = IntArray(8) // index 1..7
        filtered.forEach { e ->
            cal.timeInMillis = e.time
            weekdayCounts[cal.get(Calendar.DAY_OF_WEEK)]++
        }
        val maxWeekday = weekdayCounts.maxOrNull()?.coerceAtLeast(1) ?: 1
        val weekdayNames = remember { DateFormatSymbols(Locale.getDefault()).shortWeekdays }
        Spacer(Modifier.height(16.dp))
        Text(
            t("weekday_pattern"),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(6.dp))
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            weekdayOrder.forEach { dow ->
                val count = weekdayCounts[dow]
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        Modifier.height(80.dp),
                        contentAlignment = Alignment.BottomCenter,
                    ) {
                        // track stub so empty days stay visible
                        Box(
                            Modifier
                                .width(18.dp)
                                .height(4.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                        )
                        if (count > 0) {
                            Box(
                                Modifier
                                    .width(18.dp)
                                    .height((count.toFloat() / maxWeekday * 70f).dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(MaterialTheme.colorScheme.primary),
                            )
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        weekdayNames[dow].take(2),
                        fontSize = 11.sp,
                        style = MaterialTheme.typography.labelSmall,
                    )
                    Text(
                        "$count",
                        fontSize = 11.sp,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        // ---- time-of-day pattern ----
        val timeBuckets = listOf(
            t("morning") to 0,
            t("afternoon") to 0,
            t("evening") to 0,
            t("night") to 0,
        ).toMutableList()
        filtered.forEach { e ->
            cal.timeInMillis = e.time
            val hour = cal.get(Calendar.HOUR_OF_DAY)
            val idx = when (hour) {
                in 5..11 -> 0
                in 12..17 -> 1
                in 18..22 -> 2
                else -> 3
            }
            timeBuckets[idx] = timeBuckets[idx].copy(second = timeBuckets[idx].second + 1)
        }
        val maxTimeBucket = timeBuckets.maxOf { it.second }.coerceAtLeast(1)
        Spacer(Modifier.height(16.dp))
        Text(
            t("time_pattern"),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(6.dp))
        timeBuckets.forEach { (label, count) ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    label,
                    Modifier.width(84.dp),
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp,
                )
                Box(
                    Modifier
                        .weight(1f)
                        .height(22.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                ) {
                    Box(
                        Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(count.toFloat() / maxTimeBucket)
                            .clip(RoundedCornerShape(6.dp))
                            .background(MaterialTheme.colorScheme.primary),
                    )
                }
                Text(
                    " $count",
                    Modifier.padding(start = 8.dp),
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }

        // ---- primary wheel ----
        Spacer(Modifier.height(16.dp))
        Text(
            t("current_wheel"),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            t("wheel_${wheel.id}"),
            fontWeight = FontWeight.SemiBold,
        )

        // ---- export summary image ----
        Spacer(Modifier.height(20.dp))
        OutlinedButton(
            onClick = {
                val bitmap = renderSummaryBitmap(entries, days, lang)
                Exports.shareImage(ctx, bitmap, "infeel-summary.png")
            },
            modifier = Modifier.fillMaxWidth(),
        ) { Text(t("export_summary")) }
    }
}
