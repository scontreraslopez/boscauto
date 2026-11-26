package net.iessochoa.sergiocontreras.boscauto.ui

import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository
import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder

data class BoscautoUiState(
    val workOrders: List<WorkOrder> = emptyList(),
    val selectedId: Int = -1,
    val showOnlyPending: Boolean = false
) {
    /**
     * La orden seleccionada se **calcula** a partir de [selectedId] y [workOrders].
     * Así solo hay una copia de cada orden (la de la lista) y nunca se desincroniza.
     */
    val selectedWorkOrder: WorkOrder
        get() = workOrders.find { it.id == selectedId } ?: WorkOrderRepository.ERROR_WORK_ORDER
}
