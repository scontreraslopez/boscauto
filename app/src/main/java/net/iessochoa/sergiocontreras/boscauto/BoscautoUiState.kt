package net.iessochoa.sergiocontreras.boscauto

import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder

/**
 * Project: Boscauto
 * From: net.iessochoa.sergiocontreras.boscauto
 * Created by: Contr
 * On: 24/11/2026 at 14:28
 * Creado en Settings -> Editor -> File and Code Templates
 */

data class BoscautoUiState(
    val workOrders: List<WorkOrder> = emptyList(),
    val showOnlyPending: Boolean = false
)