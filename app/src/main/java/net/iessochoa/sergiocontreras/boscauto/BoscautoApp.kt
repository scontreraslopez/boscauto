package net.iessochoa.sergiocontreras.boscauto

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository
import net.iessochoa.sergiocontreras.boscauto.model.WorkOrder
import net.iessochoa.sergiocontreras.boscauto.navigation.DetailScreen
import net.iessochoa.sergiocontreras.boscauto.navigation.ListScreen
import net.iessochoa.sergiocontreras.boscauto.ui.BoscautoViewModel
import net.iessochoa.sergiocontreras.boscauto.ui.components.BackButton
import net.iessochoa.sergiocontreras.boscauto.ui.screens.WorkOrderDetailScreen
import net.iessochoa.sergiocontreras.boscauto.ui.screens.WorkOrderListScreen
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

/**
 *  Ruta sugerida (no obligatoria): A1 → C1 C2 C3 C4 → B1 B2 → A2 A3 A4 → B3
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BoscautoApp(
    viewModel: BoscautoViewModel = viewModel()
) {
    BoscautoTheme {

        /*
         * DONE (B3 · MVVM) Conecta el ViewModel. Desde aquí, BoscautoApp ya no guarda estado
         *  con `remember` (solo el back stack): ni la lista, ni el filtro que subiste en A4, ni
         *  el id de la orden que guardaste en C3. Todo eso lo da el ViewModel.
         *   Algunas pistas:
         *   1. Recibe el ViewModel como parámetro de BoscautoApp
         *   2. Lee el estado uiState
         *   3. Lista: el filtrado se queda aquí, pero ahora a partir de `uiState.workOrders` y
         *      `uiState.showOnlyPending`. El evento del chip va al ViewModel.
         *   4. Al pulsar una orden: avisa al ViewModel (con el id) y después navega al detalle.
         *   5. Detalle: la orden sale del `uiState` y `onToggleDone` va al ViewModel.
         *   6. Borra los `remember` que ya no hacen falta.
         *
         *  Comprueba: con el filtro activo, rota → sigue activo. Marca la tarea y vuelve → en la
         *  lista sale "Terminada". Rota estando en el detalle → sigue la misma orden.
         *
         */

        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val workOrders = uiState.workOrderList
        val showOnlyPending = uiState.showOnlyPending
        val selectedWorkOrder = workOrders.find { it.id == uiState.selectedWorkOrderId } ?: WorkOrderRepository.ERROR_WORK_ORDER

        /*
         * DONE (C2 · Navegación) Crea el back stack que empiece en la pantalla de la lista
         *  Para ir a otra pantalla se añade su clave (`add`); para volver se quita la última
         *  (`removeLastOrNull`).
         *
         */
        val backStack = rememberNavBackStack(ListScreen)
        val visibleWorkOrders =
            if (showOnlyPending) {
                workOrders.filter { !it.done }
            } else {
                workOrders
            }

        /*
         * DONE (C4 · Navegación) Añade al Scaffold una `topBar` con una `TopAppBar`:
         *  - El título cambia según la pantalla que está arriba del back stack (`backStack.last()`).
         *    Tienes los textos en strings.xml: `title_work_orders` y `title_work_order_detail`.
         *    En T08, tienes un buen ejemplo con titleFor, aunque también puedes usar un when
         *  - En `navigationIcon` usa el componente `BackButton` (ui/components), pero SOLO cuando
         *    haya algo debajo en el back stack: el botón de arriba nunca debe sacar de la app.
         */
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(titleFor(backStack.last()))) },
                    navigationIcon = {
                        if (backStack.size > 1) { // Arriba nunca saca de la app
                            BackButton(onClick = { backStack.removeLastOrNull() })
                        }
                    }
                )
            }
        ) { innerPadding ->

            /*
             * DONE (C3 · Navegación) Implementa el NavDisplay. No olvides pasarle a NavDisplay el
             *  `Modifier.padding(innerPadding)`.
             *

             */


            NavDisplay(
                backStack = backStack,
                onBack = { backStack.removeLastOrNull() },
                modifier = Modifier.padding(innerPadding),
                entryProvider = entryProvider {
                    entry<ListScreen> {
                        WorkOrderListScreen(
                            workOrders = visibleWorkOrders,
                            showOnlyPending = showOnlyPending,
                            onShowOnlyPendingChange = { viewModel.onShowOnlyPendingChange(it) },
                            onWorkOrderClick = {
                                viewModel.onWorkOrderClick(id = it)
                                backStack.add(DetailScreen) // Provisional
                            },
                        )
                    }
                    entry<DetailScreen> {
                        WorkOrderDetailScreen(
                            workOrder = selectedWorkOrder,
                            onToggle = { viewModel.onToggleDone(
                                id = selectedWorkOrder.id,
                                done = it)
                            },
                        )
                        // entry<Progress> igual, con uiState
                    }
                }
            )
        }
    }

}

@StringRes
private fun titleFor(key: Any): Int = when (key) {
    ListScreen -> R.string.title_work_orders
    DetailScreen -> R.string.title_work_order_detail
    else -> R.string.app_name
}
