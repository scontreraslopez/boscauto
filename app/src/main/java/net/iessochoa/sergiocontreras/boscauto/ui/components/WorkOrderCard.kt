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
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository
import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

/*
 * DONE (A1 · Composición) Esta tarjeta funciona (es clicable y ya es STATELESS: recibe la orden
 *  y el evento `onClick`), pero está fatal maquetada: todo sale en una línea, pegado al borde, y
 *  enseña `OIL_CHANGE` y `false` en lugar de textos para personas.
 *
 *  Tienes que dejarla como se especifica a continuación
 *  (es la tarjeta de la captura 1 del README, apartado 1):
 *
 *      ┌────────────────────────────────┐
 *      │ 1234 BCD                       │  ← matrícula          · titleMedium
 *      │ Seat León                      │  ← modelo             · bodyMedium
 *      │ Cambiar aceite · Pendiente     │  ← tarea · estado     · bodySmall
 *      └────────────────────────────────┘
 *        16 dp de margen interior en los cuatro lados
 *
 *   Pista: La tercera línea no usa ni el nombre del enum ni el Boolean:
 *       - el texto de la tarea:  stringResource(workOrder.taskType.labelRes)
 *       - el texto del estado:   R.string.status_done si está hecha, R.string.status_pending si no
 *       - y los juntas con       stringResource(R.string.workorder_task_status, tarea, estado)
 *         ("%1$s · %2$s" en strings.xml).
 *
 *  NO cambies la firma: la lista ya la usa así. Comprueba el resultado en la preview de abajo.
 *
 */
@Composable
fun WorkOrderCard(
    workOrder: WorkOrder,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    val taskText = stringResource(workOrder.taskType.labelRes)
    val taskStatusText = if(workOrder.done) {
        stringResource(R.string.status_done)
    } else {
        stringResource(R.string.status_pending)
    }

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth()
    ) {
        Column (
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
                text = "${taskText} · ${taskStatusText}",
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
