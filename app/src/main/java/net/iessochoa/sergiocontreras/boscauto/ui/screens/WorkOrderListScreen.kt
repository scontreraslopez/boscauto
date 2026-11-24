package net.iessochoa.sergiocontreras.boscauto.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.boscauto.R
import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository
import net.iessochoa.sergiocontreras.boscauto.ui.components.WorkOrderCard
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

@Composable
fun WorkOrderListScreen(
    workOrders: List<WorkOrder>,
    showOnlyPending: Boolean,
    onShowOnlyPendingChange: (Boolean) -> Unit,
    onWorkOrderClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        FilterChip(
            selected = showOnlyPending,
            onClick = { onShowOnlyPendingChange(!showOnlyPending) },
            label = { Text(text = stringResource(R.string.filter_only_pending)) },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .align(Alignment.Start)
        )
        // Esto debería ser una LazyColumn pero por simplificarlo
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp),

        ) {
            workOrders.forEach { workOrder ->
                WorkOrderCard(
                    workOrder = workOrder,
                    onClick = { onWorkOrderClick(workOrder.id) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkOrderListScreenPreview() {
    BoscautoTheme {
        WorkOrderListScreen(
            workOrders = WorkOrderRepository.getWorkOrders(),
            showOnlyPending = true,
            onShowOnlyPendingChange = {},
            onWorkOrderClick = {}
        )
    }
}
