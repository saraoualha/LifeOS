package com.example.lifeos.feature.habits.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun HabitProgressRing(
    progressFraction: Float,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(60.dp)) {
        val strokeWidth = 8.dp.toPx()

        // Canvas draws in order.
        // Background track.
        drawArc(
            color = Color.LightGray,
            startAngle = -90f,
            sweepAngle = 360f,
            useCenter = false,
            style = Stroke(width = strokeWidth)
        )

        // Progress arc.
        drawArc(
            color = Color(0xFF7A8B6F), // our sage green
            startAngle = -90f,
            sweepAngle = progressFraction * 360f,
            useCenter = false,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
        )
    }
}

@Preview
@Composable
fun HabitProgressRingPreview() {
    HabitProgressRing(progressFraction = 0.6f)
}
