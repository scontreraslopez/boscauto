package net.iessochoa.sergiocontreras.boscauto.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import net.iessochoa.sergiocontreras.boscauto.R

/**
 * Los tipos de trabajo que se pueden hacer en el taller.
 *
 * Cada valor guarda los **identificadores** de sus recursos, no el texto ni la imagen.
 * Para mostrarlos en Compose:
 *
 * ```
 * Text(text = stringResource(task.type.labelRes))
 * Icon(painter = painterResource(task.type.iconRes), contentDescription = null)
 * ```
 *
 * @property labelRes id del texto en `strings.xml` (por ejemplo `R.string.task_oil_change`).
 * @property iconRes id del icono en `res/drawable` (por ejemplo `R.drawable.task_oil_change`).
 */
enum class TaskType(
    @StringRes val labelRes: Int,
    @DrawableRes val iconRes: Int
) {
    /** Cambiar ruedas. */
    TIRE_CHANGE(R.string.task_tire_change, R.drawable.task_tire_change),

    /** Cambiar aceite. */
    OIL_CHANGE(R.string.task_oil_change, R.drawable.task_oil_change),

    /** Recargar el gas del aire acondicionado. */
    AIR_REFILL(R.string.task_air_refill, R.drawable.task_air_refill),

    /** Revisar frenos. */
    BRAKE_CHECK(R.string.task_brake_check, R.drawable.task_brake_check)
}
