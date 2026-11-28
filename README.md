# Boscauto 🔧

Boscauto es la PDA del técnico de un taller. Cada coche que entra lleva una **orden de trabajo**
con **una** tarea: cambiar ruedas, cambiar aceite, recargar aire o revisar frenos. Por la mañana
el técnico ve la lista de órdenes que tiene que atender. Cuando acaba la tarea de una orden, la
marca como **terminada**. Hasta entonces la orden sigue **pendiente**.

Es el proyecto del examen: con él vas a practicar composición, estado, MVVM y navegación.
**Este README es el enunciado.**

> Proyecto educativo. Los datos son de ejemplo, escritos a mano.

## ⚠️ Antes de empezar, lee esto

Tómate **10 minutos** para leer este documento entero y para probar la app antes de escribir código.
No es tiempo perdido.

**Este enunciado es tu brújula.** El examen es una secuencia de ejercicios cortos, agrupados en
tres bloques (**A**, **B** y **C**). Cada ejercicio tiene un identificador (**A1**, **A2**… **C4**)
y en el código hay un `TODO` con ese mismo identificador. En todo momento tienes que saber en qué
ejercicio estás. Cada ejercicio te dice:

- 📍 **Dónde**: qué archivo abrir.
- 🎯 **Qué conseguir**: el objetivo, sin la solución.
- ✅ **Cómo sabes que está bien**: qué comprobar.
- ➡️ **Siguiente**: a dónde ir después, si sigues la ruta sugerida (apartado 7).
- 🆘 **Si no te sale**: ⏭ a qué ejercicio puedes saltar, o ⛔ si ese bloque se acaba ahí.

Reglas del juego:

- **Hay una ruta sugerida** (apartado 7): primero una app que funcione y luego a subir nota.
  Es una sugerencia: hazlo en el orden en que te sientas más cómodo, respetando el mapa de
  dependencias. Si sabes hacer el ejercicio, hazlo. Si no, mira su 🆘.
- **Al terminar cada ejercicio la app debe compilar.** Si un ejercicio rompe la compilación a
  propósito, el enunciado te avisa y te dice en qué ejercicio se arregla.
- **Antes de saltar, deja el proyecto compilando.** Deshaz con `Ctrl+Z` o, en el archivo,
  clic derecho → **Local History → Show History** y vuelve a una versión anterior. También puedes utilizar git.
- **El "cómo" está en el código.** Cada ejercicio tiene un comentario `TODO (A1 · …)` con pistas
  paso a paso. Para verlos todos: **View → Tool Windows → TODO**.
- **No hace falta tocar** `MainActivity`, `model/`, `data/`, `ui/theme/`, `strings.xml` ni
  `BackButton`.

## 1. Así se ve terminada

Este es el recorrido completo con la app acabada. Léelo de izquierda a derecha y de arriba abajo:

| 1. Lista de órdenes | 2. Filtro *Solo pendientes* | 3. Detalle de la orden pulsada |
|:---:|:---:|:---:|
| ![Lista con las ocho órdenes, pendientes y terminadas](docs/screenshots/01-lista.png) | ![Con el filtro activo solo quedan las pendientes](docs/screenshots/02-filtro.png) | ![Detalle de la orden 1 con la flecha de volver](docs/screenshots/03-detalle.png) |
| Las 8 órdenes. Sin flecha de volver: es la primera pantalla. | Solo quedan las pendientes. | Título nuevo y flecha de volver. La tarea está sin marcar. |

| 4. Se marca la tarea | 5. Se vuelve a la lista | 6. Se quita el filtro |
|:---:|:---:|:---:|
| ![La tarea Cambiar aceite marcada como hecha](docs/screenshots/04-tarea-marcada.png) | ![Lista filtrada sin la orden 1234 BCD](docs/screenshots/05-volver-con-filtro.png) | ![Lista completa con la orden 1234 BCD terminada](docs/screenshots/06-lista-terminada.png) |
| Al tocar la fila se marca la casilla. | El filtro sigue activo y 1234 BCD ya no sale, porque ya no está pendiente. | 1234 BCD aparece como **Terminada**: el cambio del detalle llega a la lista. |

- **Lista** (`WorkOrderListScreen`): todas las órdenes. El chip *Solo pendientes* oculta las
  terminadas.
- **Detalle** (`WorkOrderDetailScreen`): la orden que has pulsado. Al tocar la fila de la tarea se
  marca o se desmarca como hecha, y **ese cambio se ve en la lista** al volver.
- **Barra superior**: el título cambia según la pantalla. La flecha de volver solo aparece en el
  detalle.

## 2. Qué se evalúa y cómo se corrige

