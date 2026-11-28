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
import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository
import net.iessochoa.sergiocontreras.boscauto.ui.components.TaskRow
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

/*
 * TODO (A3 · Estado) Cuando `TaskRow` sea stateless, esta pantalla tiene que pasarle el valor
 *  y el evento. Pero la pantalla tampoco guarda estado: el evento lo sube hacia arriba.
 *   1. Añade a la firma el parámetro:
 *          onToggleDone: () -> Unit,
 *   2. Llama a TaskRow con `done = workOrder.done` y `onToggle = onToggleDone`.
 *   3. Actualiza la preview de abajo con la firma nueva.
 *   4. ¿Ya tienes el NavDisplay (C3)? Entonces BoscautoApp deja de compilar, porque la entry
 *      del detalle no le pasa el evento. De momento pásale `onToggleDone = { }`. En B3 lo
 *      conectarás al ViewModel.
 */
@Composable
fun WorkOrderDetailScreen(
    workOrder: WorkOrder,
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
        TaskRow(
            taskType = workOrder.taskType,
            initialDone = workOrder.done
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WorkOrderDetailScreenPreview() {
    BoscautoTheme {
        WorkOrderDetailScreen(
            workOrder = WorkOrderRepository.getWorkOrders().first()
        )
    }
}
