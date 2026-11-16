package net.iessochoa.sergiocontreras.boscauto.data

data class Vehicle(
    val plate: String,
    val model: String
)

data class WorkOrder(
    val id: Int,
    val vehicle: Vehicle,
    val tasks: List<Task>
) {
    val isPending: Boolean
        get() = tasks.any { !it.done }
}
