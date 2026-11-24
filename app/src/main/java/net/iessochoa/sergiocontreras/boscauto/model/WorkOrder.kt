package net.iessochoa.sergiocontreras.boscauto.model


data class WorkOrder(
    val id: Int,
    val vehicle: Vehicle,
    val tasks: List<Task>
) {
    val isPending: Boolean
        get() = tasks.any { !it.done }
}
