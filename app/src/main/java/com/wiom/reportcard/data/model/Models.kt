package com.wiom.reportcard.data.model

enum class WorkItemFilter {
    ALL,
    SERVICE_TICKET,
    INSTALLATION
}

enum class ReportCardTab {
    SERVICE_STRIKE_RATE,
    DEVICE_CATCH_RATE
}

enum class WorkItemType {
    SERVICE_TICKET,
    INSTALLATION
}

enum class WorkItemStatus(val score: Int) {
    SUCCESS(1),
    FAILED(0)
}

data class WorkItem(
    val type: WorkItemType,
    val typeLabel: String,
    val customerName: String,
    val ticketId: String,
    val dateInfo: String,
    val personName: String,
    val issueDescription: String,
    val status: WorkItemStatus
)

enum class DeviceItemType {
    DEVICE_LOST,
    DEVICE_SAVED
}

data class DeviceWorkItem(
    val type: DeviceItemType,
    val typeLabel: String,
    val ticketId: String,
    val dateInfo: String,
    val personName: String,
    val serviceDescription: String,
    val status: WorkItemStatus
)

data class RateBreakdown(
    val successCount: Int,
    val totalCount: Int,
    val ratePercentage: Float
)

data class ReportCardData(
    val dateRange: String,
    val strikeRatePercentage: Float,
    val strikeRateBreakdown: RateBreakdown,
    val strikeRateWorkItems: List<WorkItem>,
    val catchRatePercentage: Float,
    val catchRateBreakdown: RateBreakdown,
    val deviceWorkItems: List<DeviceWorkItem>,
    val targetPercentage: Float = 90f
)

data class PreviousReportEntry(
    val id: String,
    val dateRange: String,
    val reportData: ReportCardData
)

data class DrawerMenuItem(
    val title: String,
    val subtitle: String,
    val iconType: DrawerMenuIcon
)

enum class DrawerMenuIcon {
    REPORT_CARD,
    WALLET,
    NET_BOX,
    PARTNER_WALL,
    TICK_PAYMENT,
    TEAM_MANAGE,
    LANGUAGE,
    DASHBOARD,
    FIELD_SCREEN,
    CLOSE_PERFORM,
    FAQ,
    LOGOUT
}
