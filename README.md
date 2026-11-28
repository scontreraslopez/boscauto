# Boscauto 🔧

Boscauto es la PDA del técnico de un taller. Cada coche que entra lleva una **orden de trabajo**
con **una** tarea: cambiar ruedas, cambiar aceite, recargar aire o revisar frenos. Por la mañana
el técnico ve la lista de órdenes que tiene que atender. Cuando acaba la tarea de una orden, la
marca como **terminada**. Hasta entonces la orden sigue **pendiente**.

Es el proyecto del examen: con él vas a practicar estado, composición, MVVM y navegación.

> Proyecto educativo. Los datos son de ejemplo, escritos a mano.

## Así se ve terminada

Este es el recorrido completo con la app acabada. Léelo de izquierda a derecha y de arriba abajo:

| 1. Lista de órdenes | 2. Filtro *Solo pendientes* | 3. Detalle de la orden pulsada |
|:---:|:---:|:---:|
| ![Lista con las ocho órdenes, pendientes y terminadas](docs/screenshots/01-lista.png) | ![Con el filtro activo solo quedan las pendientes](docs/screenshots/02-filtro.png) | ![Detalle de la orden 1 con la flecha de volver](docs/screenshots/03-detalle.png) |
| Las 8 órdenes. Sin flecha de volver: es la primera pantalla. | Solo quedan las pendientes. | Título nuevo y flecha de volver. La tarea está sin marcar. |

| 4. Se marca la tarea | 5. Se vuelve a la lista | 6. Se quita el filtro |
|:---:|:---:|:---:|
| ![La tarea Cambiar aceite marcada como hecha](docs/screenshots/04-tarea-marcada.png) | ![Lista filtrada sin la orden 1234 BCD](docs/screenshots/05-volver-con-filtro.png) | ![Lista completa con la orden 1234 BCD terminada](docs/screenshots/06-lista-terminada.png) |
| Al tocar la fila se marca la casilla. | El filtro sigue activo y 1234 BCD ya no sale, porque ya no está pendiente. | 1234 BCD aparece como **Terminada**: el cambio del detalle llega a la lista. |

## Modelo de datos

En el taller hay **vehículos**. Cada **orden de trabajo** relaciona un vehículo con **una tarea**,
que es de uno de los cuatro tipos posibles y está terminada o pendiente. El modelo es plano: no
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
| `WorkOrder` | `id: Int`, `vehicle: Vehicle`, `taskType: TaskType`, `done: Boolean` | Relaciona un vehículo con su tarea. `done = false` significa pendiente y `true`, terminada. |
| `TaskType` | enum | Los cuatro tipos de tarea. Cada uno guarda su texto (`@StringRes`) y su icono (`@DrawableRes`). |

Tipos de tarea (`TaskType`):

| Valor | Texto en la app |
|---|---|
| `TIRE_CHANGE` | Cambiar ruedas |
| `OIL_CHANGE` | Cambiar aceite |
| `AIR_REFILL` | Recargar aire |
| `BRAKE_CHECK` | Revisar frenos |

Los datos salen de `WorkOrderRepository`: ocho órdenes escritas a mano, tres de ellas ya
terminadas. Tiene dos funciones:

- `getWorkOrders()` devuelve todas.
- `getWorkOrder(id)` devuelve una por su id. Si no existe, devuelve `ERROR_WORK_ORDER` en lugar
  de `null`.

## Dónde está cada cosa

```
app/src/main/java/net/iessochoa/sergiocontreras/boscauto/
├── MainActivity.kt
├── BoscautoApp.kt           # Raíz de la UI: tema + Scaffold. Aquí acaba casi todo (A4, B3, C2–C4)
├── data/                    # WorkOrderRepository (hecho)
├── model/                   # WorkOrder, Vehicle, TaskType (hecho)
├── navigation/
│   └── Keys.kt              # Claves de navegación (C1)
└── ui/
    ├── BoscautoUiState.kt   # Estado de la UI, vacío (B1)
    ├── BoscautoViewModel.kt # ViewModel vacío (B2)
    ├── components/          # WorkOrderCard (A1), TaskRow (A2), BackButton (hecho)
    ├── screens/             # WorkOrderDetailScreen (A3), WorkOrderListScreen (A4)
    └── theme/               # Colores, tipografía y tema (no hace falta tocarlo)
```

