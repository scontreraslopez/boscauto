package net.iessochoa.sergiocontreras.boscauto.model

/**
 * Una orden de trabajo del taller: un vehículo y la lista de tareas que hay que hacerle.
 *
 * @property id identificador único de la orden. Sirve para buscarla con
 * `WorkOrderRepository.getWorkOrder(id)`.
 * @property vehicle el [Vehicle] que se está reparando.
 * @property tasks las [Task] de esta orden, hechas o no.
 */
data class WorkOrder(
    val id: Int,
    val vehicle: Vehicle,
    val tasks: List<Task>
) {
    /**
     * `true` si queda al menos una tarea sin hacer.
     *
     * Es una propiedad **calculada**: no se guarda, se vuelve a calcular a partir
     * de [tasks] cada vez que se lee. Así nunca puede quedar desactualizada.
     *
     * Ojo: si la orden no tiene tareas (como `WorkOrderRepository.ERROR_WORK_ORDER`),
     * vale `false`.
     */
    val isPending: Boolean
        get() = tasks.any { !it.done }
}
