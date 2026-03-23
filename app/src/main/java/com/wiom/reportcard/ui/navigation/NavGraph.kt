package com.wiom.reportcard.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.wiom.reportcard.ui.screens.*
import com.wiom.reportcard.ui.theme.Gray600
import com.wiom.reportcard.ui.theme.White
import com.wiom.reportcard.viewmodel.ReportCardViewModel

object Routes {
    const val HOME = "home"
    const val REPORT_CARD = "report_card"
    const val PREVIOUS_REPORTS = "previous_reports"
    const val PREVIOUS_REPORT_DETAIL = "previous_report_detail/{reportId}"

    fun previousReportDetail(reportId: String) = "previous_report_detail/$reportId"
}

@Composable
fun WiomNavGraph(
    navController: NavHostController,
    viewModel: ReportCardViewModel
) {
    val currentReportCard by viewModel.currentReportCard.collectAsState()
    val previousReports by viewModel.previousReports.collectAsState()
    val drawerMenuItems by viewModel.drawerMenuItems.collectAsState()
    val language by viewModel.language.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                menuItems = drawerMenuItems,
                onReportCardClick = {
                    navController.navigate(Routes.REPORT_CARD)
                },
                currentLanguage = language,
                onLanguageChanged = { viewModel.setLanguage(it) }
            )
        }

        composable(Routes.REPORT_CARD) {
            ReportCardScreen(
                reportData = currentReportCard,
                onBackClick = {
                    navController.popBackStack()
                },
                onPreviousReportClick = {
                    navController.navigate(Routes.PREVIOUS_REPORTS)
                }
            )
        }

        composable(Routes.PREVIOUS_REPORTS) {
            PreviousReportCardScreen(
                entries = previousReports,
                onBackClick = {
                    navController.popBackStack()
                },
                onEntryClick = { entry ->
                    navController.navigate(Routes.previousReportDetail(entry.id))
                }
            )
        }

        composable(
            route = Routes.PREVIOUS_REPORT_DETAIL,
            arguments = listOf(
                navArgument("reportId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val reportId = backStackEntry.arguments?.getString("reportId") ?: ""
            val reportEntry = remember(reportId, language) {
                viewModel.getPreviousReportById(reportId)
            }

            if (reportEntry != null) {
                PreviousReportDetailScreen(
                    dateRange = reportEntry.dateRange,
                    reportData = reportEntry.reportData,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            } else {
                // Fallback for invalid report ID
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(White),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "Report not found", color = Gray600)
                }
            }
        }
    }
}
