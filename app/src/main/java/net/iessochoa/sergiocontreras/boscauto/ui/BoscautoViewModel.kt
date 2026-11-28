package net.iessochoa.sergiocontreras.boscauto.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository

/*
 * DONE (B2 · MVVM) Implementa el ViewModel de la app.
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
 */

class BoscautoViewModel : ViewModel() {

    private val workOrders = WorkOrderRepository.getWorkOrders()
    private val errorWorkOrderId = WorkOrderRepository.ERROR_WORK_ORDER.id

    private val _uiState = MutableStateFlow(
        BoscautoUiState(
            workOrderList = workOrders,
            showOnlyPending = false,
            selectedWorkOrderId = errorWorkOrderId
        )

    )
    val uiState: StateFlow<BoscautoUiState> = _uiState.asStateFlow()

    fun onWorkOrderClick(id: Int)  {
        _uiState.update { currentState ->
            currentState.copy(
                selectedWorkOrderId = id
            )
        }

    }

    fun onToggleDone(
        id: Int,
        done: Boolean
    )  {
        _uiState.update { currentState ->

            val updatedWorkOrderList = currentState.workOrderList.map {
                if(it.id == id) { it.copy(done = done) } else { it }
            }

            currentState.copy(
                workOrderList = updatedWorkOrderList
            )

        }

    }

    fun onShowOnlyPendingChange(showOnlyPending: Boolean)  {
        _uiState.update { currentState ->
            currentState.copy(
                showOnlyPending = showOnlyPending
            )
        }

    }

}