## Cómo está cuando la abres

La app arranca y enseña la lista, pero está a medio hacer **a propósito**. Pruébala antes de tocar
nada:

| Si haces esto… | …pasa esto | Se resuelve al implementar |
|---|---|---|
| Miras las tarjetas de la lista | Todo en una línea, pegado al borde y con `OIL_CHANGE false` | A1 |
| Marcas la tarea en la *preview* del detalle | La casilla cambia, pero el cambio no sale de la fila | A2, A3 |
| Activas *Solo pendientes* y rotas la pantalla | El filtro se pierde | A4, B1, B2, B3 |
| Pulsas una orden | No pasa nada: no hay navegación | C1, C2, C3 |
| Buscas la pantalla de detalle | Solo se ve en su *preview* | C3 |
| Buscas la barra de arriba con el título | No hay | C4 |

Ya tienes hecho y no hace falta tocar: el modelo, el repositorio, los textos de `strings.xml` y
`BackButton`. `WorkOrderCard` está mal maquetada, pero ya es *stateless*: úsala de ejemplo.

## Itinerario sugerido

Mucha gente se pone nerviosa y empieza a picar código sin saber muy bien por dónde ni para qué.
Tranquilidad: si has leído hasta aquí, ya sabes de qué va la app, cómo son los datos y dónde está
cada cosa. Toma esto como una sugerencia de cómo enfocar el examen, por ejercicios.

Cada ejercicio tiene un identificador (A1, A2… C4) y en el código hay un `TODO` con ese mismo
identificador y los pasos numerados (míralos todos en *View → Tool Windows → TODO*). En
`ENUNCIADO.md` tienes, para cada uno, dónde está, qué conseguir, cómo comprobarlo y **qué hacer
si no te sale**.

**Bloque A · Composición y estado**

- **A1** · `WorkOrderCard` se maqueta como en la captura 1: tres líneas con su estilo y textos de
  `strings.xml`.
- **A2** · `TaskRow` deja de guardar su `done` con `remember`: recibe el valor y el evento por
  parámetro.
- **A3** · `WorkOrderDetailScreen` le pasa a `TaskRow` el valor y sube el evento hacia arriba.
- **A4** · `WorkOrderListScreen` recibe el filtro y su evento por parámetro, y pinta la lista que
  le llega, sin filtrarla ella.

**Bloque B · MVVM**

- **B1** · `BoscautoUiState`: una `data class` con todo lo que cambia mientras se usa la app.
- **B2** · `BoscautoViewModel`: guarda ese estado, lo expone como `StateFlow` y tiene una función
  por cada evento.
- **B3** · `BoscautoApp` obtiene el ViewModel y lee de él el estado. El filtro ya sobrevive a la
  rotación.

**Bloque C · Navegación** (Navigation 3)

- **C1** · Las claves de las dos pantallas: `HomeScreenKey` y `DetalScreenKey`.
- **C2** · El *back stack*, que empieza en la lista.
- **C3** · Un `NavDisplay` con una entrada por clave: al pulsar una orden se va a su detalle.
- **C4** · Una `TopAppBar` con el título de cada pantalla y el `BackButton` solo en el detalle.

Dos consejos:

- **Compila al acabar cada ejercicio.** Si algo deja de compilar y no sabes por qué, deshazlo
  antes de seguir.
- **Si un ejercicio se te atasca, no te quedes ahí.** Los bloques A, B y C se pueden hacer por
  separado. El enunciado te dice a qué ejercicio saltar.

## Cómo ejecutarla

1. Abre el proyecto en Android Studio.
2. Espera a que termine la sincronización de Gradle.
3. Ejecuta la configuración `app` en un emulador o en un dispositivo con Android 8.0 (API 26) o superior.

## Stack

- Kotlin 2.4
- Jetpack Compose (BOM 2026.09) + Material 3
- Navigation 3 (1.2) + kotlinx.serialization
- Lifecycle 2.11 (ViewModel para Compose)
- minSdk 26 · targetSdk 37
