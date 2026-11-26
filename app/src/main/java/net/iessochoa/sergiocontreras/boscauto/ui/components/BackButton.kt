package net.iessochoa.sergiocontreras.boscauto.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import net.iessochoa.sergiocontreras.boscauto.R
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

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