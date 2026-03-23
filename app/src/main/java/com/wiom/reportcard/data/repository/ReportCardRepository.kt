package com.wiom.reportcard.data.repository

import com.wiom.reportcard.data.mock.MockData
import com.wiom.reportcard.data.model.*
import com.wiom.reportcard.ui.strings.AppLanguage

/**
 * Repository that provides report card data.
 * Currently uses mock data. Replace with real API calls later.
 */
class ReportCardRepository {

    fun getCurrentReportCard(lang: AppLanguage): ReportCardData {
        return MockData.getCurrentReportCard(lang)
    }

    fun getPreviousReportEntries(lang: AppLanguage): List<PreviousReportEntry> {
        return MockData.getPreviousReportEntries(lang)
    }

    fun getPreviousReportById(id: String, lang: AppLanguage): PreviousReportEntry? {
        return MockData.getPreviousReportEntries(lang).find { it.id == id }
    }

    fun getDrawerMenuItems(lang: AppLanguage): List<DrawerMenuItem> {
        return MockData.getDrawerMenuItems(lang)
    }
}
