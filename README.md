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
  clic derecho → **Local History → Show History** y vuelve a una versión anterior.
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

### Mapa de dependencias

Una flecha `X ──► Y` quiere decir que para hacer **Y** necesitas **X** hecho. Los tres bloques
empiezan por separado. Aunque un bloque se te atasque, **siempre puedes seguir con otro**.

```
A · Composición y estado   A1      A2 ──► A3      A4
B · MVVM                   B1 ──► B2 ──► B3
C · Navegación             C1 ──► C2 ──► C3 ──► C4
```

C3 tiene una primera versión sin ViewModel, así que el MVP no depende del bloque B. Y B3 conecta
lo que tengas del bloque A: si te falta algo, conecta solo eso.

---

### Fase 0 · Calentamiento

Un componente se **compone** de otros más pequeños (`Column`, `Row`, `Text`…) y se ajusta con
`Modifier` y con el `style` del tema.

#### A1 · `WorkOrderCard` bien maquetada — `TODO (A1 · Composición)`

- 📍 **Dónde:** `ui/components/WorkOrderCard.kt`
- 🎯 **Qué conseguir:** que la tarjeta se vea como en la captura 1 (apartado 1). Tres líneas, con
  16 dp de margen interior:
  1. la **matrícula**, con estilo `titleMedium`;
  2. el **modelo**, con estilo `bodyMedium`;
  3. **tarea · estado** (p. ej. *Cambiar aceite · Pendiente*), con estilo `bodySmall`. Los textos
     salen de `strings.xml`, no del nombre del enum ni del `Boolean`.

  La firma **no cambia**.
- ✅ **Cómo sabes que está bien:** la *preview* de `WorkOrderCard` y la lista de la app se ven
  como en la captura.
- ➡️ **Siguiente:** C1 (fase 1).
- 🆘 **Si no te sale:** deshaz los cambios hasta que compile y ⏭ ve a **C1**. Nada depende de A1.

### Fase 1 · MVP: la navegación

Cada pantalla tiene una **clave**. Hay una **pila** (*back stack*) de claves, y la pantalla que se
ve es la de arriba. Navegar es **añadir** una clave a la pila; volver es **quitar** la última.

#### C1 · Las claves — `TODO (C1 · Navegación)`

- 📍 **Dónde:** `navigation/Keys.kt`
- 🎯 **Qué conseguir:** las dos claves, `HomeScreenKey` (lista) y `DetalScreenKey` (detalle).
- ✅ **Cómo sabes que está bien:** compila.
- ➡️ **Siguiente:** C2.
- 🆘 **Si no te sale:** ⛔ sin claves no hay navegación, así que **el bloque C se acaba aquí**.
  Deja el proyecto compilando y ⏭ ve a **B1** (fase 2).

#### C2 · El back stack — `TODO (C2 · Navegación)`

- 📍 **Dónde:** `BoscautoApp.kt`
- 🎯 **Qué conseguir:** crear la pila de navegación, que empieza en la lista.
- ✅ **Cómo sabes que está bien:** compila. Todavía no verás nada nuevo, es normal.
- ➡️ **Siguiente:** C3.
- 🆘 **Si no te sale:** ⛔ C3 y C4 usan la pila, así que **el bloque C se acaba aquí**. Deja el
  proyecto compilando y ⏭ ve a **B1** (fase 2).

#### C3 · `NavDisplay` — `TODO (C3 · Navegación)`

- 📍 **Dónde:** `BoscautoApp.kt`
- 🎯 **Qué conseguir:** que el contenido del `Scaffold` sea un `NavDisplay` con una entrada por
  clave. Primera versión, **sin ViewModel**:
  - guarda con `remember` el id de la orden pulsada;
  - **Lista:** al pulsar una orden, guarda su id y navega al detalle;
  - **Detalle:** muestra la orden de ese id, con `WorkOrderRepository.getWorkOrder(id)`.
- 🔀 **Si has seguido otro orden:**
  - ¿Ya tienes B3? No hace falta el `remember`: al pulsar, avisa al ViewModel, y el detalle usa la
    orden del `uiState`.
  - ¿Ya tienes A3? El detalle necesita el evento: de momento pásale `onToggleDone = { }`.
  - ¿Ya tienes A4? La lista necesita el filtro que subiste a `BoscautoApp`. Déjalo **fuera** de la
    `entry`, junto al back stack.
- ✅ **Cómo sabes que está bien:**
  - Pulsas una orden → ves **su** detalle (comprueba la matrícula).
  - Pulsas *atrás* (el del sistema) → vuelves a la lista.
  - Marcar la tarea todavía no llega a la lista, y si rotas estando en el detalle puede salir la
    orden de error (id `-1`). Es normal en esta versión: se arregla en B3.
