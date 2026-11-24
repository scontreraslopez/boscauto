package net.iessochoa.sergiocontreras.boscauto.data

import net.iessochoa.sergiocontreras.boscauto.model.Task
import net.iessochoa.sergiocontreras.boscauto.model.TaskType
import net.iessochoa.sergiocontreras.boscauto.model.Vehicle
import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder

object WorkOrderRepository {

    fun getWorkOrders(): List<WorkOrder> = listOf(
        WorkOrder(
            id = 1,
            vehicle = Vehicle(plate = "1234 BCD", model = "Seat León"),
            tasks = listOf(
                Task(type = TaskType.OIL_CHANGE, done = false),
                Task(type = TaskType.AIR_REFILL, done = false)
            )
        ),
        WorkOrder(
            id = 2,
            vehicle = Vehicle(plate = "5678 FGH", model = "Renault Clio"),
            tasks = listOf(
                Task(type = TaskType.TIRE_CHANGE, done = true)
            )
        ),
        WorkOrder(
            id = 3,
            vehicle = Vehicle(plate = "9012 JKL", model = "Toyota Yaris"),
            tasks = listOf(
                Task(type = TaskType.BRAKE_CHECK, done = false)
            )
        ),
        WorkOrder(
            id = 4,
            vehicle = Vehicle(plate = "3456 MNP", model = "Ford Focus"),
            tasks = listOf(
                Task(type = TaskType.OIL_CHANGE, done = true),
                Task(type = TaskType.BRAKE_CHECK, done = true)
            )
        ),
        WorkOrder(
            id = 5,
            vehicle = Vehicle(plate = "7890 QRS", model = "Peugeot 208"),
            tasks = listOf(
                Task(type = TaskType.TIRE_CHANGE, done = false),
                Task(type = TaskType.AIR_REFILL, done = true)
            )
        ),
        WorkOrder(
            id = 6,
            vehicle = Vehicle(plate = "2468 TUV", model = "Volkswagen Golf"),
            tasks = listOf(
                Task(type = TaskType.OIL_CHANGE, done = true)
            )
        ),
        WorkOrder(
            id = 7,
            vehicle = Vehicle(plate = "1357 WXY", model = "Opel Corsa"),
            tasks = listOf(
                Task(type = TaskType.AIR_REFILL, done = true),
                Task(type = TaskType.TIRE_CHANGE, done = true)
            )
        ),
        WorkOrder(
            id = 8,
            vehicle = Vehicle(plate = "8024 ZAB", model = "Citroën C3"),
            tasks = listOf(
                Task(type = TaskType.BRAKE_CHECK, done = false),
                Task(type = TaskType.OIL_CHANGE, done = false)
            )
        )
    )
}
