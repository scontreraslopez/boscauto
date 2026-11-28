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

## Así se ve terminada

Este es el recorrido completo con la app acabada (navegación + MVVM). Léelo de izquierda a derecha
y de arriba abajo:

| 1. Lista de órdenes | 2. Filtro *Solo pendientes* | 3. Detalle de la orden pulsada |
|:---:|:---:|:---:|
| ![Lista con las ocho órdenes, pendientes y terminadas](docs/screenshots/01-lista.png) | ![Con el filtro activo solo quedan las pendientes](docs/screenshots/02-filtro.png) | ![Detalle de la orden 1 con la flecha de volver](docs/screenshots/03-detalle.png) |
| Las 8 órdenes. Sin flecha de volver: es la primera pantalla. | Solo quedan las pendientes. | Título nuevo y flecha de volver. La tarea está sin marcar. |

| 4. Se marca la tarea | 5. Se vuelve a la lista | 6. Se quita el filtro |
|:---:|:---:|:---:|
| ![La tarea Cambiar aceite marcada como hecha](docs/screenshots/04-tarea-marcada.png) | ![Lista filtrada sin la orden 1234 BCD](docs/screenshots/05-volver-con-filtro.png) | ![Lista completa con la orden 1234 BCD terminada](docs/screenshots/06-lista-terminada.png) |
| Al tocar la fila se marca la casilla. | El filtro sigue activo y 1234 BCD ya no sale, porque ya no está pendiente. | 1234 BCD aparece como **Terminada**: el cambio del detalle llega a la lista. |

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
  Un `FilterChip` "Solo pendientes" filtra la lista. De momento la pantalla es *stateful*: guarda
  el filtro con `remember` y filtra ella misma, así que el filtro se pierde al rotar.
- **Detalle de la orden** (`WorkOrderDetailScreen`): cabecera con el vehículo y la fila de su
  tarea. `TaskRow` es un `toggleable` con `Role.Checkbox`, así que toda la fila es el control.
  De momento `TaskRow` guarda su propio estado con `remember`: la casilla se marca, pero el cambio
  no sale de la fila. Todavía no está conectada a la lista.
- **Tipos de tarea con `enum class`** (`TaskType`): cada tipo guarda su `@StringRes` y su
  `@DrawableRes`. Los iconos son VectorDrawables sencillos en `res/drawable/task_*.xml`, de momento
  como placeholder.
- **Datos de ejemplo** (`WorkOrderRepository`): ocho órdenes escritas a mano, tres de ellas ya
  completadas para que el filtro tenga algo que quitar. `getWorkOrder(id)` busca una por id y, si no
  existe, devuelve `ERROR_WORK_ORDER` en lugar de `null`.

## Hoja de ruta

Partido a partido 🙂. Iremos añadiendo piezas según las vayamos aprendiendo:

- [x] Componentes Compose reutilizables
- [x] Modelar las opciones con `enum` en lugar de `Int` (`TaskType`)
- [x] Lista de órdenes con filtro "Solo pendientes"
- [x] Pantalla de detalle de la orden (sin conectar todavía)
- [ ] **Estado elevado** (*state hoisting*): `TaskRow`, `WorkOrderDetailScreen` y
  `WorkOrderListScreen` pasan a ser *stateless* y reciben el valor y el evento por parámetro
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
├── data/                    # WorkOrderRepository
├── model/                   # WorkOrder, Vehicle, TaskType
├── navigation/
│   └── Keys.kt              # Claves de navegación (por hacer)
└── ui/
    ├── BoscautoUiState.kt   # Estado de la UI (por hacer)
    ├── BoscautoViewModel.kt # ViewModel vacío (por hacer)
    ├── components/          # WorkOrderCard, TaskRow, BackButton
    ├── screens/             # WorkOrderListScreen, WorkOrderDetailScreen
    └── theme/               # Colores, tipografía y tema
```

## Cómo ejecutarla

1. Abre el proyecto en Android Studio.
2. Espera a que termine la sincronización de Gradle.
3. Ejecuta la configuración `app` en un emulador o en un dispositivo con Android 8.0 (API 26) o superior.
