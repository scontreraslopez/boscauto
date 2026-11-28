# Boscauto 🔧

Es una aplicación para llevar las órdenes de trabajo de un taller: cada orden va contra un
vehículo y tiene **una** tarea (cambiar ruedas, cambiar aceite, revisar frenos…).
Una excusa para practicar navegación, estado y MVVM.

## ¿De qué va?

En un taller, cada coche entra con una **orden de trabajo** que dice qué hay que hacer. Cuando el
trabajo está hecho se marca como terminado, y hasta entonces la orden queda pendiente.

Boscauto reproduce esa idea a pequeña escala: una lista de órdenes que se puede filtrar para ver
solo las pendientes, y una pantalla de detalle con la tarea de cada una.

> Proyecto educativo y personal. Los datos son de ejemplo, escritos a mano.

## Ámbito

Boscauto imagina la PDA que lleva el técnico del taller. Por la mañana tiene la lista de órdenes
de trabajo que debe atender. Cuando termina la tarea de una orden, la marca como **finalizada**;
mientras no lo haga, la orden sigue **pendiente**.

Por ahora queda fuera del alcance: usuarios y acceso, persistencia (los datos viven en memoria),
altas y ediciones de vehículos u órdenes, y facturación o tiempos de trabajo.

## Modelo de datos

En el taller hay **vehículos**. Cada **orden de trabajo** relaciona un vehículo con **una tarea**,
que es de uno de los cuatro tipos posibles y está finalizada o pendiente. El modelo es plano: no
hay listas anidadas.

```mermaid
classDiagram
    direction LR
    WorkOrder "*" --> "1" Vehicle : vehículo
    WorkOrder --> TaskType : tarea
    class Vehicle {
        +String plate
        +String model
    }
    class WorkOrder {
        +Int id
        +Vehicle vehicle
        +TaskType taskType
        +Boolean done
    }
    class TaskType {
        <<enumeration>>
        TIRE_CHANGE
        OIL_CHANGE
        AIR_REFILL
        BRAKE_CHECK
    }
```

| Entidad | Campos | Descripción |
|---|---|---|
| `Vehicle` | `plate: String`, `model: String` | Un vehículo del taller, identificado por su matrícula. |
| `WorkOrder` | `id: Int`, `vehicle: Vehicle`, `taskType: TaskType`, `done: Boolean` | Relaciona un vehículo con su tarea. `done = false` significa pendiente y `true`, finalizada. |
| `TaskType` | enum | Los cuatro tipos de tarea permitidos. |

Tipos de tarea (`TaskType`):

| Valor | Texto en la app |
|---|---|
| `TIRE_CHANGE` | Cambiar ruedas |
| `OIL_CHANGE` | Cambiar aceite |
| `AIR_REFILL` | Recargar aire |
| `BRAKE_CHECK` | Revisar frenos |

## Qué hace ahora mismo

- **Lista de órdenes** (`WorkOrderListScreen`): tarjetas con matrícula, modelo y "tarea · estado"
  (p. ej. "Cambiar aceite · Pendiente").
  Un `FilterChip` "Solo pendientes" filtra la lista. El estado del filtro vive en `BoscautoApp`
  y la pantalla solo lo recibe (*state hoisting*).
- **Detalle de la orden** (`WorkOrderDetailScreen`): cabecera con el vehículo y la fila de su
  tarea. `TaskRow` es un `toggleable` con `Role.Checkbox`, así que toda la fila es el control.
  Todavía no está conectada a la lista ni cambia nada.
- **Tipos de tarea con `enum class`** (`TaskType`): cada tipo guarda su `@StringRes` y su
  `@DrawableRes`. Los iconos son VectorDrawables sencillos en `res/drawable/task_*.xml`, de momento
  como placeholder.
- **Datos de ejemplo** (`WorkOrderRepository`): ocho órdenes escritas a mano, tres de ellas ya
  completadas para que el filtro tenga algo que quitar. `getWorkOrder(id)` busca una por id y, si no
  existe, devuelve `ERROR_WORK_ORDER` en lugar de `null`.

## Hoja de ruta

Partido a partido 🙂. Iremos añadiendo piezas según las vayamos aprendiendo:

- [x] Componentes Compose reutilizables y estado elevado
- [x] Modelar las opciones con `enum` en lugar de `Int` (`TaskType`)
- [x] Lista de órdenes con filtro "Solo pendientes"
- [x] Pantalla de detalle de la orden (sin conectar todavía)
- [ ] **Navegación** con Navigation 3: lista → detalle con claves `@Serializable` (`HomeScreenKey`, `DetalScreenKey`)
  y un `NavDisplay`. La `TopAppBar` cambia el título según la pantalla y solo muestra el botón de
  volver cuando hay algo debajo en el back stack
- [ ] **MVVM**: sacar el estado a un `ViewModel` con `StateFlow` (filtro, orden seleccionada y toggle
  de la tarea), que también sobrevive a la rotación. Los eventos que llevan un valor lo reciben como
  parámetro (`onShowOnlyPendingChange(Boolean)`)
- [ ] **Pantalla resumen** stateless con las órdenes pendientes
- [ ] Lo que vaya surgiendo…

## Stack

- Kotlin 2.4
- Jetpack Compose (BOM 2026.09) + Material 3
- Navigation 3 (1.2) + kotlinx.serialization
- Lifecycle 2.11 (ViewModel para Compose)
- minSdk 26 · targetSdk 37

## Estructura

```
app/src/main/java/net/iessochoa/sergiocontreras/boscauto/
├── MainActivity.kt
├── BoscautoApp.kt           # Raíz de la UI: tema + Scaffold
├── BoscautoUiState.kt       # Estado de la UI (para el paso a MVVM)
├── BoscautoViewModel.kt     # ViewModel vacío (para el paso a MVVM)
├── data/                    # WorkOrderRepository
├── model/                   # WorkOrder, Vehicle, TaskType
└── ui/
    ├── components/          # WorkOrderCard, TaskRow, BackButton
    ├── screens/             # WorkOrderListScreen, WorkOrderDetailScreen
    └── theme/               # Colores, tipografía y tema
```

## Cómo ejecutarla

1. Abre el proyecto en Android Studio.
2. Espera a que termine la sincronización de Gradle.
3. Ejecuta la configuración `app` en un emulador o en un dispositivo con Android 8.0 (API 26) o superior.
