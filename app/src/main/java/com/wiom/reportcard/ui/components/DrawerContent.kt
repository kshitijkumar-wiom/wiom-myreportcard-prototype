@file:Suppress("DEPRECATION")

package com.wiom.reportcard.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.data.mock.MockData
import com.wiom.reportcard.data.model.DrawerMenuIcon
import com.wiom.reportcard.data.model.DrawerMenuItem
import com.wiom.reportcard.ui.theme.*

@Composable
fun DrawerContent(
    menuItems: List<DrawerMenuItem>,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .width(280.dp)
            .background(White)
    ) {
        // Header with partner info
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(PurplePrimary)
                .padding(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(PurpleLight),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = MockData.PARTNER_NAME.take(1).uppercase(),
                    color = White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = MockData.PARTNER_NAME,
                color = White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = MockData.PARTNER_ID,
                color = White.copy(alpha = 0.7f),
                fontSize = 12.sp
            )
        }

        // Menu items
        LazyColumn(modifier = Modifier.weight(1f)) {
            itemsIndexed(menuItems) { index, item ->
                DrawerMenuItemRow(
                    item = item,
                    onClick = { onItemClick(index) }
                )
                if (index < menuItems.lastIndex) {
                    Divider(
                        color = Gray200,
                        thickness = 0.5.dp,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }

        // Version info
        Divider(color = Gray200)
        Text(
            text = MockData.APP_VERSION,
            fontSize = 11.sp,
            color = Gray500,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
private fun DrawerMenuItemRow(
    item: DrawerMenuItem,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = getIconForType(item.iconType),
            contentDescription = item.title,
            tint = Gray700,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Gray900,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (item.subtitle.isNotEmpty()) {
                Text(
                    text = item.subtitle,
                    fontSize = 11.sp,
                    color = Gray500,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = Gray400,
            modifier = Modifier.size(18.dp)
        )
    }
}

private fun getIconForType(iconType: DrawerMenuIcon): ImageVector {
    return when (iconType) {
        DrawerMenuIcon.REPORT_CARD -> Icons.Default.Assessment
        DrawerMenuIcon.WALLET -> Icons.Default.AccountBalanceWallet
        DrawerMenuIcon.NET_BOX -> Icons.Default.Router
        DrawerMenuIcon.PARTNER_WALL -> Icons.Default.Badge
        DrawerMenuIcon.TICK_PAYMENT -> Icons.Default.Payment
        DrawerMenuIcon.TEAM_MANAGE -> Icons.Default.Groups
        DrawerMenuIcon.LANGUAGE -> Icons.Default.Language
        DrawerMenuIcon.DASHBOARD -> Icons.Default.Dashboard
        DrawerMenuIcon.FIELD_SCREEN -> Icons.Default.Home
        DrawerMenuIcon.CLOSE_PERFORM -> Icons.AutoMirrored.Filled.TrendingUp
        DrawerMenuIcon.FAQ -> Icons.AutoMirrored.Filled.Help
        DrawerMenuIcon.LOGOUT -> Icons.AutoMirrored.Filled.ExitToApp
    }
}