- ➡️ **Siguiente:** C4.
- 🆘 **Si no te sale:** deshaz los cambios del `NavDisplay` hasta que compile y ⏭ haz igualmente
  **C4**. Sin navegación solo podrás ver el título de la lista, pero la barra se puede hacer.

#### C4 · `TopAppBar` — `TODO (C4 · Navegación)`

- 📍 **Dónde:** `BoscautoApp.kt`
- 🎯 **Qué conseguir:** una barra superior que:
  - muestre *Órdenes de trabajo* en la lista y *Detalle de la orden* en el detalle (los textos ya
    están en `strings.xml`);
  - muestre el `BackButton` **solo** cuando haya algo debajo en la pila, y que al pulsarlo vuelva.
- ✅ **Cómo sabes que está bien:** en la lista no hay flecha y en el detalle sí. La flecha te
  devuelve a la lista.
- ➡️ **Siguiente:** B1 (fase 2).
- 🆘 **Si no te sale:** deshaz los cambios hasta que compile y ⏭ ve a **B1**.

> 🎉 Si has llegado hasta aquí con C3 funcionando, **ya tienes un MVP**: la app compila, navega y
> se puede usar. Desde aquí, todo suma.

### Fase 2 · El ViewModel

El estado de la app sale de la UI y pasa a un **ViewModel**, que sobrevive a la rotación. La UI
**lee** el estado (un `UiState` expuesto como `StateFlow`) y **avisa** de los eventos llamando a
funciones del ViewModel. Nunca cambia el estado directamente.

#### B1 · El estado de la UI — `TODO (B1 · MVVM)`

- 📍 **Dónde:** `ui/BoscautoUiState.kt` (está vacío: lo escribes tú desde cero)
- 🎯 **Qué conseguir:** una `data class BoscautoUiState` con todo lo que cambia mientras se usa la
  app: las órdenes, si el filtro está activo y qué orden se ha seleccionado.
- ✅ **Cómo sabes que está bien:** compila, y `BoscautoUiState()` sin argumentos crea un estado
  inicial válido.
- ➡️ **Siguiente:** B2.
- 🆘 **Si no te sale:** ⛔ sin `UiState` no hay ViewModel, así que **el bloque B se acaba aquí**.
  Deja el proyecto compilando y ⏭ ve a **A2** (fase 3).

#### B2 · El ViewModel — `TODO (B2 · MVVM)`

- 📍 **Dónde:** `ui/BoscautoViewModel.kt`
- 🎯 **Qué conseguir:** un ViewModel que:
  - guarde el `BoscautoUiState` (empezando con las órdenes del repositorio) y lo exponga como
    `StateFlow` **de solo lectura**;
  - tenga **una función por cada evento** de la UI:
    1. cambiar el filtro *Solo pendientes* (recibe el valor nuevo),
    2. seleccionar una orden (recibe su id),
    3. marcar o desmarcar como hecha la tarea de la orden seleccionada.
- ✅ **Cómo sabes que está bien:** compila. Todavía no se usa: lo conectas en B3 (fase 4).
- ➡️ **Siguiente:** A2 (fase 3).
- 🆘 **Si no te sale:** ⛔ **el bloque B se acaba aquí**. Deja el proyecto compilando (aunque el
  ViewModel quede a medias) y ⏭ ve a **A2**.

### Fase 3 · Estado

Un componente **stateless** no guarda nada: recibe **el valor** por parámetro y avisa con **un
evento** (una lambda) cuando el usuario hace algo. Quién guarda el estado lo decide el que lo
llama. `WorkOrderCard` ya es stateless (recibe la orden y `onClick`): míralo como ejemplo.

#### A2 · `TaskRow` stateless — `TODO (A2 · Estado)`

- 📍 **Dónde:** `ui/components/TaskRow.kt`
- 🎯 **Qué conseguir:** que `TaskRow` deje de guardar su propio `done`. Recibirá el valor y el
  evento por parámetro.
- ⚠️ **Ojo:** al cambiar la firma, `WorkOrderDetailScreen.kt` **deja de compilar**. Es lo esperado:
  lo arreglas en A3.
- ➡️ **Siguiente:** ve directamente a A3.
- 🆘 **Si no te sale:** deshaz los cambios hasta que compile y ⏭ salta a **A4**. A3 depende de
  este.

#### A3 · `WorkOrderDetailScreen` pasa el evento hacia arriba — `TODO (A3 · Estado)`

