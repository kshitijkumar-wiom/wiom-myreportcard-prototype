# Tech Team Handoff Notes

## Quick Start
Open this project in Android Studio → Gradle sync → Run on device/emulator.

## Where Things Live

### Screens
All screen composables are in `app/src/main/java/com/wiom/reportcard/ui/screens/`:
- `HomeScreen.kt` — The entry screen with navigation drawer
- `ReportCardScreen.kt` — Main report card (current month)
- `PreviousReportCardScreen.kt` — History list of past months
- `PreviousReportDetailScreen.kt` — Detailed view of a past month's report

### Reusable Components
All shared UI components are in `ui/components/`:
- `TabSelector.kt` — The pink/gray two-tab toggle
- `FilterChips.kt` — All/Service Ticket/Installation filter row
- `StrikeRateSection.kt` — Full service strike rate tab content
- `CatchRateSection.kt` — Full device catch rate tab content
- `WorkItemCard.kt` — Service ticket and installation cards
- `DeviceWorkItemCard.kt` — Device pickup / customer saved cards
- `RateProgressBar.kt` — Progress bar with target marker
- `RateBreakdownTable.kt` — Success/total/rate data table
- `WarningBanner.kt` — Expandable warning section
- `DrawerContent.kt` — Navigation drawer menu

### Mock Data
All mock/static data lives in `data/mock/MockData.kt`.

To replace with real API data:
1. Create an API service interface (e.g., Retrofit) matching the data models in `data/model/Models.kt`
2. Update `data/repository/ReportCardRepository.kt` to call the API instead of returning mock data
3. Update `viewmodel/ReportCardViewModel.kt` to use coroutines for async API calls
4. Add loading/error state handling as needed

### Data Models
All data classes are in `data/model/Models.kt`:
- `ReportCardData` — Complete report card for a period
- `WorkItem` — Service ticket or installation entry
- `DeviceWorkItem` — Device catch rate entry
- `RateBreakdown` — Rate table data
- `PreviousReportEntry` — History list entry
- Various enums for types, statuses, filters, and tabs

### Navigation
Route definitions and the NavHost are in `ui/navigation/NavGraph.kt`.
Routes: `home` → `report_card` → `previous_reports` → `previous_report_detail/{reportId}`

### Theme
Colors, typography, and Material3 theme in `ui/theme/`:
- `Color.kt` — All color constants
- `Type.kt` — Typography scale
- `Theme.kt` — Theme composition

## Key Design Decisions
- **Jetpack Compose** for all UI — no XML layouts
- **MVVM** with StateFlow for reactive state
- **Single ViewModel** shared across the report card flow
- **No dependency injection** — keeping it simple for prototype. Add Hilt for production.
- **No network layer** — all data is mock. Repository pattern makes API integration straightforward.
