package com.wiom.reportcard.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.data.model.ReportCardData
import com.wiom.reportcard.ui.strings.S
import com.wiom.reportcard.ui.theme.*
import com.wiom.reportcard.ui.util.formatPercentage

@Composable
fun CatchRateSection(
    reportData: ReportCardData,
    modifier: Modifier = Modifier
) {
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
                        text = S.thisMonthCatchRate,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Gray800,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = formatPercentage(reportData.catchRatePercentage),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (reportData.catchRatePercentage >= reportData.targetPercentage)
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
                    currentPercentage = reportData.catchRatePercentage,
                    targetPercentage = reportData.targetPercentage
                )

                Spacer(modifier = Modifier.height(12.dp))

                WarningBanner()
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        RateBreakdownTable(
            title = S.catchRateBreakdown,
            breakdown = reportData.catchRateBreakdown,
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

        Spacer(modifier = Modifier.height(12.dp))

        if (reportData.deviceWorkItems.isEmpty()) {
            EmptyState()
        } else {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                reportData.deviceWorkItems.forEach { item ->
                    DeviceWorkItemCard(item = item)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
