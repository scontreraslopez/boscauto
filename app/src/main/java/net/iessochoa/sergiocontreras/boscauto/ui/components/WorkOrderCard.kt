package net.iessochoa.sergiocontreras.boscauto.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository
import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

/*
 * TODO (A1 · Composición) Esta tarjeta funciona (es clicable y ya es STATELESS: recibe la orden
 *  y el evento `onClick`), pero está fatal maquetada: todo sale en una línea, pegado al borde, y
 *  enseña `OIL_CHANGE` y `false` en lugar de textos para personas.
 *
 *  Déjala así (es la tarjeta de la captura 1 del README, apartado 1):
 *
 *      ┌────────────────────────────────┐
 *      │ 1234 BCD                       │  ← matrícula          · titleMedium
 *      │ Seat León                      │  ← modelo             · bodyMedium
 *      │ Cambiar aceite · Pendiente     │  ← tarea · estado     · bodySmall
 *      └────────────────────────────────┘
 *        16 dp de margen interior en los cuatro lados
 *
 *   1. Dentro de la `Card`, cambia el `Text` por una `Column` con `Modifier.padding(16.dp)`.
 *   2. Dentro de la `Column`, un `Text` por línea. El tamaño se pone con
 *          style = MaterialTheme.typography.titleMedium   (o bodyMedium, bodySmall)
 *   3. La tercera línea no usa ni el nombre del enum ni el Boolean:
 *       - el texto de la tarea:  stringResource(workOrder.taskType.labelRes)
 *       - el texto del estado:   R.string.status_done si está hecha, R.string.status_pending si no
 *       - y los juntas con       stringResource(R.string.workorder_task_status, tarea, estado)
 *         ("%1$s · %2$s" en strings.xml).
 *   4. NO cambies la firma: la lista ya la usa así.
 *   5. Comprueba el resultado en la preview de abajo.
 *
 *  Imports: androidx.compose.foundation.layout.Column
 *           androidx.compose.foundation.layout.padding
 *           androidx.compose.material3.MaterialTheme
 *           androidx.compose.ui.res.stringResource
 *           androidx.compose.ui.unit.dp
 *           net.iessochoa.sergiocontreras.boscauto.R
 */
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
        Text(
            text = "${workOrder.vehicle.plate} ${workOrder.vehicle.model} " +
                "${workOrder.taskType} ${workOrder.done}"
        )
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
