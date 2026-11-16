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
