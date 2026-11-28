package net.iessochoa.sergiocontreras.boscauto.ui

import androidx.lifecycle.ViewModel

/*
 * TODO (B2 · MVVM) Implementa el ViewModel de la app.
 *
 * Pistas:
 *  - Guarda el estado en un flujo mutable PRIVADO, inicializado con las órdenes del
 *    `WorkOrderRepository`, y expón hacia fuera una versión de SOLO LECTURA:
 *        private val _uiState = MutableStateFlow(...)
 *        val uiState: StateFlow<...> = _uiState.asStateFlow()
 *  - Cada evento de la UI es una función pública (`onAlgo(...)`). Si el evento lleva un valor,
 *    recíbelo como parámetro (p. ej. el nuevo valor del filtro, o el id de la orden pulsada).
 *  - Para cambiar el estado usa `_uiState.update { it.copy(...) }`.
 *  - Marcar/desmarcar una tarea como hecha: una `data class` no se modifica; genera una lista
 *    nueva (`map`) donde la orden afectada se sustituye por su `copy(done = ...)`.
 *
 * Imports que vas a necesitar (Android Studio te los sugiere con Alt+Enter):
 *    kotlinx.coroutines.flow.MutableStateFlow
 *    kotlinx.coroutines.flow.StateFlow
 *    kotlinx.coroutines.flow.asStateFlow
 *    kotlinx.coroutines.flow.update
 */
class BoscautoViewModel : ViewModel() {

}
