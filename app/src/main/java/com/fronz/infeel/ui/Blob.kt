package com.fronz.infeel.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

/** Stable pseudo-random seed per emotion word. */
fun seedFor(name: String): Double = ((abs(name.hashCode()) % 89) / 11.0) + 1.0

/**
 * Builds an irregular, rounded-corner polygon ("blob") around the origin,
 * deterministic for a given [seed] - same look on every device.
 */
fun buildBlobPath(R: Float, seed: Double, rightBulge: Float = 0f): Path {
    val n = 6
    val off = seed * 0.9
    val px = FloatArray(n)
    val py = FloatArray(n)
    for (k in 0 until n) {
        val a = (k.toDouble() / n) * 2.0 * PI + off
        val jitter = (0.78 + 0.34 * abs(sin(seed * 2.7 + k * 1.9)) +
            0.08 * sin(seed * 1.3 + k * 3.1))
        val r = R * jitter.toFloat()
        val c = cos(a).toFloat()
        px[k] = c * r * (1f + rightBulge * max(0f, c))
        py[k] = sin(a).toFloat() * r
    }

    val path = Path()
    for (i in 0 until n) {
        val p = i
        val prev = (i - 1 + n) % n
        val next = (i + 1) % n

        val dPrev = hypot((px[p] - px[prev]).toDouble(), (py[p] - py[prev]).toDouble()).toFloat()
        val dNext = hypot((px[p] - px[next]).toDouble(), (py[p] - py[next]).toDouble()).toFloat()
        val rc = min(0.32f * R, min(dPrev / 2 - 0.03f * R, dNext / 2 - 0.03f * R))

        var ux = px[prev] - px[p]
        var uy = py[prev] - py[p]
        var l = hypot(ux.toDouble(), uy.toDouble()).toFloat()
        ux /= l; uy /= l
        val ex = px[p] + ux * rc
        val ey = py[p] + uy * rc

        ux = px[next] - px[p]
        uy = py[next] - py[p]
        l = hypot(ux.toDouble(), uy.toDouble()).toFloat()
        ux /= l; uy /= l
        val xx = px[p] + ux * rc
        val xy = py[p] + uy * rc

        if (i == 0) path.moveTo(ex, ey) else path.lineTo(ex, ey)
        path.quadraticBezierTo(px[p], py[p], xx, xy)
    }
    path.close()
    return path
}

/** A blob button: irregular rounded outline, soft fill, face icon + label. */
@Composable
fun BlobButton(
    color: Color,
    label: String,
    seed: Double,
    modifier: Modifier = Modifier,
    face: String? = null,
    fontSize: TextUnit,
    faceSize: Dp = Dp.Unspecified,
    onClick: (() -> Unit)? = null,
    showInfo: Boolean = false,
    onInfo: (() -> Unit)? = null,
    radiusDivisor: Float = 2.55f,
    rightBulge: Float = 0f,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.88f else 1f,
        animationSpec = tween(durationMillis = 120),
        label = "blobScale",
    )
    val fillAlpha by animateFloatAsState(
        targetValue = if (pressed) 0.22f else 0.14f,
        animationSpec = tween(durationMillis = 120),
        label = "blobFill",
    )
    val m = if (onClick != null)
        modifier
            .scale(scale)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
    else modifier
    val density = LocalDensity.current
    val strokePx = with(density) { 2.dp.toPx() }
    Box(m) {
        BoxWithConstraints(Modifier.matchParentSize()) {
            val r = minOf(maxWidth, maxHeight) / 2f
            Canvas(Modifier.matchParentSize()) {
                val R = size.minDimension / radiusDivisor
                val path = buildBlobPath(R, seed, rightBulge)
                withTransform({ translate(size.width / 2f, size.height / 2f) }) {
                    drawPath(path, color.copy(alpha = fillAlpha))
                    drawPath(path, color, style = Stroke(width = strokePx))
                }
            }
            Column(
                Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                if (face != null) {
                    val fs = if (faceSize == Dp.Unspecified) (fontSize.value * 2.6f).dp else faceSize
                    FaceIcon(emotion = face, color = color, sizeDp = fs)
                }
                Text(
                    text = label,
                    color = color,
                    fontWeight = FontWeight.Bold,
                    fontSize = fontSize,
                    textAlign = TextAlign.Center,
                )
            }
            if (showInfo && onInfo != null) {
                // sit on the blob rim (45° diagonal), not in the empty box corner
                Box(
                    Modifier
                        .align(Alignment.Center)
                        .offset(x = r * 0.44f, y = -r * 0.44f)
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(color.copy(alpha = 0.16f))
                        .clickable { onInfo() },
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        Icons.Outlined.Info,
                        contentDescription = null,
                        tint = color,
                        modifier = Modifier.size(12.dp),
                    )
                }
            }
        }
    }
}

