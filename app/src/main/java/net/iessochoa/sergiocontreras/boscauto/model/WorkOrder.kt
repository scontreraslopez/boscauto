package net.iessochoa.sergiocontreras.boscauto.model

/**
 * Una orden de trabajo del taller: un vehículo y **una** tarea que hay que hacerle.
 *
 * @property id identificador único de la orden. Sirve para buscarla con
 * `WorkOrderRepository.getWorkOrder(id)`.
 * @property vehicle el [Vehicle] que se está reparando.
 * @property taskType qué trabajo hay que hacer (ver [TaskType]).
 * @property done `true` si el trabajo ya está hecho, `false` si aún está pendiente.
 */
data class WorkOrder(
    val id: Int,
    val vehicle: Vehicle,
    val taskType: TaskType,
    val done: Boolean
)
