package net.iessochoa.sergiocontreras.boscauto.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.boscauto.R
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrder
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
        modifier = modifier.fillMaxSize()
    ) {
        FilterChip(
            selected = showOnlyPending,
            onClick = { onShowOnlyPendingChange(!showOnlyPending) },
            label = { Text(text = stringResource(R.string.filter_only_pending)) },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .align(Alignment.Start)
        )
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(workOrders, key = { it.id }) { workOrder ->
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