- 📍 **Dónde:** `ui/screens/WorkOrderDetailScreen.kt` y, si ya tienes C3, `BoscautoApp.kt`
- 🎯 **Qué conseguir:** que la pantalla le dé a `TaskRow` el valor (`done` de la orden) y que el
  evento lo reciba ella por parámetro y lo suba hacia arriba. Ella tampoco guarda estado.
- ⚠️ **Ojo:** si ya tienes el `NavDisplay` (C3), ahora es `BoscautoApp` el que deja de compilar.
  De momento pásale al detalle `onToggleDone = { }` (paso 4 del TODO). En B3 lo conectas al
  ViewModel.
- ✅ **Cómo sabes que está bien:** el proyecto vuelve a compilar y las *previews* de `TaskRow` y de
  `WorkOrderDetailScreen` se ven.
- ➡️ **Siguiente:** A4.
- 🆘 **Si no te sale:** deshaz los cambios de A2 y A3 hasta que compile y ⏭ salta a **A4**.

#### A4 · `WorkOrderListScreen` stateless — `TODO (A4 · Estado)`

- 📍 **Dónde:** `ui/screens/WorkOrderListScreen.kt` y, al final, `BoscautoApp.kt`
- 🎯 **Qué conseguir:** que la pantalla reciba el estado del filtro y su evento por parámetro, y que
  pinte la lista que le llega sin filtrarla ella. El estado y el filtrado pasan de momento a
  `BoscautoApp` (paso 6 del TODO).
- ⚠️ **Ojo:** si ya tienes el `NavDisplay` (C3), pon el `remember` del filtro **arriba**, junto al
  back stack, y **no dentro** de la `entry` de la lista: al ir al detalle se perdería.
- ✅ **Cómo sabes que está bien:** compila, y el chip *Solo pendientes* filtra igual que antes.
  Al rotar todavía se pierde. Es normal: se arregla en B3.
- ➡️ **Siguiente:** B3 (fase 4).
- 🆘 **Si no te sale:** deshaz los cambios hasta que compile y ⏭ ve a **B3**. Conectarás solo la
  lista de órdenes, porque el filtro se quedará dentro de la pantalla.

### Fase 4 · Conectar

#### B3 · Conectar el ViewModel — `TODO (B3 · MVVM)`

- 📍 **Dónde:** `BoscautoApp.kt`
- 🎯 **Qué conseguir:** que `BoscautoApp` obtenga el ViewModel, lea el `uiState` y conecte todo lo
  que tengas:
  - **Lista:** las órdenes filtradas, el estado del filtro y su evento.
  - **Al pulsar una orden:** se selecciona en el ViewModel y se navega al detalle.
  - **Detalle:** la orden seleccionada y el evento de marcar la tarea.

  Al acabar no queda ningún `remember` de estado en `BoscautoApp`; solo el back stack.
- 🔀 **Si has seguido otro orden:** ¿aún no tienes el `NavDisplay`? Conecta solo la lista. El clic
  y el detalle los conectarás en C3.
- ✅ **Cómo sabes que está bien:**
  - Activas *Solo pendientes* y **rotas la pantalla** → el filtro sigue activo.
  - Marcas la tarea y vuelves → en la lista aparece **Terminada** (o `true`, si te saltaste A1).
  - Con *Solo pendientes* activo, entras y sales del detalle → el filtro sigue activo.
  - Rotas estando en el detalle → sigue la misma orden.
- ➡️ **Siguiente:** ¡ya está! Ve a **Antes de entregar** (apartado 8).
- 🆘 **Si no te sale:** deshaz los cambios de `BoscautoApp.kt` hasta que compile (la versión de C3
  sin ViewModel sigue valiendo) y ve a **Antes de entregar**.

## 8. Antes de entregar ✅

- [ ] El proyecto **compila** y la app arranca. Si no, la nota es 0 (apartado 2).
- [ ] Las tarjetas de la lista se ven como en la captura: tres líneas, con textos en castellano.
- [ ] `TaskRow`, `WorkOrderDetailScreen` y `WorkOrderListScreen` no tienen ningún `remember`
      para el estado. Reciben valores y eventos por parámetro.
- [ ] Las *previews* compilan con las firmas nuevas.
- [ ] El filtro sobrevive a la rotación y a ir y volver del detalle.
- [ ] El detalle muestra la orden pulsada, y marcar la tarea se ve reflejado en la lista.
- [ ] La flecha de volver solo aparece en el detalle.
- [ ] Has borrado los comentarios `TODO` de lo que has terminado (opcional, pero se agradece).
