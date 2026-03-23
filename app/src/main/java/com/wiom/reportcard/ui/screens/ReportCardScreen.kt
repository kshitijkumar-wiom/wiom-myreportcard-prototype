package com.wiom.reportcard.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.data.model.ReportCardData
import com.wiom.reportcard.data.model.ReportCardTab
import com.wiom.reportcard.ui.components.CatchRateSection
import com.wiom.reportcard.ui.components.StrikeRateSection
import com.wiom.reportcard.ui.components.TabSelector
import com.wiom.reportcard.ui.strings.S
import com.wiom.reportcard.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportCardScreen(
    reportData: ReportCardData,
    onBackClick: () -> Unit,
    onPreviousReportClick: () -> Unit
) {
    var selectedTab by rememberSaveable { mutableStateOf(ReportCardTab.SERVICE_STRIKE_RATE) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = S.yourReportCard,
                            color = White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = S.previousReportCards,
                            color = White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier
                                .clickable { onPreviousReportClick() }
                                .padding(8.dp)
                        )
                    }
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Gray50)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            TabSelector(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            when (selectedTab) {
                ReportCardTab.SERVICE_STRIKE_RATE -> {
                    StrikeRateSection(reportData = reportData)
                }
                ReportCardTab.DEVICE_CATCH_RATE -> {
                    CatchRateSection(reportData = reportData)
                }
            }
        }
    }
}
