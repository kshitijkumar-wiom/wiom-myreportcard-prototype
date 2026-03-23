package com.wiom.reportcard.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.ui.theme.*
import com.wiom.reportcard.ui.util.formatPercentage

/**
 * Custom progress bar with a target marker (e.g. 90%).
 * - Red/green section represents the actual rate
 * - Yellow section extends to the target
 * - Gray is the remainder
 * - A dashed marker line shows the target percentage
 *
 * Uses BoxWithConstraints to correctly position the target marker
 * regardless of screen width.
 */
@Composable
fun RateProgressBar(
    currentPercentage: Float,
    targetPercentage: Float = 90f,
    modifier: Modifier = Modifier
) {
    val normalizedCurrent = (currentPercentage / 100f).coerceIn(0f, 1f)
    val normalizedTarget = (targetPercentage / 100f).coerceIn(0f, 1f)

    Column(modifier = modifier.fillMaxWidth()) {
        // Target percentage label positioned above the marker
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val targetOffset = maxWidth * normalizedTarget
            Text(
                text = "${targetPercentage.toInt()}%",
                fontSize = 10.sp,
                color = Gray600,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(start = targetOffset - 10.dp)
            )
        }

        Spacer(modifier = Modifier.height(2.dp))

        // Progress bar with segments
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
        ) {
            val barWidth = maxWidth

            // Background (gray)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(6.dp))
                    .background(ProgressGray)
            )

            // If current < target, show yellow up to target
            if (normalizedCurrent < normalizedTarget) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(normalizedTarget)
                        .clip(RoundedCornerShape(6.dp))
                        .background(ProgressYellow)
                )
            }

            // Green filled section (actual progress)
            if (normalizedCurrent > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(normalizedCurrent)
                        .clip(RoundedCornerShape(6.dp))
                        .background(ProgressGreen)
                )
            }

            // Target marker line
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(2.dp)
                    .offset(x = barWidth * normalizedTarget)
                    .background(Gray700)
                    .align(Alignment.CenterStart)
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Current percentage label
        Box(
            modifier = Modifier
                .background(
                    color = if (currentPercentage >= targetPercentage) GreenLight else RedLight,
                    shape = RoundedCornerShape(4.dp)
                )
                .padding(horizontal = 8.dp, vertical = 2.dp)
        ) {
            Text(
                text = formatPercentage(currentPercentage),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (currentPercentage >= targetPercentage) GreenDark else RedDark
            )
        }
    }
}
