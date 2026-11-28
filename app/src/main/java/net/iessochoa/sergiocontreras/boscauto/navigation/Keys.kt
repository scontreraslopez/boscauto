package net.iessochoa.sergiocontreras.boscauto.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/*
 * DONE (C1 · Navegación) Define aquí las claves de navegación de Navigation 3.
 *
 * Pistas:
 *  - Si la pantalla no necesita argumentos, basta con un `object` (o `data object`).
 *  - Si necesitara alguno, sería una `data class` con ese argumento.
 *  - No te olvides de los decoradores las interfaces que hay que implementar
 *
 */

@Serializable
object ListScreen: NavKey

@Serializable
object DetailScreen: NavKey