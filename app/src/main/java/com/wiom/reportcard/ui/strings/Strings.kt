package com.wiom.reportcard.ui.strings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable

/**
 * Centralized string resources for Hindi/English localization.
 * Access via S.propertyName in @Composable functions.
 */
object S {

    // ── Top bar / navigation ──

    val yourReportCard: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "आपका रिपोर्ट कार्ड"
            AppLanguage.ENGLISH -> "Your Report Card"
        }

    val previousReportCards: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "पिछले रिपोर्ट कार्ड"
            AppLanguage.ENGLISH -> "Previous Report Cards"
        }

    val previousReportCard: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "पिछले रिपोर्ट कार्ड"
            AppLanguage.ENGLISH -> "Previous Report Card"
        }

    val audit: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "ऑडिट"
            AppLanguage.ENGLISH -> "Audit"
        }

    val homeHint: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "☰ मेनू खोलें और 'आपका रिपोर्ट कार्ड' चुनें"
            AppLanguage.ENGLISH -> "☰ Open menu and select 'Your Report Card'"
        }

    // ── Tabs ──

    val serviceStrikeRate: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "सर्विस स्ट्राइक रेट"
            AppLanguage.ENGLISH -> "Service Strike Rate"
        }

    val netBoxCatchRate: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "नेट बॉक्स कैच रेट"
            AppLanguage.ENGLISH -> "Net Box Catch Rate"
        }

    // ── Rate sections ──

    val thisMonthStrikeRate: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "इस महीने में अब तक का स्ट्राइक रेट"
            AppLanguage.ENGLISH -> "This month's strike rate so far"
        }

    val thisMonthCatchRate: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "इस महीने में अब तक का कैच रेट"
            AppLanguage.ENGLISH -> "This month's catch rate so far"
        }

    val strikeRateBreakdown: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "स्ट्राइक रेट का लेखा जोखा"
            AppLanguage.ENGLISH -> "Strike Rate Breakdown"
        }

    val catchRateBreakdown: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "कैच रेट का लेखा जोखा"
            AppLanguage.ENGLISH -> "Catch Rate Breakdown"
        }

    val workDoneSoFar: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "अब तक के काम"
            AppLanguage.ENGLISH -> "Work done so far"
        }

    // ── Breakdown table headers ──

    val onTime: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "समय के अंदर"
            AppLanguage.ENGLISH -> "On Time"
        }

    val late: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "समय के बाहर"
            AppLanguage.ENGLISH -> "Late"
        }

    val yourStrikeRate: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "आपका स्ट्राइक रेट"
            AppLanguage.ENGLISH -> "Your Strike Rate"
        }

    // ── Warning banner ──

    val whyNoBonusTitle: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "कभी-कभी बोनस क्यों नहीं मिलता है ?"
            AppLanguage.ENGLISH -> "Why don't you get bonus sometimes?"
        }

    val whyNoBonusBody: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "स्ट्राइक रेट 90% से कम होने पर बोनस नहीं मिलता है। सर्विस टिकट और इंस्टॉलेशन को समय पर पूरा करें।"
            AppLanguage.ENGLISH -> "You don't get bonus when strike rate is below 90%. Complete service tickets and installations on time."
        }

    // ── Filter chips ──

    val filterAll: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "सभी"
            AppLanguage.ENGLISH -> "All"
        }

    val filterServiceTicket: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "सर्विस टिकट"
            AppLanguage.ENGLISH -> "Service Ticket"
        }

    val filterInstallation: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "इंस्टॉलेशन"
            AppLanguage.ENGLISH -> "Installation"
        }

    // ── Language dialog ──

    val chooseLanguage: String
        @Composable @ReadOnlyComposable get() = when (LocalLanguage.current) {
            AppLanguage.HINDI -> "भाषा चुनें"
            AppLanguage.ENGLISH -> "Choose Language"
        }

    // ── Report detail ──

    @Composable @ReadOnlyComposable
    fun reportCardOfDate(dateRange: String): String = when (LocalLanguage.current) {
        AppLanguage.HINDI -> "$dateRange का रिपोर्ट कार्ड"
        AppLanguage.ENGLISH -> "$dateRange Report Card"
    }
}

// ── Non-composable helpers for tab/filter labels ──

fun tabLabel(tab: com.wiom.reportcard.data.model.ReportCardTab, language: AppLanguage): String {
    return when (tab) {
        com.wiom.reportcard.data.model.ReportCardTab.SERVICE_STRIKE_RATE -> when (language) {
            AppLanguage.HINDI -> "सर्विस स्ट्राइक रेट"
            AppLanguage.ENGLISH -> "Service Strike Rate"
        }
        com.wiom.reportcard.data.model.ReportCardTab.DEVICE_CATCH_RATE -> when (language) {
            AppLanguage.HINDI -> "नेट बॉक्स कैच रेट"
            AppLanguage.ENGLISH -> "Net Box Catch Rate"
        }
    }
}

fun filterLabel(filter: com.wiom.reportcard.data.model.WorkItemFilter, language: AppLanguage): String {
    return when (filter) {
        com.wiom.reportcard.data.model.WorkItemFilter.ALL -> when (language) {
            AppLanguage.HINDI -> "सभी"
            AppLanguage.ENGLISH -> "All"
        }
        com.wiom.reportcard.data.model.WorkItemFilter.SERVICE_TICKET -> when (language) {
            AppLanguage.HINDI -> "सर्विस टिकट"
            AppLanguage.ENGLISH -> "Service Ticket"
        }
        com.wiom.reportcard.data.model.WorkItemFilter.INSTALLATION -> when (language) {
            AppLanguage.HINDI -> "इंस्टॉलेशन"
            AppLanguage.ENGLISH -> "Installation"
        }
    }
}
