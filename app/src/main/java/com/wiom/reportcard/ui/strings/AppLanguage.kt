package com.wiom.reportcard.ui.strings

import androidx.compose.runtime.compositionLocalOf

enum class AppLanguage(val displayName: String) {
    HINDI("हिन्दी"),
    ENGLISH("English")
}

val LocalLanguage = compositionLocalOf { AppLanguage.HINDI }
