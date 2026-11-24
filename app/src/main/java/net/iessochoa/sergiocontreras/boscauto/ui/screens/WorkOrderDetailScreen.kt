package net.iessochoa.sergiocontreras.boscauto.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.boscauto.R
import net.iessochoa.sergiocontreras.boscauto.model.Task
import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository
import net.iessochoa.sergiocontreras.boscauto.ui.components.TaskRow
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

@Composable
fun WorkOrderDetailScreen(
    workOrder: WorkOrder,
    onTaskToggle: (Task) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.workorder_number, workOrder.id),
            style = MaterialTheme.typography.titleLarge
        )
        Text(
            text = workOrder.vehicle.plate,
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = workOrder.vehicle.model,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        workOrder.tasks.forEach { task ->
            TaskRow(
                task = task,
                onToggle = { onTaskToggle(task) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkOrderDetailScreenPreview() {
    BoscautoTheme {
        WorkOrderDetailScreen(
            workOrder = WorkOrderRepository.getWorkOrders().first(),
            onTaskToggle = {}
        )
    }
}
