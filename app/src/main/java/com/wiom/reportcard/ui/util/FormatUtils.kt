package com.wiom.reportcard.ui.util

/**
 * Shared formatting utility for percentage display.
 * Shows whole numbers without decimals (e.g. "90%") and
 * decimal values with two decimal places (e.g. "33.33%").
 */
fun formatPercentage(value: Float): String {
    return if (value == value.toLong().toFloat()) {
        "${value.toLong()}%"
    } else {
        "${"%.2f".format(value)}%"
    }
}
