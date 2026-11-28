package net.iessochoa.sergiocontreras.boscauto.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.boscauto.model.TaskType
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

/*
 * TODO (A2 · Estado) Este componente es STATEFUL: guarda su propio `done` con `remember`.
 *  Por eso la casilla se marca, pero el cambio no sale de aquí (en la lista la orden
 *  sigue pendiente) y se pierde al rotar.
 *
 *  Conviértelo en STATELESS (state hoisting):
 *
 *   1. Borra el `var done by remember { ... }`.
 *   2. Cambia el parámetro `initialDone` por estos dos:
 *          - un parámetro (p.ej done) para el valor
 *          - un parámetro (por ejemplo onToggle) para el evento
 *   3. En `toggleable`, en lugar de cambiar `done`, llama al evento de la firma.
 *   4. Actualiza la preview de abajo con la firma nueva.
 *
 *   ⚠️ Al cambiar la firma, WorkOrderDetailScreen deja de compilar. Es lo esperado: lo arreglas
 *      en A3, que va justo después.
 *
 *  Puedes fijarte en `WorkOrderCard`: es un ejemplo de componente que ya es stateless.
 */
@Composable
fun TaskRow(
    taskType: TaskType,
    initialDone: Boolean,
    modifier: Modifier = Modifier
) {
    var done by remember { mutableStateOf(initialDone) }

    val taskName = stringResource(taskType.labelRes)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .toggleable(
                value = done,
                role = Role.Checkbox,
                onValueChange = { done = it }
            )
            .padding(vertical = 8.dp)
    ) {
        Image(
            painter = painterResource(taskType.iconRes),
            contentDescription = null,
            modifier = Modifier.size(40.dp)
        )
        Text(
            text = taskName,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp)
        )
        Checkbox(
            checked = done,
            onCheckedChange = null
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TaskRowPreview() {
    BoscautoTheme {
        TaskRow(
            taskType = TaskType.OIL_CHANGE,
            initialDone = false
        )
    }
}