| Bloque | Qué demuestra | Ejercicios | Puntos |
|---|---|---|---|
| **A · Composición y estado** | Maquetar un componente con `Column` y `Text`, y convertir componentes *stateful* en *stateless* (*state hoisting*) | A1, A2, A3, A4 | 3 |
| **B · MVVM** | Sacar el estado a un `UiState` + `ViewModel` con `StateFlow` | B1, B2, B3 | 4 |
| **C · Navegación** | Navegar lista → detalle con Navigation 3 y una `TopAppBar` | C1, C2, C3, C4 | 3 |

**Reglas generales**

1. ⛔ **Si el proyecto no compila, o la app se cierra al arrancar, la nota es 0.** Se corrige tal
   cual lo entregas: no se arregla nada al corregir.
2. **Solo puntúa lo que funciona.** Un nivel se consigue cuando su comprobación (✅) se cumple en la
   app o en la *preview*. El código comentado o que no se ejecuta no cuenta.
3. **Los niveles se acumulan.** Para tener un nivel tienes que cumplir también los anteriores.
   Cuenta el nivel más alto al que llegas, no se suman niveles sueltos.

**Bloque A · Composición y estado (3 puntos)**

| Parte | Nivel | Qué hace falta | Nota |
|---|---|---|---|
| Composición (A1) | 0 | La tarjeta sigue en una línea, o enseña `OIL_CHANGE` o `false` | 0 |
| | 1 | Tres líneas, pero falta el estilo o el margen | 0,5 |
| | 2 | Igual que la captura, con los textos de `strings.xml` | 1 |
| Estado (A2–A4) | 0 | Ningún componente es *stateless* | 0 |
| | 1 | A2 + A3 **o** A4 funcionan, y las *previews* compilan | 1 |
| | 2 | A2 + A3 **y** A4 | 1,5 |
| | 3 | Lo anterior, sin ningún `remember` de estado en los componentes y con las firmas valor + evento exactas | 2 |

**Bloque B · MVVM (4 puntos)**

| Nivel | Qué hace falta | Nota |
|---|---|---|
| 0 | No hay `UiState`, o el ViewModel no se puede usar | 0 |
| 1 | B1: `data class` con `val` y valores por defecto; `BoscautoUiState()` es válido | 0,5 |
| 2 | B2: `MutableStateFlow` privado, `StateFlow` público y eventos con `update { it.copy(...) }` | 1,5 |
| 3 | **B3: conectado, y el filtro sobrevive a la rotación** | 3 |
| 4 | Los tres eventos funcionan bien (el *toggle* sin modificar la lista original) y no queda estado en `BoscautoApp` | 4 |

**Bloque C · Navegación (3 puntos)**

| Nivel | Qué hace falta | Nota |
|---|---|---|
| 0 | No hay claves | 0 |
| 1 | C1 + C2: claves `@Serializable` que son `NavKey`, y back stack creado | 0,5 |
| 2 | **C3: al pulsar una orden se ve su detalle, y *atrás* vuelve a la lista** (la primera versión, sin ViewModel, vale) | 1,5 |
| 3 | C4: el título cambia según la pantalla, y la flecha solo sale en el detalle y vuelve | 2,5 |
| 4 | Todo integrado: el recorrido de las capturas del apartado 1 funciona entero (la tarea marcada se ve en la lista y el filtro se mantiene al volver) | 3 |

## 3. Modelo de datos

El modelo ya está hecho (`model/`) y **no tienes que cambiarlo**. En el taller hay **vehículos**.
Cada **orden de trabajo** relaciona un vehículo con **una tarea**, que es de uno de los cuatro
tipos posibles y está terminada o pendiente. El modelo es plano: no hay listas anidadas.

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

| Clase | Campos | Para qué sirve |
|---|---|---|
| `Vehicle` | `plate: String`, `model: String` | El coche de la orden: matrícula (`"1234 BCD"`) y modelo (`"Seat León"`). |
| `WorkOrder` | `id: Int`, `vehicle: Vehicle`, `taskType: TaskType`, `done: Boolean` | Una orden de trabajo. `done = false` → pendiente; `done = true` → terminada. |
| `TaskType` | enum | Los 4 tipos de tarea. Cada uno guarda el id de su texto (`labelRes`) y de su icono (`iconRes`). |

| Valor de `TaskType` | Texto en la app |
|---|---|
| `TIRE_CHANGE` | Cambiar ruedas |
| `OIL_CHANGE` | Cambiar aceite |
| `AIR_REFILL` | Recargar aire |
| `BRAKE_CHECK` | Revisar frenos |

Las tres son `data class` (o `enum`) con todas sus propiedades `val`: **no se modifican**. Para
"cambiar" una orden se crea una copia con `copy(...)`.

## 4. De dónde salen los datos

De `data/WorkOrderRepository`. Es un `object`, así que lo usas directamente, sin crearlo:

