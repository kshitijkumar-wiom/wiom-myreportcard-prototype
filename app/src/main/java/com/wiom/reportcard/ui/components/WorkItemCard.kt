package com.wiom.reportcard.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.data.model.WorkItem
import com.wiom.reportcard.data.model.WorkItemStatus
import com.wiom.reportcard.data.model.WorkItemType
import com.wiom.reportcard.ui.theme.*

@Composable
fun WorkItemCard(
    item: WorkItem,
    modifier: Modifier = Modifier
) {
    val headerBgColor = when (item.type) {
        WorkItemType.SERVICE_TICKET -> ServiceTicketHeaderBg
        WorkItemType.INSTALLATION -> InstallationHeaderBg
    }
    val headerTextColor = when (item.type) {
        WorkItemType.SERVICE_TICKET -> RedDark
        WorkItemType.INSTALLATION -> GreenDark
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column {
            // Header bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(headerBgColor)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.typeLabel,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = headerTextColor
                )
                Text(
                    text = " \u2022 ",
                    fontSize = 12.sp,
                    color = headerTextColor
                )
                Text(
                    text = item.customerName,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = headerTextColor,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                StatusBadge(status = item.status)
            }

            // Body
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "Ticket ID : ${item.ticketId}",
                    fontSize = 10.sp,
                    color = Gray500,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = item.dateInfo,
                    fontSize = 10.sp,
                    color = Gray500,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(Gray200)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Person name
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Person",
                        tint = Gray500,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = item.personName,
                        fontSize = 12.sp,
                        color = Gray800,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Issue description
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Build,
                        contentDescription = "Issue",
                        tint = Gray500,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = item.issueDescription,
                        fontSize = 12.sp,
                        color = Gray600,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

/**
 * Status badge (+1 green or 0 red) shown on card headers.
 */
@Composable
fun StatusBadge(status: WorkItemStatus) {
    val bgColor = when (status) {
        WorkItemStatus.SUCCESS -> GreenBadge
        WorkItemStatus.FAILED -> RedBadge
    }
    val text = when (status) {
        WorkItemStatus.SUCCESS -> "+1"
        WorkItemStatus.FAILED -> "0"
    }

    Box(
        modifier = Modifier
            .size(28.dp)
            .background(bgColor, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = White
        )
    }
}
