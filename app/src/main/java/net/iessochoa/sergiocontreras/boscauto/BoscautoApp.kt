package net.iessochoa.sergiocontreras.boscauto

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository
import net.iessochoa.sergiocontreras.boscauto.ui.screens.WorkOrderListScreen
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

/**
 * Project: Boscauto
 * From: net.iessochoa.sergiocontreras.boscauto
 * Created by: Contr
 * On: 16/11/2026
 * Creado en Settings -> Editor -> File and Code Templates
 */

@Composable
fun BoscautoApp() {
    BoscautoTheme {

        val workOrders = remember { WorkOrderRepository.getWorkOrders() }
        var showOnlyPending by remember { mutableStateOf(false) }
        val visibleWorkOrders = if (showOnlyPending) {
            workOrders.filter { it.isPending }
        } else {
            workOrders
        }

        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            WorkOrderListScreen(
                workOrders = visibleWorkOrders,
                showOnlyPending = showOnlyPending,
                onShowOnlyPendingChange = { showOnlyPending = it },
                onWorkOrderClick = { },
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
