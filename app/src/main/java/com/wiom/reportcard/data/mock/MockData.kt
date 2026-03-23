package com.wiom.reportcard.data.mock

import com.wiom.reportcard.data.model.*
import com.wiom.reportcard.ui.strings.AppLanguage

/**
 * Mock data that provides all states in Hindi and English.
 * This can be replaced with real API data later.
 */
object MockData {

    // ─────────────────────────────────────────────────────
    // Drawer menu items
    // ─────────────────────────────────────────────────────
    fun getDrawerMenuItems(lang: AppLanguage): List<DrawerMenuItem> = when (lang) {
        AppLanguage.HINDI -> listOf(
            DrawerMenuItem("आपका रिपोर्ट कार्ड", "सर्विस स्ट्राइक रेट - नेट बॉक्स कैच रेट", DrawerMenuIcon.REPORT_CARD),
            DrawerMenuItem("वॉलेट", "पैसे कहाँ आए - पैसे कहाँ गए", DrawerMenuIcon.WALLET),
            DrawerMenuItem("मेरे नेट बॉक्स", "कितने नेट बॉक्स हैं - कितने संभाले", DrawerMenuIcon.NET_BOX),
            DrawerMenuItem("पार्टनर वॉल", "विज़िटिंग कार्ड और प्रोफ़ाइल", DrawerMenuIcon.PARTNER_WALL),
            DrawerMenuItem("टिक पेमेंट", "कस्टमर की पेमेंट कलेक्ट करें", DrawerMenuIcon.TICK_PAYMENT),
            DrawerMenuItem("टीम मैनेज करें", "टीम मेंबर्स को मैनेज करें", DrawerMenuIcon.TEAM_MANAGE),
            DrawerMenuItem("भाषा चुनें", "अपनी मनचाही भाषा चुनें", DrawerMenuIcon.LANGUAGE),
            DrawerMenuItem("डैशबोर्ड", "सभी जानकारी एक जगह पर", DrawerMenuIcon.DASHBOARD),
            DrawerMenuItem("फील्ड स्क्रीन", "फील्ड में काम की जानकारी", DrawerMenuIcon.FIELD_SCREEN),
            DrawerMenuItem("क्लोज़ परफॉर्म", "बिक्री की परफॉर्मेंस देखें", DrawerMenuIcon.CLOSE_PERFORM),
            DrawerMenuItem("सामान्य सवाल", "अक्सर पूछे जाने वाले सवाल", DrawerMenuIcon.FAQ),
            DrawerMenuItem("लॉगआउट", "", DrawerMenuIcon.LOGOUT)
        )
        AppLanguage.ENGLISH -> listOf(
            DrawerMenuItem("Your Report Card", "Service Strike Rate - Net Box Catch Rate", DrawerMenuIcon.REPORT_CARD),
            DrawerMenuItem("Wallet", "Money in - Money out", DrawerMenuIcon.WALLET),
            DrawerMenuItem("My Net Boxes", "How many net boxes - How many managed", DrawerMenuIcon.NET_BOX),
            DrawerMenuItem("Partner Wall", "Visiting card and profile", DrawerMenuIcon.PARTNER_WALL),
            DrawerMenuItem("Tick Payment", "Collect customer payments", DrawerMenuIcon.TICK_PAYMENT),
            DrawerMenuItem("Manage Team", "Manage team members", DrawerMenuIcon.TEAM_MANAGE),
            DrawerMenuItem("Choose Language", "Select your preferred language", DrawerMenuIcon.LANGUAGE),
            DrawerMenuItem("Dashboard", "All information in one place", DrawerMenuIcon.DASHBOARD),
            DrawerMenuItem("Field Screen", "Field work information", DrawerMenuIcon.FIELD_SCREEN),
            DrawerMenuItem("Close Perform", "View sales performance", DrawerMenuIcon.CLOSE_PERFORM),
            DrawerMenuItem("FAQ", "Frequently asked questions", DrawerMenuIcon.FAQ),
            DrawerMenuItem("Logout", "", DrawerMenuIcon.LOGOUT)
        )
    }

