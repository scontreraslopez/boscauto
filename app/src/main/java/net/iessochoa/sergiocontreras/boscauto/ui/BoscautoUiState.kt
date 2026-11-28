package net.iessochoa.sergiocontreras.boscauto.ui

/*
 * TODO (B1 · MVVM) Crea aquí el estado de la UI: `data class BoscautoUiState(...)`.
 *
 * Pistas:
 *  - Es una "foto" de todo lo que la UI necesita para pintarse. Solo datos, nada de lógica de
 *    Android ni de Compose.
 *  - Piensa qué cosas cambian mientras se usa la app. Ahora mismo, en BoscautoApp, viven con
 *    `remember`; esas son las candidatas:
 *      · la lista de órdenes de trabajo,
 *      · si el filtro "Solo pendientes" está activo,
 *      · qué orden se ha seleccionado para ver su detalle.
 *  - Dale un valor por defecto a cada propiedad, así `BoscautoUiState()` crea el estado inicial.
 *  - Todas las propiedades con `val`: el estado no se modifica, se sustituye por una copia
 *    nueva con `copy(...)`.
 *  - Para la orden seleccionada, ¿te basta con guardar su id? Mira qué devuelve
 *    `WorkOrderRepository.getWorkOrder(id)` cuando el id no existe.
 */
