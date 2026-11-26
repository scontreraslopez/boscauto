package net.iessochoa.sergiocontreras.boscauto.data

import net.iessochoa.sergiocontreras.boscauto.model.TaskType
import net.iessochoa.sergiocontreras.boscauto.model.Vehicle
import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder

/**
 * Fuente de datos de las órdenes de trabajo del taller.
 *
 * Es un `object` (singleton): existe una única instancia en toda la app, así que
 * se usa directamente con `WorkOrderRepository.getWorkOrders()` sin crear objetos.
 *
 * Los datos están escritos "a mano" en memoria (datos de prueba). Más adelante
 * podrían venir de una base de datos o de una API sin que la UI tenga que cambiar.
 */
object WorkOrderRepository {

    /** Lista fija de órdenes de trabajo de ejemplo. Es privada: solo se accede mediante las funciones públicas. */
    private val workOrders = listOf(
        WorkOrder(1, Vehicle(plate = "1234 BCD", model = "Seat León"), TaskType.OIL_CHANGE, done = false),
        WorkOrder(2, Vehicle(plate = "5678 FGH", model = "Renault Clio"), TaskType.TIRE_CHANGE, done = true),
        WorkOrder(3, Vehicle(plate = "9012 JKL", model = "Toyota Yaris"), TaskType.BRAKE_CHECK, done = false),
        WorkOrder(4, Vehicle(plate = "3456 MNP", model = "Ford Focus"), TaskType.OIL_CHANGE, done = true),
        WorkOrder(5, Vehicle(plate = "7890 QRS", model = "Peugeot 208"), TaskType.TIRE_CHANGE, done = false),
        WorkOrder(6, Vehicle(plate = "2468 TUV", model = "Volkswagen Golf"), TaskType.AIR_REFILL, done = true),
        WorkOrder(7, Vehicle(plate = "1357 WXY", model = "Opel Corsa"), TaskType.AIR_REFILL, done = false),
        WorkOrder(8, Vehicle(plate = "8024 ZAB", model = "Citroën C3"), TaskType.BRAKE_CHECK, done = false)
    )

    /**
     * Orden "de error" que se devuelve cuando no se encuentra el id buscado.
     *
     * Se usa en lugar de `null` para que quien llame a [getWorkOrder] no tenga que
     * gestionar tipos anulables (`WorkOrder?`). Se reconoce porque su `id` es `-1`
     * y su matrícula y modelo son `"ERROR"`. El `taskType` es irrelevante; `done = true`
     * para que nunca aparezca como pendiente.
     *
     * Es pública para poder comprobar si una búsqueda ha fallado sin usar el
     * "número mágico" `-1`:
     *
     * ```
     * val order = WorkOrderRepository.getWorkOrder(id)
     * if (order == WorkOrderRepository.ERROR_WORK_ORDER) {
     *     // No existe ninguna orden con ese id
     * }
     * ```
     */
    val ERROR_WORK_ORDER = WorkOrder(
        id = -1,
        vehicle = Vehicle(plate = "ERROR", model = "ERROR"),
        taskType = TaskType.OIL_CHANGE,
        done = true
    )

    /**
     * Devuelve todas las órdenes de trabajo.
     *
     * @return la lista completa de [WorkOrder].
     */
    fun getWorkOrders(): List<WorkOrder> = workOrders

    /**
     * Busca una orden de trabajo por su identificador.
     *
     * Nunca devuelve `null`: si no existe ninguna orden con ese [id], devuelve
     * una orden de error con `id = -1` (ver [ERROR_WORK_ORDER]).
     *
     * ```
     * val order = WorkOrderRepository.getWorkOrder(3)  // Toyota Yaris
     * val missing = WorkOrderRepository.getWorkOrder(99) // id = -1, matrícula "ERROR"
     * ```
     *
     * @param id identificador de la orden a buscar.
     * @return la [WorkOrder] con ese id, o [ERROR_WORK_ORDER] si no se encuentra.
     */
    fun getWorkOrder(id: Int): WorkOrder {
        return workOrders.find { it.id == id } ?: ERROR_WORK_ORDER
    }

}