    // ─────────────────────────────────────────────────────
    // Work item type labels
    // ─────────────────────────────────────────────────────
    private fun serviceTicketLabel(lang: AppLanguage) = when (lang) {
        AppLanguage.HINDI -> "सर्विस टिकट"
        AppLanguage.ENGLISH -> "Service Ticket"
    }

    private fun installationLabel(lang: AppLanguage) = when (lang) {
        AppLanguage.HINDI -> "इंस्टॉलेशन"
        AppLanguage.ENGLISH -> "Installation"
    }

    private fun routerPickupLabel(lang: AppLanguage) = when (lang) {
        AppLanguage.HINDI -> "राउटर नेट बॉक्स पिकअप"
        AppLanguage.ENGLISH -> "Router Net Box Pickup"
    }

    private fun customerSavedLabel(lang: AppLanguage) = when (lang) {
        AppLanguage.HINDI -> "कस्टमर बचा लिया गया"
        AppLanguage.ENGLISH -> "Customer Saved"
    }

    // ─────────────────────────────────────────────────────
    // Current month report card (Feb 2026)
    // ─────────────────────────────────────────────────────
    fun getCurrentReportCard(lang: AppLanguage) = ReportCardData(
        dateRange = "1 Feb'26 - 3 Feb'26",
        strikeRatePercentage = 33.33f,
        strikeRateBreakdown = RateBreakdown(
            successCount = 1,
            totalCount = 2,
            ratePercentage = 33.33f
        ),
        strikeRateWorkItems = listOf(
            WorkItem(
                type = WorkItemType.SERVICE_TICKET,
                typeLabel = serviceTicketLabel(lang),
                customerName = "qa_37",
                ticketId = "1769765858103450",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "Bali ने समय पर काम पूरा नहीं किया"
                    AppLanguage.ENGLISH -> "Bali did not complete work on time"
                },
                personName = "prince",
                issueDescription = "Internet Issues|Internet Supply Down",
                status = WorkItemStatus.FAILED
            ),
            WorkItem(
                type = WorkItemType.SERVICE_TICKET,
                typeLabel = serviceTicketLabel(lang),
                customerName = "SY064469",
                ticketId = "1769084120439571",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "आप"
                    AppLanguage.ENGLISH -> "You"
                },
                personName = "Test",
                issueDescription = "Overdue: Collect Cash and Renew",
                status = WorkItemStatus.FAILED
            ),
            WorkItem(
                type = WorkItemType.INSTALLATION,
                typeLabel = installationLabel(lang),
                customerName = "91809",
                ticketId = "1770029247815172",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "आप ने समय पर काम पूरा किया"
                    AppLanguage.ENGLISH -> "You completed work on time"
                },
                personName = "kartikey chandrawanshi",
                issueDescription = "Installation completed within time",
                status = WorkItemStatus.SUCCESS
            )
        ),
        catchRatePercentage = 100f,
        catchRateBreakdown = RateBreakdown(
            successCount = 5,
            totalCount = 0,
            ratePercentage = 100f
        ),
        deviceWorkItems = listOf(
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_LOST,
                typeLabel = routerPickupLabel(lang),
                ticketId = "176M945054548188",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 1 दिन पर से बॉक्स पिकअप हो गया"
                    AppLanguage.ENGLISH -> "Booked: Box picked up within 1 day"
                },
                personName = "fiteestt",
                serviceDescription = "Disconnect / Discontinue service",
                status = WorkItemStatus.FAILED
            ),
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_SAVED,
                typeLabel = customerSavedLabel(lang),
                ticketId = "176M1143063063261",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 1 दिन पर ही बॉक्स पिकअप नहीं किया"
                    AppLanguage.ENGLISH -> "Booked: Box not picked up within 1 day"
                },
                personName = "deva",
                serviceDescription = "Router Pickup/Disconnect/\nDiscontinue Service (system)",
                status = WorkItemStatus.SUCCESS
            ),
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_SAVED,
                typeLabel = customerSavedLabel(lang),
                ticketId = "176M254856641741",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 4 दिन पर ही बॉक्स पिकअप नहीं किया"
                    AppLanguage.ENGLISH -> "Booked: Box not picked up within 4 days"
                },
                personName = "ticket test",
                serviceDescription = "Disconnect / Discontinue service",
                status = WorkItemStatus.SUCCESS
            ),
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_SAVED,
                typeLabel = customerSavedLabel(lang),
                ticketId = "176263046441461",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "अभी 1 दिन पर ही बॉक्स पिकअप नहीं किया"
                    AppLanguage.ENGLISH -> "Now: Box not picked up within 1 day"
                },
                personName = "slow test",
                serviceDescription = "Router Pickup/Disconnect/\nDiscontinue Service (system)",
                status = WorkItemStatus.SUCCESS
            ),
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_SAVED,
                typeLabel = customerSavedLabel(lang),
                ticketId = "176970734231976",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "अभी 1 दिन पर ही बॉक्स पिकअप नहीं किया"
                    AppLanguage.ENGLISH -> "Now: Box not picked up within 1 day"
                },
                personName = "riti",
                serviceDescription = "Router Pickup/Disconnect/\nDiscontinue Service (system)",
                status = WorkItemStatus.SUCCESS
            )
        ),
        targetPercentage = 90f
    )

    // ─────────────────────────────────────────────────────
    // January 2026 report card
    // ─────────────────────────────────────────────────────
    fun getJan2026ReportCard(lang: AppLanguage) = ReportCardData(
        dateRange = "1 Jan'26 - 31 Jan'26",
        strikeRatePercentage = 33.33f,
        strikeRateBreakdown = RateBreakdown(
            successCount = 1,
            totalCount = 2,
            ratePercentage = 33.33f
        ),
        strikeRateWorkItems = listOf(
            WorkItem(
                type = WorkItemType.SERVICE_TICKET,
                typeLabel = serviceTicketLabel(lang),
                customerName = "qa_19",
                ticketId = "176M345477735444",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 5 दिन पर अब पूरा किया"
                    AppLanguage.ENGLISH -> "Booked: Completed after 5 days"
                },
                personName = "revamp 2",
                issueDescription = "Internet Issues/Internet Supply Down",
                status = WorkItemStatus.SUCCESS
            ),
            WorkItem(
                type = WorkItemType.SERVICE_TICKET,
                typeLabel = serviceTicketLabel(lang),
                customerName = "qa_19",
                ticketId = "176M531930212917S",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 4 दिन पर अब पूरा लिया"
                    AppLanguage.ENGLISH -> "Booked: Completed after 4 days"
                },
                personName = "revamp 2",
                issueDescription = "Internet Issues/Internet Supply Down",
                status = WorkItemStatus.SUCCESS
            ),
            WorkItem(
                type = WorkItemType.SERVICE_TICKET,
                typeLabel = serviceTicketLabel(lang),
                customerName = "qa_37",
                ticketId = "176M363802210752",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 1 दिन पर अब पूरा लिया"
                    AppLanguage.ENGLISH -> "Booked: Completed after 1 day"
                },
                personName = "revamp 2",
                issueDescription = "Internet Issues/Internet Supply Down",
                status = WorkItemStatus.SUCCESS
            ),
            WorkItem(
                type = WorkItemType.INSTALLATION,
                typeLabel = installationLabel(lang),
                customerName = "SY064469",
                ticketId = "176M6022071114503",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "अभी: 4 दिन पर अब पूरा किया"
                    AppLanguage.ENGLISH -> "Now: Completed after 4 days"
                },
                personName = "Test",
                issueDescription = "Installation completed within time",
                status = WorkItemStatus.SUCCESS
            ),
            WorkItem(
                type = WorkItemType.INSTALLATION,
                typeLabel = installationLabel(lang),
                customerName = "SY064469",
                ticketId = "176M89930212917S",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "अभी: 4 दिन पर अब पूरा किया"
                    AppLanguage.ENGLISH -> "Now: Completed after 4 days"
                },
                personName = "qx",
                issueDescription = "Installation completed within time",
                status = WorkItemStatus.SUCCESS
            ),
            WorkItem(
                type = WorkItemType.INSTALLATION,
                typeLabel = installationLabel(lang),
                customerName = "SY064469",
                ticketId = "176M8781810053541",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "अभी: 1 दिन पर अब पूरा किया"
                    AppLanguage.ENGLISH -> "Now: Completed after 1 day"
                },
                personName = "kartikey chandrawanshi",
                issueDescription = "Installation completed within time",
                status = WorkItemStatus.SUCCESS
            )
        ),
        catchRatePercentage = 100f,
        catchRateBreakdown = RateBreakdown(
            successCount = 5,
            totalCount = 0,
            ratePercentage = 100f
        ),
        deviceWorkItems = listOf(
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_LOST,
                typeLabel = routerPickupLabel(lang),
                ticketId = "176M945054548188",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 1 दिन पर से बॉक्स पिकअप हो गया"
                    AppLanguage.ENGLISH -> "Booked: Box picked up within 1 day"
                },
                personName = "fiteestt",
                serviceDescription = "Disconnect / Discontinue service",
                status = WorkItemStatus.FAILED
            ),
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_SAVED,
                typeLabel = customerSavedLabel(lang),
                ticketId = "176M1143063063261",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 1 दिन पर ही बॉक्स पिकअप नहीं किया"
                    AppLanguage.ENGLISH -> "Booked: Box not picked up within 1 day"
                },
                personName = "deva",
                serviceDescription = "Router Pickup/Disconnect/\nDiscontinue Service (system)",
                status = WorkItemStatus.SUCCESS
            ),
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_SAVED,
                typeLabel = customerSavedLabel(lang),
                ticketId = "176M254856641741",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 4 दिन पर ही बॉक्स पिकअप नहीं किया"
                    AppLanguage.ENGLISH -> "Booked: Box not picked up within 4 days"
                },
                personName = "ticket test",
                serviceDescription = "Disconnect / Discontinue service",
                status = WorkItemStatus.SUCCESS
            ),
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_SAVED,
                typeLabel = customerSavedLabel(lang),
                ticketId = "176263046441461",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "अभी 1 दिन पर ही बॉक्स पिकअप नहीं किया"
                    AppLanguage.ENGLISH -> "Now: Box not picked up within 1 day"
                },
                personName = "slow test",
                serviceDescription = "Router Pickup/Disconnect/\nDiscontinue Service (system)",
                status = WorkItemStatus.SUCCESS
            ),
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_SAVED,
                typeLabel = customerSavedLabel(lang),
                ticketId = "176970734231976",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "अभी 1 दिन पर ही बॉक्स पिकअप नहीं किया"
                    AppLanguage.ENGLISH -> "Now: Box not picked up within 1 day"
                },
                personName = "riti",
                serviceDescription = "Router Pickup/Disconnect/\nDiscontinue Service (system)",
                status = WorkItemStatus.SUCCESS
            )
        ),
        targetPercentage = 90f
    )

    // ─────────────────────────────────────────────────────
    // December 2025 report card
    // ─────────────────────────────────────────────────────
    fun getDec2025ReportCard(lang: AppLanguage) = ReportCardData(
        dateRange = "1 Dec'25 - 31 Dec'25",
        strikeRatePercentage = 75f,
        strikeRateBreakdown = RateBreakdown(
            successCount = 3,
            totalCount = 4,
            ratePercentage = 75f
        ),
        strikeRateWorkItems = listOf(
            WorkItem(
                type = WorkItemType.SERVICE_TICKET,
                typeLabel = serviceTicketLabel(lang),
                customerName = "qa_22",
                ticketId = "175M223344556677",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 2 दिन पर अब पूरा किया"
                    AppLanguage.ENGLISH -> "Booked: Completed after 2 days"
                },
                personName = "test user",
                issueDescription = "Internet Issues/Internet Supply Down",
                status = WorkItemStatus.SUCCESS
            ),
            WorkItem(
                type = WorkItemType.INSTALLATION,
                typeLabel = installationLabel(lang),
                customerName = "SY077889",
                ticketId = "175M998877665544",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "अभी: 1 दिन पर अब पूरा किया"
                    AppLanguage.ENGLISH -> "Now: Completed after 1 day"
                },
                personName = "installer 1",
                issueDescription = "Installation completed within time",
                status = WorkItemStatus.SUCCESS
            )
        ),
        catchRatePercentage = 80f,
        catchRateBreakdown = RateBreakdown(
            successCount = 4,
            totalCount = 1,
            ratePercentage = 80f
        ),
        deviceWorkItems = listOf(
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_SAVED,
                typeLabel = customerSavedLabel(lang),
                ticketId = "175M112233445566",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 1 दिन पर ही बॉक्स पिकअप नहीं किया"
                    AppLanguage.ENGLISH -> "Booked: Box not picked up within 1 day"
                },
                personName = "customer 1",
                serviceDescription = "Disconnect / Discontinue service",
                status = WorkItemStatus.SUCCESS
            )
        ),
        targetPercentage = 90f
    )

    // ─────────────────────────────────────────────────────
    // November 2025 report card
    // ─────────────────────────────────────────────────────
    fun getNov2025ReportCard(lang: AppLanguage) = ReportCardData(
        dateRange = "1 Nov'25 - 30 Nov'25",
        strikeRatePercentage = 50f,
        strikeRateBreakdown = RateBreakdown(
            successCount = 2,
            totalCount = 4,
            ratePercentage = 50f
        ),
        strikeRateWorkItems = listOf(
            WorkItem(
                type = WorkItemType.SERVICE_TICKET,
                typeLabel = serviceTicketLabel(lang),
                customerName = "qa_10",
                ticketId = "174M112233445566",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 3 दिन पर अब पूरा किया"
                    AppLanguage.ENGLISH -> "Booked: Completed after 3 days"
                },
                personName = "tech support",
                issueDescription = "Internet Issues/Internet Supply Down",
                status = WorkItemStatus.SUCCESS
            ),
            WorkItem(
                type = WorkItemType.SERVICE_TICKET,
                typeLabel = serviceTicketLabel(lang),
                customerName = "qa_15",
                ticketId = "174M223344556677",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 5 दिन से ज्यादा पुरा लिया"
                    AppLanguage.ENGLISH -> "Booked: Took more than 5 days"
                },
                personName = "field tech",
                issueDescription = "Internet Issues/Internet Supply Down",
                status = WorkItemStatus.FAILED
            )
        ),
        catchRatePercentage = 60f,
        catchRateBreakdown = RateBreakdown(
            successCount = 3,
            totalCount = 2,
            ratePercentage = 60f
        ),
        deviceWorkItems = listOf(
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_LOST,
                typeLabel = routerPickupLabel(lang),
                ticketId = "174M998877665544",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 2 दिन पर से बॉक्स पिकअप हो गया"
                    AppLanguage.ENGLISH -> "Booked: Box picked up within 2 days"
                },
                personName = "lost customer",
                serviceDescription = "Disconnect / Discontinue service",
                status = WorkItemStatus.FAILED
            ),
            DeviceWorkItem(
                type = DeviceItemType.DEVICE_SAVED,
                typeLabel = customerSavedLabel(lang),
                ticketId = "174M887766554433",
                dateInfo = when (lang) {
                    AppLanguage.HINDI -> "बुक: 1 दिन पर ही बॉक्स पिकअप नहीं किया"
                    AppLanguage.ENGLISH -> "Booked: Box not picked up within 1 day"
                },
                personName = "saved customer",
                serviceDescription = "Router Pickup/Disconnect/\nDiscontinue Service (system)",
                status = WorkItemStatus.SUCCESS
            )
        ),
        targetPercentage = 90f
    )

    // ─────────────────────────────────────────────────────
    // Previous report card entries
    // ─────────────────────────────────────────────────────
    fun getPreviousReportEntries(lang: AppLanguage) = listOf(
        PreviousReportEntry(
            id = "jan_2026",
            dateRange = "1 Jan'26 - 31 Jan'26",
            reportData = getJan2026ReportCard(lang)
        ),
        PreviousReportEntry(
            id = "dec_2025",
            dateRange = "1 Dec'25 - 31 Dec'25",
            reportData = getDec2025ReportCard(lang)
        ),
        PreviousReportEntry(
            id = "nov_2025",
            dateRange = "1 Nov'25 - 30 Nov'25",
            reportData = getNov2025ReportCard(lang)
        )
    )

    // Header constants
    const val APP_VERSION = "v 3.3.0 2299"
    const val PARTNER_NAME = "Test_analytics"
    const val PARTNER_ID = "test_analytics"
}
