package net.iessochoa.sergiocontreras.boscauto.model

/**
 * Una tarea concreta dentro de una [WorkOrder] (por ejemplo, "cambiar el aceite").
 *
 * @property type qué tipo de trabajo hay que hacer (ver [TaskType]).
 * @property done `true` si la tarea ya está hecha, `false` si aún está pendiente.
 */
data class Task(
    val type: TaskType,
    val done: Boolean
)
