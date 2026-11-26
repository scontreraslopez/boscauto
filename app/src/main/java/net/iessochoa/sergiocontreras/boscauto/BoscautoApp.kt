package net.iessochoa.sergiocontreras.boscauto

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iessochoa.sergiocontreras.boscauto.navigation.Detail
import net.iessochoa.sergiocontreras.boscauto.navigation.Home
import net.iessochoa.sergiocontreras.boscauto.ui.BoscautoViewModel
import net.iessochoa.sergiocontreras.boscauto.ui.screens.WorkOrderDetailScreen
import net.iessochoa.sergiocontreras.boscauto.ui.screens.WorkOrderListScreen
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

@Composable
fun BoscautoApp(
    viewModel: BoscautoViewModel = viewModel()
) {
    BoscautoTheme {

        val backStack = rememberNavBackStack(Home)

        val onWorkOrderClick: (Int) -> Unit = { workOrderId ->
            viewModel.onWorkOrderClick(workOrderId)
            backStack.add(Detail)
        }


        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val workOrders = uiState.workOrders

        var showOnlyPending by remember { mutableStateOf(false) }


        val visibleWorkOrders = if (showOnlyPending) {
            workOrders.filter { !it.done }
        } else {
            workOrders
        }

        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

            NavDisplay(
                backStack = backStack,
                onBack = { backStack.removeLastOrNull() },
                modifier = Modifier.padding(innerPadding),
                entryProvider = entryProvider {
                    entry<Home> {
                        WorkOrderListScreen(
                            workOrders = visibleWorkOrders,
                            showOnlyPending = showOnlyPending,
                            onShowOnlyPendingChange = { showOnlyPending = it },
                            onWorkOrderClick = onWorkOrderClick,
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                    entry<Detail> {
                        WorkOrderDetailScreen(
                            workOrder = uiState.selectedWorkOrder,
                            onToggleDone = viewModel::onToggleDone,
                            modifier = Modifier.padding(innerPadding)
                        )
                    }

                }
            )

        }
    }
}

@StringRes
private fun titleFor(key: Any): Int = when (key) {
    else -> R.string.app_name
}
