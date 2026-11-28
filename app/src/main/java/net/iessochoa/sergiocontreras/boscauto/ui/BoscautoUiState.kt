package net.iessochoa.sergiocontreras.boscauto.ui

import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder

/*
 * DONE (B1 · MVVM) Crea aquí el estado de la UI: `data class BoscautoUiState(...)`.
 *
 * Pistas:
 *  - Es una "foto" de todo lo que la UI necesita para pintarse. Solo datos, nada de lógica de
 *    Android ni de Compose.
 *  - Piensa qué cosas cambian mientras se usa la app. Ahora mismo, en BoscautoApp, viven con
 *    `remember`; esas son las candidatas:
 *      · la lista de órdenes de trabajo,
 *      · si el filtro "Solo pendientes" está activo,
 *      · qué orden se ha seleccionado para ver su detalle.
 *  - Puedes darle un valor por defecto a cada propiedad, así `BoscautoUiState()` crea el estado inicial.
 *  - Para la orden seleccionada basta con guardar la id, luego puedes filtrar getWorkOrder(id) para obtener la orden completa.
 *
 */

data class BoscautoUiState (
    val workOrderList: List<WorkOrder>,
    val showOnlyPending: Boolean,
    val selectedWorkOrderId: Int
)