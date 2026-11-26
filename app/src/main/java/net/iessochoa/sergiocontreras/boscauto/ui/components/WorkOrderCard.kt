package net.iessochoa.sergiocontreras.boscauto.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.boscauto.R
import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

@Composable
fun WorkOrderCard(
    workOrder: WorkOrder,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = workOrder.vehicle.plate,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = workOrder.vehicle.model,
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = stringResource(
                    R.string.workorder_task_status,
                    stringResource(workOrder.taskType.labelRes),
                    stringResource(if (workOrder.done) R.string.status_done else R.string.status_pending)
                ),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkOrderCardPreview() {
    BoscautoTheme {
        WorkOrderCard(
            workOrder = WorkOrderRepository.getWorkOrders().first(),
            onClick = {}
        )
    }
}
