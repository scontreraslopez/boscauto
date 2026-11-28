package net.iessochoa.sergiocontreras.boscauto

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import net.iessochoa.sergiocontreras.boscauto.data.WorkOrderRepository
import net.iessochoa.sergiocontreras.boscauto.ui.screens.WorkOrderListScreen
import net.iessochoa.sergiocontreras.boscauto.ui.theme.BoscautoTheme

/**
 * Raíz de la UI: aplica el tema y monta el `Scaffold`.
 *
 * Ahora mismo solo enseña la lista. ⚠️ Antes de tocar nada, lee ENUNCIADO.md (raíz del
 * proyecto): te dice en qué orden hacer los `TODO` y qué hacer si uno no te sale.
 *
 *  A · Composición y estado  A1 WorkOrderCard · A2 TaskRow · A3 WorkOrderDetailScreen
 *                            · A4 WorkOrderListScreen
 *  B · MVVM                  B1 BoscautoUiState · B2 BoscautoViewModel · B3 conectarlo aquí
 *  C · Navegación            C1 Keys.kt · C2 back stack · C3 NavDisplay · C4 TopAppBar
 *                            (C2–C4, aquí)
 */
@Composable
fun BoscautoApp() {
    BoscautoTheme {

        /*
         * TODO (B3 · MVVM) El estado ya no se crea aquí con `remember` (ni la lista ni el filtro
         *  que subiste en A4): lo da el ViewModel.
         *  - Recibe el ViewModel como parámetro de BoscautoApp con un valor por defecto:
         *        viewModel: BoscautoViewModel = viewModel()
         *  - Lee el estado con
         *        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
         *  - El filtrado se queda aquí, pero ahora a partir de `uiState.workOrders` y
         *    `uiState.showOnlyPending`.
         *  - Los eventos de las pantallas llaman a funciones del ViewModel; puedes pasarlas
         *    como referencia: `viewModel::onAlgo`.
         *  - Comprueba que, al rotar la pantalla, el filtro sigue como estaba.
         *
         *  Imports: androidx.lifecycle.viewmodel.compose.viewModel
         *           androidx.lifecycle.compose.collectAsStateWithLifecycle
         */
        val workOrders = remember { WorkOrderRepository.getWorkOrders() }

        /*
         * TODO (C2 · Navegación) Crea el back stack. Empieza con la pantalla de la lista:
         *        val backStack = rememberNavBackStack(HomeScreenKey)
         *  Para ir a otra pantalla se añade su clave (`add`); para volver se quita la última
         *  (`removeLastOrNull`).
         */

        /*
         * TODO (C4 · Navegación) Añade al Scaffold una `topBar` con una `TopAppBar`:
         *  - El título cambia según la pantalla que está arriba del back stack (`backStack.last()`).
         *    Tienes los textos en strings.xml: `title_work_orders` y `title_work_order_detail`.
         *    Un `when` sobre la clave te sirve para elegir el texto.
         *  - En `navigationIcon` usa el componente `BackButton` (ui/components), pero SOLO cuando
         *    haya algo debajo en el back stack: el botón de arriba nunca debe sacar de la app.
         *  - TopAppBar es experimental: anota BoscautoApp con
         *        @OptIn(ExperimentalMaterial3Api::class)
         */
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

            /*
             * TODO (C3 · Navegación) Sustituye la llamada directa a WorkOrderListScreen por un
             *  `NavDisplay(backStack = ..., onBack = ..., entryProvider = entryProvider { ... })`
             *  con una `entry<...>` por cada clave:
             *   - HomeScreenKey  -> WorkOrderListScreen. Al pulsar una orden se guarda cuál es
             *                       (evento del ViewModel) y se navega al detalle.
             *   - DetalScreenKey -> WorkOrderDetailScreen con la orden seleccionada. Al pulsar
             *                       la fila de la tarea se marca/desmarca como hecha.
             *  No olvides pasarle a NavDisplay el `Modifier.padding(innerPadding)`.
             *
             *  Plan B (sin ViewModel): guarda el id pulsado con `remember` aquí mismo y busca
             *  la orden con `WorkOrderRepository.getWorkOrder(id)`.
             *
             *  Imports: androidx.navigation3.runtime.entryProvider
             *           androidx.navigation3.runtime.rememberNavBackStack
             *           androidx.navigation3.ui.NavDisplay
             */
            WorkOrderListScreen(
                workOrders = workOrders,
                onWorkOrderClick = { },
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
