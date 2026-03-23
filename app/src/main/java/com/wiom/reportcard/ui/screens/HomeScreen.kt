package com.wiom.reportcard.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wiom.reportcard.data.model.DrawerMenuItem
import com.wiom.reportcard.data.model.DrawerMenuIcon
import com.wiom.reportcard.ui.components.DrawerContent
import com.wiom.reportcard.ui.components.LanguageDialog
import com.wiom.reportcard.ui.strings.AppLanguage
import com.wiom.reportcard.ui.strings.S
import com.wiom.reportcard.ui.theme.Gray600
import com.wiom.reportcard.ui.theme.PurplePrimary
import com.wiom.reportcard.ui.theme.White
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    menuItems: List<DrawerMenuItem>,
    onReportCardClick: () -> Unit,
    currentLanguage: AppLanguage,
    onLanguageChanged: (AppLanguage) -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showLanguageDialog by rememberSaveable { mutableStateOf(false) }

    if (showLanguageDialog) {
        LanguageDialog(
            currentLanguage = currentLanguage,
            onLanguageSelected = onLanguageChanged,
            onDismiss = { showLanguageDialog = false }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent(
                menuItems = menuItems,
                onItemClick = { index ->
                    scope.launch { drawerState.close() }
                    val item = menuItems.getOrNull(index)
                    when (item?.iconType) {
                        DrawerMenuIcon.REPORT_CARD -> onReportCardClick()
                        DrawerMenuIcon.LANGUAGE -> showLanguageDialog = true
                        else -> { /* other menu items - not wired yet */ }
                    }
                }
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = S.audit,
                            color = White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menu",
                                tint = White
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = PurplePrimary
                    )
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(White),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = S.homeHint,
                        fontSize = 14.sp,
                        color = Gray600
                    )
                }
            }
        }
    }
}
