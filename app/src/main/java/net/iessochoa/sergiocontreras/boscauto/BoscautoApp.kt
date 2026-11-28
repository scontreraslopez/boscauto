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
 * Ahora mismo solo enseña la lista. ⚠️ Antes de tocar nada, lee el README.md (raíz del
 * proyecto). Es el enunciado: qué hace la app, cómo se corrige y una ruta sugerida.
 *
 *  A · Composición y estado  A1 WorkOrderCard · A2 TaskRow · A3 WorkOrderDetailScreen
 *                            · A4 WorkOrderListScreen
 *  B · MVVM                  B1 BoscautoUiState · B2 BoscautoViewModel · B3 conectarlo aquí
 *  C · Navegación            C1 Keys.kt · C2 back stack · C3 NavDisplay · C4 TopAppBar
 *                            (C2–C4, aquí)
 *
 *  Ruta sugerida (no obligatoria): A1 → C1 C2 C3 C4 → B1 B2 → A2 A3 A4 → B3
 */
@Composable
fun BoscautoApp() {
    BoscautoTheme {

        /*
         * TODO (B3 · MVVM) Conecta el ViewModel. Desde aquí, BoscautoApp ya no guarda estado
         *  con `remember` (solo el back stack): ni la lista, ni el filtro que subiste en A4, ni
         *  el id de la orden que guardaste en C3. Todo eso lo da el ViewModel.
         *   1. Recibe el ViewModel como parámetro de BoscautoApp con un valor por defecto:
         *          viewModel: BoscautoViewModel = viewModel()
         *   2. Lee el estado:
         *          val uiState by viewModel.uiState.collectAsStateWithLifecycle()
         *   3. Lista: el filtrado se queda aquí, pero ahora a partir de `uiState.workOrders` y
         *      `uiState.showOnlyPending`. El evento del chip va al ViewModel.
         *   4. Al pulsar una orden: avisa al ViewModel (con el id) y después navega al detalle.
         *   5. Detalle: la orden sale del `uiState` y `onToggleDone` va al ViewModel.
         *   6. Borra los `remember` que ya no hacen falta.
         *  Las funciones del ViewModel se pueden pasar como referencia: `viewModel::onAlgo`.
         *  ¿Te falta algo del bloque A? Conecta solo lo que tengas (sin A4, solo la lista; sin A3,
         *  el detalle sin evento).
         *  ¿Aún no tienes el NavDisplay (C3)? Conecta solo la lista; el clic y el detalle los
         *  conectarás en C3.
         *  Comprueba: con el filtro activo, rota → sigue activo. Marca la tarea y vuelve → en la
         *  lista sale "Terminada". Rota estando en el detalle → sigue la misma orden.
         *
         *  Imports: androidx.lifecycle.viewmodel.compose.viewModel
         *           androidx.lifecycle.compose.collectAsStateWithLifecycle
         *           androidx.compose.runtime.getValue
         */
        val workOrders = remember { WorkOrderRepository.getWorkOrders() }

        /*
         * TODO (C2 · Navegación) Crea el back stack. Empieza con la pantalla de la lista:
         *        val backStack = rememberNavBackStack(HomeScreenKey)
         *  Para ir a otra pantalla se añade su clave (`add`); para volver se quita la última
         *  (`removeLastOrNull`).
         *
         *  Imports: androidx.navigation3.runtime.rememberNavBackStack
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
             *  con una `entry<...>` por cada clave. No olvides pasarle a NavDisplay el
             *  `Modifier.padding(innerPadding)`.
             *
             *  Primera versión, sin ViewModel (si sigues la ruta sugerida, es la que toca):
             *   1. Arriba, junto al back stack, guarda el id de la orden pulsada:
             *          var selectedId by remember { mutableIntStateOf(-1) }
             *   2. entry<HomeScreenKey>  -> WorkOrderListScreen. Al pulsar una orden, guarda su
             *                               id en `selectedId` y navega al detalle.
             *   3. entry<DetalScreenKey> -> WorkOrderDetailScreen con la orden
             *                               `WorkOrderRepository.getWorkOrder(selectedId)`.
             *  Con esta versión, marcar la tarea todavía no llega a la lista, y si rotas estando
             *  en el detalle puede salir la orden de error (id -1). Es normal: se arregla en B3.
             *  Comprueba: pulsas una orden → ves SU detalle (mira la matrícula); atrás → lista.
             *
             *  ¿Ya tienes el ViewModel conectado (B3)? Entonces no hace falta el `remember`: al
             *  pulsar, avisa al ViewModel, y el detalle usa la orden del `uiState`.
             *  ¿Ya tienes A3? El detalle necesita el evento: de momento, `onToggleDone = { }`.
             *  ¿Ya tienes A4? La lista necesita el filtro que subiste aquí. Déjalo FUERA de la
             *  entry, junto al back stack, o se perderá al ir al detalle.
             *
             *  Imports: androidx.navigation3.runtime.entryProvider
             *           androidx.navigation3.ui.NavDisplay
             *           androidx.compose.runtime.mutableIntStateOf
             *           androidx.compose.runtime.getValue
             *           androidx.compose.runtime.setValue
             */
            WorkOrderListScreen(
                workOrders = workOrders,
                onWorkOrderClick = { },
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
