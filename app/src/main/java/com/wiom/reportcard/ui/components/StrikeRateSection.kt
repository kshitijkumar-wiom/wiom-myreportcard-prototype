package com.wiom.reportcard.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.data.model.ReportCardData
import com.wiom.reportcard.data.model.WorkItemFilter
import com.wiom.reportcard.data.model.WorkItemType
import com.wiom.reportcard.ui.strings.S
import com.wiom.reportcard.ui.theme.*
import com.wiom.reportcard.ui.util.formatPercentage

@Composable
fun StrikeRateSection(
    reportData: ReportCardData,
    modifier: Modifier = Modifier
) {
    var selectedFilter by rememberSaveable { mutableStateOf(WorkItemFilter.ALL) }

    val filteredItems = when (selectedFilter) {
        WorkItemFilter.ALL -> reportData.strikeRateWorkItems
        WorkItemFilter.SERVICE_TICKET -> reportData.strikeRateWorkItems.filter {
            it.type == WorkItemType.SERVICE_TICKET
        }
        WorkItemFilter.INSTALLATION -> reportData.strikeRateWorkItems.filter {
            it.type == WorkItemType.INSTALLATION
        }
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = S.thisMonthStrikeRate,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Gray800,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = formatPercentage(reportData.strikeRatePercentage),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (reportData.strikeRatePercentage >= reportData.targetPercentage)
                            GreenDark else RedDark
                    )
                }

                Text(
                    text = reportData.dateRange,
                    fontSize = 11.sp,
                    color = Gray500,
                    modifier = Modifier.padding(top = 2.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                RateProgressBar(
                    currentPercentage = reportData.strikeRatePercentage,
                    targetPercentage = reportData.targetPercentage
                )

                Spacer(modifier = Modifier.height(12.dp))

                WarningBanner()
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        RateBreakdownTable(
            title = S.strikeRateBreakdown,
            breakdown = reportData.strikeRateBreakdown,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = S.workDoneSoFar,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Gray800,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        FilterChips(
            selectedFilter = selectedFilter,
            onFilterSelected = { selectedFilter = it }
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (filteredItems.isEmpty()) {
            EmptyState()
        } else {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                filteredItems.forEach { item ->
                    WorkItemCard(item = item)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
