package com.wiom.reportcard.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import com.wiom.reportcard.data.model.WorkItemFilter
import com.wiom.reportcard.ui.strings.LocalLanguage
import com.wiom.reportcard.ui.strings.filterLabel
import com.wiom.reportcard.ui.theme.*

@Composable
fun FilterChips(
    selectedFilter: WorkItemFilter,
    onFilterSelected: (WorkItemFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    val language = LocalLanguage.current

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        WorkItemFilter.entries.forEach { filter ->
            val isSelected = filter == selectedFilter
            FilterChip(
                label = filterLabel(filter, language),
                isSelected = isSelected,
                chipColor = when {
                    isSelected && filter == WorkItemFilter.ALL -> ChipColor.YELLOW
                    isSelected -> ChipColor.PINK
                    else -> ChipColor.OUTLINED
                },
                onClick = { onFilterSelected(filter) }
            )
        }
    }
}

private enum class ChipColor {
    YELLOW, PINK, OUTLINED
}

@Composable
private fun FilterChip(
    label: String,
    isSelected: Boolean,
    chipColor: ChipColor,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    val bgColor = when (chipColor) {
        ChipColor.YELLOW -> ChipYellowBg
        ChipColor.PINK -> ChipPinkBg
        ChipColor.OUTLINED -> White
    }
    val borderColor = when (chipColor) {
        ChipColor.YELLOW -> ChipYellowBorder
        ChipColor.PINK -> ChipPinkBorder
        ChipColor.OUTLINED -> ChipOutlinedBorder
    }
    val textColor = when (chipColor) {
        ChipColor.YELLOW -> Gray900
        ChipColor.PINK -> PinkActive
        ChipColor.OUTLINED -> Gray600
    }

    Box(
        modifier = Modifier
            .clip(shape)
            .background(bgColor, shape)
            .border(1.dp, borderColor, shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
        )
    }
}
