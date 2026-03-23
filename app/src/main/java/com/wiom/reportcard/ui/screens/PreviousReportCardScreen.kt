package com.wiom.reportcard.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.data.model.PreviousReportEntry
import com.wiom.reportcard.ui.strings.AppLanguage
import com.wiom.reportcard.ui.strings.LocalLanguage
import com.wiom.reportcard.ui.strings.S
import com.wiom.reportcard.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PreviousReportCardScreen(
    entries: List<PreviousReportEntry>,
    onBackClick: () -> Unit,
    onEntryClick: (PreviousReportEntry) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = S.previousReportCard,
                        color = White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PurplePrimary
                )
            )
        }
    ) { paddingValues ->
        if (entries.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(White),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = when (LocalLanguage.current) {
                        AppLanguage.HINDI -> "कोई पिछला रिपोर्ट कार्ड नहीं है"
                        AppLanguage.ENGLISH -> "No previous report cards"
                    },
                    fontSize = 14.sp,
                    color = Gray500,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(White)
            ) {
                items(entries) { entry ->
                    PreviousReportRow(
                        entry = entry,
                        onClick = { onEntryClick(entry) }
                    )
                    @Suppress("DEPRECATION") Divider(
                        color = Gray200,
                        thickness = 1.dp
                    )
                }
            }
        }
    }
}

@Composable
private fun PreviousReportRow(
    entry: PreviousReportEntry,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = entry.dateRange,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Gray800
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "View",
            tint = PinkActive,
            modifier = Modifier.size(24.dp)
        )
    }
}
