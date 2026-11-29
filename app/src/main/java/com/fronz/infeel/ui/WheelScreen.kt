package com.fronz.infeel.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fronz.infeel.model.EmotionWheel
import com.fronz.infeel.model.colorOf
import com.fronz.infeel.model.wheelById
import com.fronz.infeel.vm.AppViewModel
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * The feeling wheel with 3 levels:
 *  Level 1: 8 core emotions around the center ("How do you feel?").
 *  Level 2: the chosen core sits in the middle, its sub emotions around it.
 *           Tapping the center saves (core only), tapping outside dives deeper.
 *  Level 3: the chosen sub emotion sits in the middle, specific feelings around.
 *           Tapping the center saves (core + sub), tapping outside saves all three.
 */
@Composable
fun WheelScreen(vm: AppViewModel) {
    var level by remember { mutableStateOf(1) }
    var core by remember { mutableStateOf<String?>(null) }
    var sub by remember { mutableStateOf<String?>(null) }
    val wheelId by vm.wheelId.collectAsState()
    val wheel = wheelById(wheelId)
    LaunchedEffect(wheel.id) {
        level = 1
        core = null
        sub = null
    }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val savedMsg = t("saved")
    val addNoteLabel = t("add_note")
    var noteFor by remember { mutableStateOf<Pair<Long, String>?>(null) }
    val showDescriptions by vm.showDescriptions.collectAsState()
    var infoEmotion by remember { mutableStateOf<Pair<String, String?>?>(null) }

    fun doSave(a: String?, b: String?, c: String?) {
        if (a == null) return
        vm.save(a, b, c) { id ->
            scope.launch {
                val result = snackbarHostState.showSnackbar(
                    savedMsg,
                    actionLabel = addNoteLabel,
                    duration = SnackbarDuration.Short,
                )
                if (result == SnackbarResult.ActionPerformed) {
                    val name = c ?: b ?: a
                    if (name != null) noteFor = id to name
                }
            }
        }
        level = 1
        core = null
        sub = null
    }

    BackHandler(enabled = level > 1) {
        if (level == 3) {
            level = 2
            sub = null
        } else {
            level = 1
            core = null
        }
    }

    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
            WheelLayout(
                level = level,
                core = core,
                sub = sub,
                showDescriptions = showDescriptions,
                wheel = wheel,
                onRingClick = { name ->
                    when (level) {
                        1 -> {
                            core = name
                            level = 2
                        }
                        2 -> {
                            if (wheel.level3[name].isNullOrEmpty()) {
                                // no level-3 children (e.g. "Embarrassed") -> save level 2 directly
                                doSave(core, name, null)
                            } else {
                                sub = name
                                level = 3
                            }
                        }
                        else -> doSave(core, sub, name)
                    }
                },
                onCenterClick = {
                    when (level) {
                        2 -> doSave(core, null, null)
                        3 -> doSave(core, sub, null)
                    }
                },
                onInfo = { name, parent -> infoEmotion = name to parent },
            )
            SnackbarHost(snackbarHostState, Modifier.align(Alignment.BottomCenter))
        }
        // Level 1: subtly show the active wheel; level 2/3: the save hint.
        Text(
            if (level > 1) t("tap_center_save") else t("wheel_${wheel.id}"),
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp),
        )
    }

    noteFor?.let { (id, emotion) ->
        NoteDialog(
            title = t("why_feel").replace("%1s", te(emotion).lowercase()),
            initialNote = "",
            onSave = { vm.updateNote(id, it) },
            onDismiss = { noteFor = null },
        )
    }

    infoEmotion?.let { (name, parent) ->
        AlertDialog(
            onDismissRequest = { infoEmotion = null },
            icon = { Icon(Icons.Outlined.Info, contentDescription = null) },
            title = { Text(te(name)) },
            text = {
                Column {
                    if (parent != null) {
                        Text(
                            t("part_of").replace("%1s", te(parent)),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Text(td(name, parent))
                }
            },
            confirmButton = {
                TextButton(onClick = { infoEmotion = null }) { Text(t("ok")) }
            },
        )
    }
}

@Composable
private fun WheelLayout(
    level: Int,
    core: String?,
    sub: String?,
    showDescriptions: Boolean,
    wheel: EmotionWheel,
    onRingClick: (String) -> Unit,
    onCenterClick: () -> Unit,
    onInfo: (String, String?) -> Unit,
) {
    BoxWithConstraints(
        Modifier
            // Size the square by the smaller constraint so the wheel fits
            // in landscape too (width-first would overflow the height there).
            .aspectRatio(1f, matchHeightConstraintsFirst = true)
            .clipToBounds(),
    ) {
        val s = maxWidth
        val coreColor = core?.let { Color(colorOf(it)) }
        val onSurface = MaterialTheme.colorScheme.onSurface

        val ringItems: List<Pair<String, Color>> = when (level) {
            1 -> wheel.cores.map { it.name to Color(it.color) }
            2 -> (wheel.level2[core] ?: emptyList()).map { it to (coreColor ?: Color.Gray) }
            else -> (wheel.level3[sub] ?: emptyList()).map { it to (coreColor ?: Color.Gray) }
        }

        val ring = s * 0.315f
        // Shrink blobs when many items share the ring so they don't overlap:
        // blob diameter ≈ boxSide / 1.1, available arc per item ≈ 2π·ring / count
        val boxSide = if (level == 1) {
            s * 0.40f
        } else {
            minOf(s * 0.34f, s * 2.6f / ringItems.size.coerceAtLeast(1))
        }

        ringItems.forEachIndexed { i, (name, color) ->
            key(level, name) {
                var appeared by remember { mutableStateOf(false) }
                LaunchedEffect(Unit) { appeared = true }
                val pop by animateFloatAsState(
                    targetValue = if (appeared) 1f else 0f,
                    animationSpec = tween(durationMillis = 220, delayMillis = i * 35),
                    label = "pop",
                )
                val ang = -PI / 2 + (i * 2 * PI) / ringItems.size
                val cx = s / 2 + ring * cos(ang).toFloat()
                val cy = s / 2 + ring * sin(ang).toFloat()
                BlobButton(
                    color = color,
                    label = te(name),
                    seed = seedFor(name),
                    face = if (level == 1) name else null,
                    fontSize = (s.value * 0.030f).sp,
                    onClick = { onRingClick(name) },
                    showInfo = showDescriptions,
                    onInfo = { onInfo(name, if (level == 1) null else if (level == 2) core else sub) },
                    radiusDivisor = if (level == 1) 2.55f else 2.2f,
                    rightBulge = if (name == "Out of control") 0.22f else 0f,
                    modifier = Modifier
                        .offset(x = cx - boxSide / 2, y = cy - boxSide / 2)
                        .size(boxSide)
                        .graphicsLayer {
                            val sc = 0.6f + 0.4f * pop
                            scaleX = sc
                            scaleY = sc
                            alpha = pop
                        },
                )
            }
        }

        // ---- center node ----
        val centerInteraction = remember { MutableInteractionSource() }
        val centerPressed by centerInteraction.collectIsPressedAsState()
        val centerScale by animateFloatAsState(
            targetValue = if (centerPressed) 0.92f else 1f,
            animationSpec = tween(durationMillis = 120),
            label = "centerScale",
        )
        Box(
            Modifier
                .align(Alignment.Center)
                .size(s * 0.38f)
                .scale(centerScale)
                .clickable(
                    enabled = level > 1,
                    interactionSource = centerInteraction,
                    indication = null,
                ) { onCenterClick() },
            contentAlignment = Alignment.Center,
        ) {
            AnimatedContent(
                targetState = level,
                transitionSpec = {
                    (fadeIn(tween(220)) + scaleIn(tween(220), initialScale = 0.85f)) togetherWith
                        (fadeOut(tween(160)) + scaleOut(tween(160), targetScale = 0.9f))
                },
                label = "centerContent",
            ) { lv ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(16.dp),
            ) {
                when (lv) {
                    1 -> Text(
                        t("how_do_you_feel"),
                        color = onSurface,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = (s.value * 0.036f).sp,
                        textAlign = TextAlign.Center,
                    )
                    2 -> {
                        FaceIcon(
                            emotion = core ?: "",
                            color = coreColor ?: Color.Gray,
                            sizeDp = s * 0.16f,
                        )
                        Text(
                            te(core ?: ""),
                            color = coreColor ?: Color.Gray,
                            fontWeight = FontWeight.Bold,
                            fontSize = (s.value * 0.046f).sp,
                            textAlign = TextAlign.Center,
                        )
                    }
                    else -> {
                        FaceIcon(
                            emotion = core ?: "",
                            color = coreColor ?: Color.Gray,
                            sizeDp = s * 0.16f,
                        )
                        Text(
                            te(sub ?: ""),
                            color = coreColor ?: Color.Gray,
                            fontWeight = FontWeight.Bold,
                            fontSize = (s.value * 0.042f).sp,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
            }
        }
    }
}
