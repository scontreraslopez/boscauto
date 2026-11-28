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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

/*
 * TODO (A4 · Estado) Esta pantalla es STATEFUL: guarda el filtro con `remember` y además filtra
 *  ella misma. Por eso el filtro se pierde al rotar (y al volver del detalle).
 *
 *  Conviértela en STATELESS (state hoisting):
 *   1. Borra el `var showOnlyPending by remember { ... }`.
 *   2. Añade a la firma estos dos parámetros:
 *          showOnlyPending: Boolean,                  // el valor
 *          onShowOnlyPendingChange: (Boolean) -> Unit, // el evento, con el valor nuevo
 *   3. En el FilterChip llama a `onShowOnlyPendingChange(!showOnlyPending)`.
 *   4. Quita el filtrado de aquí: la pantalla pinta las `workOrders` que le llegan, tal cual.
 *   5. Actualiza la preview de abajo con la firma nueva.
 *   6. BoscautoApp ya no compila: ahora es él quien tiene que dar el valor y el evento.
 *      De momento, mueve allí el `var showOnlyPending by remember { ... }` y el filtrado,
 *      y pásale a la pantalla la lista ya filtrada. En B3 lo cambiarás por el ViewModel.
 *      ⚠️ Si ya tienes el NavDisplay (C3), pon el `remember` ARRIBA, junto al back stack, y
 *      NO dentro de la `entry<HomeScreenKey>`: al ir al detalle la lista sale de pantalla y
 *      todo lo que guarde con `remember` se pierde.
 */
@Composable
fun WorkOrderListScreen(
    workOrders: List<WorkOrder>,
    onWorkOrderClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var showOnlyPending by remember { mutableStateOf(false) }
    val visibleWorkOrders = if (showOnlyPending) {
        workOrders.filter { !it.done }
    } else {
        workOrders
    }

    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        FilterChip(
            selected = showOnlyPending,
            onClick = { showOnlyPending = !showOnlyPending },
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
            visibleWorkOrders.forEach { workOrder ->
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
            onWorkOrderClick = {}
        )
    }
}
