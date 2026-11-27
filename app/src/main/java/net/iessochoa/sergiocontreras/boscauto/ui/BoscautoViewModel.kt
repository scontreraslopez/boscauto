package net.iessochoa.sergiocontreras.boscauto.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository


class BoscautoViewModel: ViewModel() {

    private val _uiState = MutableStateFlow(BoscautoUiState(
        workOrders = WorkOrderRepository.getWorkOrders()
    ))

    val uiState: StateFlow<BoscautoUiState> = _uiState.asStateFlow()

    fun onWorkOrderClick(workOrderId: Int) {
        _uiState.update { currentState ->
            currentState.copy(selectedId = workOrderId)
        }
    }

    fun onToggleDone() {
        _uiState.update { currentState ->
            val updatedWorkOrders = currentState.workOrders.map {
                if (it.id == currentState.selectedId) it.copy(done = !it.done) else it
            }
            currentState.copy(workOrders = updatedWorkOrders)
        }
    }

    fun onShowOnlyPendingChange(showOnlyPending: Boolean) {
        _uiState.update { currentState ->
            currentState.copy(showOnlyPending = showOnlyPending)
        }
    }
}
