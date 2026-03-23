package com.wiom.reportcard.viewmodel

import androidx.lifecycle.ViewModel
import com.wiom.reportcard.data.model.*
import com.wiom.reportcard.data.repository.ReportCardRepository
import com.wiom.reportcard.ui.strings.AppLanguage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for the Report Card flow.
 * Manages state for current report card, previous reports, language, and UI state.
 */
class ReportCardViewModel : ViewModel() {

    private val repository = ReportCardRepository()

    // Language selection
    private val _language = MutableStateFlow(AppLanguage.HINDI)
    val language: StateFlow<AppLanguage> = _language.asStateFlow()

    // Current report card data
    private val _currentReportCard = MutableStateFlow(repository.getCurrentReportCard(_language.value))
    val currentReportCard: StateFlow<ReportCardData> = _currentReportCard.asStateFlow()

    // Previous report entries list
    private val _previousReports = MutableStateFlow(repository.getPreviousReportEntries(_language.value))
    val previousReports: StateFlow<List<PreviousReportEntry>> = _previousReports.asStateFlow()

    // Drawer menu items
    private val _drawerMenuItems = MutableStateFlow(repository.getDrawerMenuItems(_language.value))
    val drawerMenuItems: StateFlow<List<DrawerMenuItem>> = _drawerMenuItems.asStateFlow()

    fun setLanguage(language: AppLanguage) {
        _language.value = language
        // Rebuild all data with new language
        _currentReportCard.value = repository.getCurrentReportCard(language)
        _previousReports.value = repository.getPreviousReportEntries(language)
        _drawerMenuItems.value = repository.getDrawerMenuItems(language)
    }

    fun getPreviousReportById(id: String): PreviousReportEntry? {
        return repository.getPreviousReportById(id, _language.value)
    }
}
