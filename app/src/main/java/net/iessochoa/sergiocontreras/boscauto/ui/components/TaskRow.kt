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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.boscauto.model.Task
import net.iessochoa.sergiocontreras.boscauto.model.TaskType
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

@Composable
fun TaskRow(
    task: Task,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val taskName = stringResource(task.type.labelRes)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .toggleable(
                value = task.done,
                role = Role.Checkbox,
                onValueChange = { onToggle() }
            )
            .padding(vertical = 8.dp)
    ) {
        Image(
            painter = painterResource(task.type.iconRes),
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
            checked = task.done,
            onCheckedChange = null
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TaskRowPreview() {
    BoscautoTheme {
        TaskRow(
            task = Task(type = TaskType.OIL_CHANGE, done = false),
            onToggle = {}
        )
    }
}
