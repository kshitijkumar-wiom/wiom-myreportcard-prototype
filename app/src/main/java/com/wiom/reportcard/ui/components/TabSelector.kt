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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.data.model.ReportCardTab
import com.wiom.reportcard.ui.strings.LocalLanguage
import com.wiom.reportcard.ui.strings.tabLabel
import com.wiom.reportcard.ui.theme.*

@Composable
fun TabSelector(
    selectedTab: ReportCardTab,
    onTabSelected: (ReportCardTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val language = LocalLanguage.current

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        ReportCardTab.entries.forEach { tab ->
            val isSelected = tab == selectedTab
            val shape = when (tab) {
                ReportCardTab.SERVICE_STRIKE_RATE -> RoundedCornerShape(
                    topStart = 20.dp, bottomStart = 20.dp,
                    topEnd = 0.dp, bottomEnd = 0.dp
                )
                ReportCardTab.DEVICE_CATCH_RATE -> RoundedCornerShape(
                    topStart = 0.dp, bottomStart = 0.dp,
                    topEnd = 20.dp, bottomEnd = 20.dp
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(shape)
                    .then(
                        if (isSelected) {
                            Modifier.background(PinkActive, shape)
                        } else {
                            Modifier
                                .background(White, shape)
                                .border(1.dp, Gray300, shape)
                        }
                    )
                    .clickable { onTabSelected(tab) }
                    .padding(vertical = 10.dp, horizontal = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tabLabel(tab, language),
                    color = if (isSelected) White else Gray700,
                    fontSize = 12.sp,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )
            }
        }
    }
}