| Función | Devuelve |
|---|---|
| `WorkOrderRepository.getWorkOrders()` | La lista con las **8 órdenes** de ejemplo (3 ya terminadas). |
| `WorkOrderRepository.getWorkOrder(id)` | La orden con ese id. Si no existe, **no devuelve `null`**: devuelve `WorkOrderRepository.ERROR_WORK_ORDER` (id `-1`). |

Los datos están en memoria: cada vez que arrancas la app vuelven a estar como al principio. Es
normal.

## 5. Mapa del proyecto

```
app/src/main/java/net/iessochoa/sergiocontreras/boscauto/
├── BoscautoApp.kt                 ✏️ C2, C3, C4, B3 (y de paso A3, A4) · raíz de la UI: tema + Scaffold
├── MainActivity.kt                   (no se toca)
├── data/WorkOrderRepository.kt       (no se toca) los datos
├── model/                            (no se toca) WorkOrder, Vehicle, TaskType
├── navigation/Keys.kt             ✏️ C1 · vacío
└── ui/
    ├── BoscautoUiState.kt         ✏️ B1 · vacío
    ├── BoscautoViewModel.kt       ✏️ B2 · ViewModel vacío
    ├── components/
    │   ├── WorkOrderCard.kt       ✏️ A1  👀 y además, ejemplo de componente stateless
    │   ├── TaskRow.kt             ✏️ A2
    │   └── BackButton.kt             (no se toca) lo usarás en C4
    ├── screens/
    │   ├── WorkOrderDetailScreen.kt  ✏️ A3
    │   └── WorkOrderListScreen.kt    ✏️ A4
    └── theme/                        (no se toca) colores, tipografía y tema
```

Stack: Kotlin 2.4 · Jetpack Compose (BOM 2026.09) + Material 3 · Navigation 3 (1.2) +
kotlinx.serialization · Lifecycle 2.11 (ViewModel para Compose) · minSdk 26 · targetSdk 37.

## 6. Prueba la app antes de tocar nada

1. Abre el proyecto en Android Studio y espera a que termine la sincronización de Gradle.
2. Ejecuta la configuración `app` en un emulador o en un dispositivo con Android 8.0 (API 26) o
   superior.

La app arranca y enseña la lista, pero está a medio hacer **a propósito**. Fíjate en esto:

| Si haces esto… | …pasa esto ❌ | Se resuelve al implementar |
|---|---|---|
| Miras las tarjetas de la lista | Todo en una línea, pegado al borde y con `OIL_CHANGE false` | A1 |
| Abres `TaskRow.kt` | Guarda su propio `done` con `remember`: la casilla se marca, pero el cambio no sale de la fila | A2, A3 |
| Activas *Solo pendientes* y rotas la pantalla | El filtro se pierde | A4, B1, B2, B3 |
| Pulsas una orden | No pasa nada: no hay navegación | C1, C2, C3 |
| Buscas la pantalla de detalle | Solo se ve en su *preview* | C3 |
| Buscas la barra de arriba con el título | No hay | C4 |

## 7. Ejercicios

Mucha gente se pone nerviosa y empieza a picar código sin saber muy bien por dónde ni para qué.
Tranquilidad: si has leído hasta aquí, ya sabes de qué va la app, cómo son los datos, dónde está
cada cosa y cómo se corrige. Ahora, ejercicio a ejercicio.

> En cada ejercicio, **lee el `TODO` del archivo entero antes de escribir**. Los pasos vienen
> numerados.

### Ruta sugerida: primero un MVP

Es una **sugerencia**, no una obligación. Si te sientes más cómodo haciendo los bloques en orden
(A → B → C) o de otra forma, adelante: solo tienes que respetar las flechas del mapa de
dependencias. Cuando un ejercicio cambia según lo que ya tengas hecho, lo verás marcado con 🔀.

La idea de la ruta es tener cuanto antes una app que **funcione**, un MVP (lista → detalle →
volver), y a partir de ahí ir subiendo nota. Así, pase lo que pase, entregas algo que compila y se
puede usar.

| Fase | Ejercicios | Qué tienes al acabar |
|---|---|---|
| 0 · Calentamiento (10 min como mucho) | A1 | Las tarjetas de la lista se ven bien |
| 1 · MVP | C1 → C2 → C3 → C4 | La app navega: lista → detalle → volver, con título y flecha |
| 2 · El ViewModel | B1 → B2 | El ViewModel existe y compila, aunque todavía no se usa |
| 3 · Estado | A2 → A3 → A4 | Los componentes son *stateless* |
| 4 · Conectar | B3 | El filtro sobrevive a la rotación y la tarea marcada se ve en la lista |
| 5 · Repaso | Apartado 8 | Revisas el checklist y entregas |

¿Por qué B3 va al final? Porque conecta el ViewModel con las pantallas, y para conectarlas tienen
que recibir el estado por parámetro: eso es justo lo que haces en A2–A4.
