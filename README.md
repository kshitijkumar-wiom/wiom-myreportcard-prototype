# Wiom Report Card - Android Prototype

Android prototype of the **Wiom Partner App - Report Card** flow, built with Kotlin and Jetpack Compose.

## How to Run

### Option 1: Android Studio (Recommended)
1. Open Android Studio
2. File - Open - select this project folder
3. Wait for Gradle sync to complete
4. Run on emulator or device (min SDK 24, Android 7.0+)

### Option 2: Install APK directly
1. Build with `./gradlew assembleDebug` (or use Android Studio)
2. Copy `app/build/outputs/apk/debug/app-debug.apk` to your Android device
3. Enable "Install from unknown sources" in device settings
4. Open the APK to install

### Option 3: Command line
```bash
export ANDROID_HOME="$LOCALAPPDATA/Android/Sdk"
export JAVA_HOME="C:/Program Files/Android/Android Studio/jbr"
./gradlew assembleDebug
```

## Architecture

| Aspect | Choice |
|--------|--------|
| Language | Kotlin |
| UI Framework | Jetpack Compose (Material3) |
| Architecture | MVVM |
| Navigation | Jetpack Navigation Compose |
| Localization | Custom CompositionLocal-based (Hindi/English) |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 34 (Android 14) |

## Project Structure

```
app/src/main/java/com/wiom/reportcard/
├── MainActivity.kt
├── data/
│   ├── model/Models.kt                  # Data classes and enums
│   ├── mock/MockData.kt                 # Bilingual mock data (Hindi/English)
│   └── repository/ReportCardRepository.kt
├── viewmodel/
│   └── ReportCardViewModel.kt
└── ui/
    ├── theme/
    │   ├── Color.kt                     # Design system colors
    │   ├── Type.kt                      # Typography
    │   └── Theme.kt                     # Material3 theme + status bar
    ├── strings/
    │   ├── AppLanguage.kt               # Language enum + CompositionLocal
    │   └── Strings.kt                   # All UI strings (Hindi/English)
    ├── util/
    │   └── FormatUtils.kt              # Shared formatting utilities
    ├── navigation/
    │   └── NavGraph.kt                  # Routes and navigation graph
    ├── screens/
    │   ├── HomeScreen.kt                # Home with drawer menu
    │   ├── ReportCardScreen.kt          # Current month report card
    │   ├── PreviousReportCardScreen.kt  # Previous reports list
    │   └── PreviousReportDetailScreen.kt
    └── components/
        ├── DrawerContent.kt             # Navigation drawer
        ├── TabSelector.kt               # Strike Rate / Catch Rate tabs
        ├── FilterChips.kt               # All / Service Ticket / Installation
        ├── RateProgressBar.kt           # Progress bar with target marker
        ├── RateBreakdownTable.kt        # On Time / Late / Rate table
        ├── WarningBanner.kt             # Expandable bonus warning
        ├── StrikeRateSection.kt         # Service Strike Rate tab content
        ├── CatchRateSection.kt          # Net Box Catch Rate tab content
        ├── WorkItemCard.kt              # Service ticket / installation card
        ├── DeviceWorkItemCard.kt        # Device pickup / customer saved card
        ├── StatusBadge.kt               # +1 / 0 score badge (shared)
        ├── EmptyState.kt                # Empty list placeholder
        └── LanguageDialog.kt            # Hindi/English language picker
```

## Screens

| # | Screen | Route | Description |
|---|--------|-------|-------------|
| 1 | Home | `home` | Hamburger menu with all navigation items |
| 2 | Report Card | `report_card` | Current month with Strike Rate and Catch Rate tabs |
| 3 | Previous Reports | `previous_reports` | List of past months (Jan, Dec, Nov) |
| 4 | Previous Detail | `previous_report_detail/{id}` | Historical report card with full detail |

## Features

### Bilingual Support (Hindi / English)
- Full UI localization via `CompositionLocal`-based system
- Switch language from hamburger menu - "Choose Language"
- All UI text, drawer items, card labels, and date info translated
- Language change applies instantly across all screens

### Service Strike Rate Tab
- Rate percentage with color coding (red below 90%, green at/above)
- Responsive progress bar with target marker (scales to any screen width)
- Expandable warning banner explaining bonus criteria
- Breakdown table: On Time / Late / Your Strike Rate
- Filterable work items: All / Service Ticket / Installation
- Empty state when filter yields no results
- Service ticket cards (red badge = 0, failed) and installation cards (green badge = +1, success)

### Net Box Catch Rate Tab
- Same rate card + progress bar + warning banner structure
- Router Net Box Pickup cards (red header = device lost)
- Customer Saved cards (green header = customer retained)

### Previous Report Cards
- 3 months of history with different data per month
- Navigate to full detail view with both tabs

### Drawer Menu
- 12 menu items matching the design
- Partner name/avatar in header, version at bottom
- Report Card and Language items are interactive; others are placeholders

## Edge Cases Handled
- Empty filtered lists show "No items found" message
- Invalid report ID shows "Report not found" fallback
- Long text truncated with ellipsis (person names, ticket IDs, descriptions)
- State preserved on configuration changes (rotation) via `rememberSaveable`
- Progress bar marker positions correctly on all screen widths
- Safe Activity context resolution in theme (no crash on ContextWrapper)

## Data Layer

All data is static mock data in `MockData.kt`, structured for easy API replacement:
- `ReportCardRepository` provides a clean abstraction
- Data classes in `Models.kt` map directly to expected API responses
- Language parameter flows from ViewModel through Repository to MockData

## Known Limitations
1. Launcher icon is a placeholder vector drawable
2. No splash screen
3. No loading/skeleton/error states (design did not include them)
4. No dark theme (light theme only, matching brand guidelines)
5. Only Report Card and Language menu items are interactive
6. No unit or instrumentation tests

## Build Output

Debug APK: `app/build/outputs/apk/debug/app-debug.apk`
