package net.iessochoa.sergiocontreras.boscauto

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iessochoa.sergiocontreras.boscauto.navigation.Detail
import net.iessochoa.sergiocontreras.boscauto.navigation.Home
import net.iessochoa.sergiocontreras.boscauto.ui.BoscautoViewModel
import net.iessochoa.sergiocontreras.boscauto.ui.components.BackButton
import net.iessochoa.sergiocontreras.boscauto.ui.screens.WorkOrderDetailScreen
import net.iessochoa.sergiocontreras.boscauto.ui.screens.WorkOrderListScreen
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

@OptIn(ExperimentalMaterial3Api::class)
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

        val showOnlyPending = uiState.showOnlyPending


        val visibleWorkOrders = if (showOnlyPending) {
            workOrders.filter { !it.done }
        } else {
            workOrders
        }

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(titleFor(backStack.last()))) },
                    navigationIcon = {
                        if (backStack.size > 1) { // Arriba nunca saca de la app
                            BackButton(onClick = { backStack.removeLastOrNull() })
                        }
                    }
                )

            }
        ) { innerPadding ->

            NavDisplay(
                backStack = backStack,
                onBack = { backStack.removeLastOrNull() },
                modifier = Modifier.padding(innerPadding),
                entryProvider = entryProvider {
                    entry<Home> {
                        WorkOrderListScreen(
                            workOrders = visibleWorkOrders,
                            showOnlyPending = showOnlyPending,
                            onShowOnlyPendingChange = viewModel::onShowOnlyPendingChange,
                            onWorkOrderClick = onWorkOrderClick
                        )
                    }
                    entry<Detail> {
                        WorkOrderDetailScreen(
                            workOrder = uiState.selectedWorkOrder,
                            onToggleDone = viewModel::onToggleDone
                        )
                    }

                }
            )

        }
    }
}



/** Título de la TopAppBar según la pantalla que está arriba del back stack. */
@StringRes
private fun titleFor(key: Any): Int = when (key) {
    Home -> R.string.title_work_orders
    Detail -> R.string.title_work_order_detail
    else -> R.string.app_name
}
