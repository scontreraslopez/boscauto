package net.iessochoa.sergiocontreras.boscauto.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import net.iessochoa.sergiocontreras.boscauto.R
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

/**
 * Botón con una flecha hacia atrás, pensado para el `navigationIcon` de la TopAppBar.
 *
 * Es un componente Stateless: no sabe nada de la navegación. Solo avisa de que se ha
 * pulsado mediante [onClick], y es quien lo usa el que decide qué hacer
 * (normalmente quitar la última pantalla del back stack).
 *
 * El texto de `contentDescription` lo leen los lectores de pantalla (TalkBack),
 * por eso se saca de los recursos en lugar de dejarlo a `null`.
 *
 * @param onClick acción que se ejecuta al pulsar el botón.
 */
@Composable
fun BackButton(onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(painter = painterResource(R.drawable.ic_arrow_back),
            contentDescription = stringResource(R.string.back))
    }
}

@Preview(showBackground = true)
@Composable
fun BackButtonPreview() {
    BoscautoTheme {
        BackButton(onClick = {})
    }
}