/**
 * Monochrome line-art face per core emotion - the same set of faces as in
 * the design prototype (happy, surprised, unsure, bad, sad, disgusted,
 * angry, fearful).
 */
@Composable
fun FaceIcon(emotion: String, color: Color, sizeDp: Dp, modifier: Modifier = Modifier) {
    val mapped = when (emotion) {
        "Mad" -> "Angry"
        "Scared", "Afraid" -> "Fearful"
        "Joyful", "Powerful", "Peaceful" -> "Happy"
        else -> emotion
    }
    Canvas(modifier.size(sizeDp)) {
        val u = size.width / 56f
        val cx = size.width / 2f
        val cy = size.height / 2f
        fun x(v: Float) = cx + v * u
        fun y(v: Float) = cy + v * u
        val stroke = Stroke(width = 5f * u, cap = StrokeCap.Round)

        fun dot(px: Float, py: Float) = drawCircle(
            color, radius = 4.5f * u, center = Offset(x(px), y(py)),
        )
        fun circleStroke(px: Float, py: Float, r: Float) = drawCircle(
            color, radius = r * u, center = Offset(x(px), y(py)), style = stroke,
        )
        fun line(x1: Float, y1: Float, x2: Float, y2: Float) = drawLine(
            color,
            Offset(x(x1), y(y1)),
            Offset(x(x2), y(y2)),
            strokeWidth = 5f * u,
            cap = StrokeCap.Round,
        )
        fun quad(x1: Float, y1: Float, qx: Float, qy: Float, x2: Float, y2: Float) {
            val p = Path()
            p.moveTo(x(x1), y(y1))
            p.quadraticBezierTo(x(qx), y(qy), x(x2), y(y2))
            drawPath(p, color, style = stroke)
        }
        fun wave(yv: Float, w: Float) {
            val p = Path()
            p.moveTo(x(-w), y(yv))
            p.quadraticBezierTo(x(-w / 2), y(yv - 6), x(0f), y(yv))
            p.quadraticBezierTo(x(w / 2), y(yv + 6), x(w), y(yv))
            drawPath(p, color, style = stroke)
        }

        when (mapped) {
            "Happy" -> {
                dot(-14f, -8f); dot(14f, -8f)
                quad(-18f, 6f, 0f, 24f, 18f, 6f)
            }
            "Surprised" -> {
                dot(-14f, -10f); dot(14f, -10f)
                circleStroke(0f, 12f, 8f)
            }
            "Unsure" -> {
                quad(-20f, -16f, -13f, -24f, -6f, -18f)
                quad(8f, -18f, 15f, -22f, 20f, -14f)
                dot(-13f, -5f); dot(13f, -5f)
                wave(12f, 16f)
            }
            "Bad" -> {
                quad(-20f, -14f, -12f, -18f, -6f, -12f)
                quad(6f, -12f, 12f, -18f, 20f, -14f)
                dot(-13f, -3f); dot(13f, -3f)
                quad(-14f, 14f, 0f, 7f, 14f, 14f)
            }
            "Sad" -> {
                dot(-14f, -8f); dot(14f, -8f)
                quad(-14f, 16f, 0f, 4f, 14f, 16f)
                // tear
                val p = Path()
                p.moveTo(x(-24f), y(-2f))
                p.quadraticBezierTo(x(-20f), y(6f), x(-24f), y(8f))
                p.quadraticBezierTo(x(-28f), y(6f), x(-24f), y(-2f))
                drawPath(p, color)
            }
            "Disgusted" -> {
                quad(-20f, -8f, -12f, -2f, -6f, -9f)
                quad(6f, -9f, 12f, -2f, 20f, -8f)
                dot(-13f, 2f); dot(13f, 2f)
                wave(16f, 14f)
            }
            "Angry" -> {
                line(-22f, -18f, -8f, -9f)
                line(8f, -9f, 22f, -18f)
                dot(-13f, 0f); dot(13f, 0f)
                quad(-14f, 16f, 0f, 6f, 14f, 16f)
            }
            "Fearful" -> {
                quad(-21f, -18f, -13f, -25f, -5f, -19f)
                quad(5f, -19f, 13f, -25f, 21f, -18f)
                circleStroke(-13f, -5f, 6f)
                circleStroke(13f, -5f, 6f)
                circleStroke(0f, 12f, 5f)
            }
        }
    }
}
