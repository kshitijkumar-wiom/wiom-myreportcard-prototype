package com.wiom.reportcard.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.ui.strings.AppLanguage
import com.wiom.reportcard.ui.strings.LocalLanguage
import com.wiom.reportcard.ui.theme.Gray500

@Composable
fun EmptyState(modifier: Modifier = Modifier) {
    val text = when (LocalLanguage.current) {
        AppLanguage.HINDI -> "कोई आइटम नहीं मिला"
        AppLanguage.ENGLISH -> "No items found"
    }
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 13.sp,
            color = Gray500,
            textAlign = TextAlign.Center
        )
    }
}
