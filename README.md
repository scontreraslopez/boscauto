# Boscauto 🔧

Es una aplicación para llevar las órdenes de trabajo de un taller: cada orden va contra un
vehículo y tiene una lista corta de tareas (cambiar ruedas, cambiar aceite, revisar frenos…).
Una excusa para practicar navegación, estado y MVVM.

## ¿De qué va?

En un taller, cada coche entra con una **orden de trabajo** que dice qué hay que hacer. Mientras
se trabaja, se van marcando las tareas hechas, y la orden queda pendiente hasta que la última
tarea está terminada.

Boscauto reproduce esa idea a pequeña escala: una lista de órdenes que se puede filtrar para ver
solo las pendientes, y una pantalla de detalle con las tareas de cada una.

> Proyecto educativo y personal. Los datos son de ejemplo, escritos a mano.

## Ámbito

Boscauto imagina la PDA que lleva el técnico del taller. Por la mañana tiene la lista de órdenes
de trabajo que debe atender. Según va terminando cada tarea, la marca como **finalizada**, y la
orden sigue **pendiente** mientras le quede alguna tarea sin terminar.

Por ahora queda fuera del alcance: usuarios y acceso, persistencia (los datos viven en memoria),
altas y ediciones de vehículos u órdenes, y facturación o tiempos de trabajo.

## Modelo de datos

En el taller hay **vehículos**. Cada **orden de trabajo** relaciona un vehículo con una lista de
**tareas**. Cada tarea es de uno de los cuatro tipos posibles y está finalizada o pendiente.

```mermaid
classDiagram
    direction LR
    WorkOrder "*" --> "1" Vehicle : vehículo
    WorkOrder "1" *-- "*" Task : tareas
    Task --> TaskType : tipo
    class Vehicle {
        +String plate
        +String model
    }
    class WorkOrder {
        +Int id
        +Vehicle vehicle
        +List~Task~ tasks
        +isPending Boolean
    }
    class Task {
        +TaskType type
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
| `WorkOrder` | `id: Int`, `vehicle: Vehicle`, `tasks: List<Task>` | Relaciona un vehículo con sus tareas. `isPending` es `true` mientras haya alguna tarea sin terminar. |
| `Task` | `type: TaskType`, `done: Boolean` | Una tarea de la orden. `done = false` significa pendiente y `true`, finalizada. |
| `TaskType` | enum | Los cuatro tipos de tarea permitidos. |

Tipos de tarea (`TaskType`):

| Valor | Texto en la app |
|---|---|
| `TIRE_CHANGE` | Cambiar ruedas |
| `OIL_CHANGE` | Cambiar aceite |
| `AIR_REFILL` | Recargar aire |
| `BRAKE_CHECK` | Revisar frenos |

## Qué hace ahora mismo

- **Lista de órdenes** (`WorkOrderListScreen`): tarjetas con matrícula, modelo y "x/y tareas".
  Un `FilterChip` "Solo pendientes" filtra la lista. El estado del filtro vive en `BoscautoApp`
  y la pantalla solo lo recibe (*state hoisting*).
- **Detalle de la orden** (`WorkOrderDetailScreen`): cabecera con el vehículo y una fila por
  tarea. Cada `TaskRow` es un `toggleable` con `Role.Checkbox`, así que toda la fila es el control.
  Todavía no está conectada a la lista ni cambia nada.
- **Tipos de tarea con `enum class`** (`TaskType`): cada tipo guarda su `@StringRes` y su
  `@DrawableRes`. Los iconos son VectorDrawables sencillos en `res/drawable/task_*.xml`, de momento
  como placeholder.
- **Datos de ejemplo** (`WorkOrderRepository`): ocho órdenes escritas a mano, cuatro de ellas ya
  completadas para que el filtro tenga algo que quitar.

## Hoja de ruta

Partido a partido 🙂. Iremos añadiendo piezas según las vayamos aprendiendo:

- [x] Componentes Compose reutilizables y estado elevado
- [x] Modelar las opciones con `enum` en lugar de `Int` (`TaskType`)
- [x] Lista de órdenes con filtro "Solo pendientes"
- [x] Pantalla de detalle de la orden (sin conectar todavía)
- [ ] **Navegación** con Navigation Compose: lista → detalle pasando el `id`
- [ ] **MVVM**: sacar el estado a un `ViewModel` con `StateFlow` (filtro y toggle de tareas), que también sobrevive a la rotación
- [ ] **Pantalla resumen** stateless con las órdenes y tareas pendientes
- [ ] Lo que vaya surgiendo…

## Stack

- Kotlin 2.2
- Jetpack Compose (BOM 2026.02) + Material 3
- minSdk 26 · targetSdk 37

## Estructura

```
app/src/main/java/net/iessochoa/sergiocontreras/boscauto/
├── MainActivity.kt
├── BoscautoApp.kt           # Raíz de la UI: tema + Scaffold
├── data/                    # WorkOrder, Task, TaskType, WorkOrderRepository
└── ui/
    ├── components/          # WorkOrderCard, TaskRow
    ├── screens/             # WorkOrderListScreen, WorkOrderDetailScreen
    └── theme/               # Colores, tipografía y tema
```

## Cómo ejecutarla

1. Abre el proyecto en Android Studio.
2. Espera a que termine la sincronización de Gradle.
3. Ejecuta la configuración `app` en un emulador o en un dispositivo con Android 8.0 (API 26) o superior.
