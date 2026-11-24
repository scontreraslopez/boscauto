package net.iessochoa.sergiocontreras.boscauto.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import net.iessochoa.sergiocontreras.boscauto.R

enum class TaskType(
    @StringRes val labelRes: Int,
    @DrawableRes val iconRes: Int
) {
    TIRE_CHANGE(R.string.task_tire_change, R.drawable.task_tire_change),
    OIL_CHANGE(R.string.task_oil_change, R.drawable.task_oil_change),
    AIR_REFILL(R.string.task_air_refill, R.drawable.task_air_refill),
    BRAKE_CHECK(R.string.task_brake_check, R.drawable.task_brake_check)
}
