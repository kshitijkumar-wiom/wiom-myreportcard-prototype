package com.wiom.reportcard.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.data.model.RateBreakdown
import com.wiom.reportcard.ui.strings.S
import com.wiom.reportcard.ui.theme.*
import com.wiom.reportcard.ui.util.formatPercentage

@Composable
fun RateBreakdownTable(
    title: String,
    breakdown: RateBreakdown,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = Gray800,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Gray200, RoundedCornerShape(4.dp))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Gray100)
                    .padding(vertical = 8.dp, horizontal = 4.dp)
            ) {
                TableCell(text = S.onTime, modifier = Modifier.weight(1f), isHeader = true)
                TableCell(text = S.late, modifier = Modifier.weight(1f), isHeader = true)
                TableCell(text = S.yourStrikeRate, modifier = Modifier.weight(1f), isHeader = true)
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(Gray200)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp, horizontal = 4.dp)
            ) {
                TableCell(
                    text = "${breakdown.successCount}",
                    modifier = Modifier.weight(1f),
                    isHeader = false
                )
                TableCell(
                    text = "${breakdown.totalCount}",
                    modifier = Modifier.weight(1f),
                    isHeader = false
                )
                TableCell(
                    text = formatPercentage(breakdown.ratePercentage),
                    modifier = Modifier.weight(1f),
                    isHeader = false,
                    isBold = true
                )
            }
        }
    }
}

@Composable
private fun TableCell(
    text: String,
    modifier: Modifier = Modifier,
    isHeader: Boolean = false,
    isBold: Boolean = false
) {
    Text(
        text = text,
        fontSize = if (isHeader) 10.sp else 13.sp,
        fontWeight = when {
            isHeader -> FontWeight.Medium
            isBold -> FontWeight.Bold
            else -> FontWeight.Normal
        },
        color = if (isHeader) Gray600 else Gray900,
        textAlign = TextAlign.Center,
        modifier = modifier.padding(horizontal = 4.dp),
        maxLines = 2
    )
}
