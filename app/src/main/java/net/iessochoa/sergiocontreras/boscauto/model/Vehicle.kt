package net.iessochoa.sergiocontreras.boscauto.model

/**
 * El vehículo al que se le hace una [WorkOrder].
 *
 * @property plate matrícula del vehículo (por ejemplo `"1234 BCD"`).
 * @property model marca y modelo (por ejemplo `"Seat León"`).
 */
data class Vehicle(
    val plate: String,
    val model: String
)
