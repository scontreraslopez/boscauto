# Examen · Boscauto 🔧

## ⚠️ ANTES DE EMPEZAR, LEE ESTO

Tómate **10 minutos** para leer este documento entero y para probar la app antes de escribir código.
No es tiempo perdido.

**Este enunciado es tu brújula.** El examen es una secuencia de ejercicios cortos, agrupados en
tres bloques (**A**, **B** y **C**). Cada ejercicio tiene un identificador (**A1**, **A2**… **C4**)
y en el código hay un `TODO` con ese mismo identificador. En todo momento tienes que saber en qué
ejercicio estás. Cada ejercicio te dice:

- 📍 **Dónde**: qué archivo abrir.
- 🎯 **Qué conseguir**: el objetivo, sin la solución.
- ✅ **Cómo sabes que está bien**: qué comprobar.
- ➡️ **Siguiente**: a dónde ir después.
- 🆘 **Si no te sale**: ⏭ a qué ejercicio puedes saltar, o ⛔ si ese bloque se acaba ahí.

Reglas del juego:

- **Haz los ejercicios en orden.** Si sabes hacer el ejercicio, hazlo. Si no, mira su 🆘.
- **Al terminar cada ejercicio la app debe compilar.** Si un ejercicio rompe la compilación a
  propósito, el enunciado te avisa y te dice en qué ejercicio se arregla.
- **Antes de saltar, deja el proyecto compilando.** Deshaz con `Ctrl+Z` o, en el archivo,
  clic derecho → **Local History → Show History** y vuelve a una versión anterior.
- **El "cómo" está en el código.** Cada ejercicio tiene un comentario `TODO (A1 · …)` con pistas
  paso a paso. Para verlos todos: **View → Tool Windows → TODO**.
- **No hace falta tocar** `model/`, `data/`, `ui/theme/` ni `BackButton`.

---

## 1. La aplicación

Boscauto es la app que lleva en la PDA el técnico de un taller. Por la mañana tiene una lista de
**órdenes de trabajo**: cada orden es un coche y **una** tarea que hay que hacerle (cambiar
aceite, cambiar ruedas…). Cuando termina la tarea, la marca como **terminada**. Mientras no lo
haga, la orden sigue **pendiente**.

Cuando termines el examen, la app tendrá dos pantallas (en el `README.md` tienes **capturas** de
la app terminada):

```
┌──────────────────────────────┐        ┌──────────────────────────────┐
│ Órdenes de trabajo           │        │ ←  Detalle de la orden       │
├──────────────────────────────┤        ├──────────────────────────────┤
│ [ Solo pendientes ]          │        │ Orden 3                      │
│ ┌──────────────────────────┐ │ pulsar │ 9012 JKL                     │
│ │ 1234 BCD                 │ │ ─────► │ Toyota Yaris                 │
│ │ Seat León                │ │        │                              │
│ │ Cambiar aceite·Pendiente │ │ ◄───── │ 🛞 Revisar frenos        ☐   │
│ └──────────────────────────┘ │ volver │                              │
│ ┌──────────────────────────┐ │        │                              │
│ │ ...                      │ │        │                              │
└──────────────────────────────┘        └──────────────────────────────┘
       WorkOrderListScreen                   WorkOrderDetailScreen
```

- **Lista**: todas las órdenes. El chip *Solo pendientes* oculta las terminadas.
- **Detalle**: la orden que has pulsado. Al tocar la fila de la tarea se marca o se desmarca como
  hecha, y **ese cambio se ve en la lista** al volver.
- **Barra superior**: el título cambia según la pantalla. La flecha de volver solo aparece en el
  detalle.

### Qué se evalúa

| Bloque | Qué demuestra | Ejercicios |
|---|---|---|
| **A · Composición y estado** | Maquetar un componente con `Column` y `Text`, y convertir componentes *stateful* en *stateless* (*state hoisting*) | A1, A2, A3, A4 |
| **B · MVVM** | Sacar el estado a un `UiState` + `ViewModel` con `StateFlow` | B1, B2, B3 |
| **C · Navegación** | Navegar lista → detalle con Navigation 3 y una `TopAppBar` | C1, C2, C3, C4 |

### Cómo se corrige

**Reglas generales**

1. ⛔ **Si el proyecto no compila, o la app se cierra al arrancar, la nota es 0.** Se corrige tal
   cual lo entregas: no se arregla nada al corregir.
2. **Solo puntúa lo que funciona.** Un nivel se consigue cuando su ✅ de este enunciado se cumple en
   la app (o en la *preview*). El código comentado o que no se ejecuta no cuenta.
3. **Los niveles se acumulan.** Para tener un nivel tienes que cumplir también los anteriores. Cuenta
   el nivel más alto al que llegas, no se suman niveles sueltos.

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

**Bloque B · MVVM (3,5 puntos)**

| Nivel | Qué hace falta | Nota |
|---|---|---|
| 0 | No hay `UiState`, o el ViewModel no se puede usar | 0 |
| 1 | B1: `data class` con `val` y valores por defecto; `BoscautoUiState()` es válido | 0,5 |
| 2 | B2: `MutableStateFlow` privado, `StateFlow` público y eventos con `update { it.copy(...) }` | 1,5 |
| 3 | **B3: conectado, y el filtro sobrevive a la rotación** | 3 |
| 4 | Los tres eventos funcionan bien (el *toggle* sin modificar la lista original) y no queda estado en `BoscautoApp` | 3,5 |

**Bloque C · Navegación (3,5 puntos)**

| Nivel | Qué hace falta | Nota |
|---|---|---|
| 0 | No hay claves | 0 |
| 1 | C1 + C2: claves `@Serializable` que son `NavKey`, y back stack creado | 0,5 |
| 2 | **C3: al pulsar una orden se ve su detalle, y *atrás* vuelve a la lista** (con el plan B también vale) | 2 |
| 3 | C4: el título cambia según la pantalla, y la flecha solo sale en el detalle y vuelve | 3 |
| 4 | Todo integrado: el recorrido de las capturas del README funciona entero (la tarea marcada se ve en la lista y el filtro se mantiene al volver) | 3,5 |

### Mapa de dependencias

Una flecha `X ──► Y` quiere decir que para hacer **Y** necesitas **X** hecho. Los tres bloques
empiezan por separado. Aunque un bloque se te atasque, **siempre puedes empezar el siguiente**.

```
A · Composición y estado   A1      A2 ──► A3      A4
B · MVVM                   B1 ──► B2 ──► B3
C · Navegación             C1 ──► C2 ──► C3 ──► C4
```

El ejercicio C3 usa cosas de los bloques A y B. Si no los tienes, C3 trae un **plan B** para que
puedas seguir.

---

## 2. Modelo de datos

El modelo ya está hecho (`model/`) y **no tienes que cambiarlo**. Es plano: una orden tiene un
vehículo y una tarea, sin listas dentro.

```
WorkOrder ──────► Vehicle
  id: Int            plate: String    (matrícula, "1234 BCD")
  vehicle            model: String    ("Seat León")
  taskType ───► TaskType (enum)
  done: Boolean      TIRE_CHANGE · OIL_CHANGE · AIR_REFILL · BRAKE_CHECK
```

| Clase | Para qué sirve |
|---|---|
| `WorkOrder` | Una orden de trabajo. `done = false` → pendiente; `done = true` → terminada. |
| `Vehicle` | El coche de la orden: matrícula y modelo. |
| `TaskType` | Los 4 tipos de tarea. Cada uno guarda el id de su texto (`labelRes`) y de su icono (`iconRes`). |

Las tres son `data class` (o `enum`) con todas sus propiedades `val`: **no se modifican**. Para
"cambiar" una orden se crea una copia con `copy(...)`.

## 3. De dónde salen los datos

De `data/WorkOrderRepository`. Es un `object`, así que lo usas directamente, sin crearlo:

| Función | Devuelve |
|---|---|
| `WorkOrderRepository.getWorkOrders()` | La lista con las **8 órdenes** de ejemplo (3 ya terminadas). |
| `WorkOrderRepository.getWorkOrder(id)` | La orden con ese id. Si no existe, **no devuelve `null`**: devuelve `WorkOrderRepository.ERROR_WORK_ORDER` (id `-1`). |

Los datos están en memoria: cada vez que arrancas la app vuelven a estar como al principio. Es
normal.

## 4. Mapa del proyecto

```
boscauto/
├── BoscautoApp.kt                 ✏️ A4 (temporal), B3, C2, C3, C4
├── MainActivity.kt                   (no se toca)
├── data/WorkOrderRepository.kt       (no se toca) los datos
├── model/                            (no se toca) WorkOrder, Vehicle, TaskType
├── navigation/Keys.kt             ✏️ C1
└── ui/
    ├── BoscautoUiState.kt         ✏️ B1
    ├── BoscautoViewModel.kt       ✏️ B2
    ├── components/
    │   ├── WorkOrderCard.kt       ✏️ A1  👀 y además, ejemplo de componente stateless
    │   ├── TaskRow.kt             ✏️ A2
    │   └── BackButton.kt             (no se toca) lo usarás en C4
    └── screens/
        ├── WorkOrderDetailScreen.kt  ✏️ A3
        └── WorkOrderListScreen.kt    ✏️ A4
```

## 5. Prueba la app antes de tocar nada

Ejecútala y fíjate en lo siguiente (vas a arreglar estos fallos):

1. Mira las tarjetas de la lista: todo sale en una línea, pegado al borde, y pone cosas como
   `OIL_CHANGE false`. ❌
2. Pulsa *Solo pendientes*: la lista se filtra. **Ahora rota la pantalla**: el filtro se ha perdido. ❌
3. Pulsa una orden: **no pasa nada**. Todavía no hay navegación. ❌
4. Abre `WorkOrderDetailScreen.kt` y mira la *preview*. Ahí está la pantalla de detalle, pero no se
   puede llegar a ella desde la app. ❌

---

## 6. Ejercicios

> En cada ejercicio, **lee el `TODO` del archivo entero antes de escribir**. Los pasos vienen
> numerados.

### Bloque A · Composición y estado

La idea del bloque: un componente se **compone** de otros más pequeños (`Column`, `Row`, `Text`…)
y se ajusta con `Modifier` y con el `style` del tema. Además, un componente **stateless** no
guarda nada: recibe **el valor** por parámetro y avisa con **un evento** (una lambda) cuando el
usuario hace algo. Quién guarda el estado lo decide el que lo llama. `WorkOrderCard` ya es
stateless (recibe la orden y `onClick`): míralo como ejemplo.

#### A1 · `WorkOrderCard` bien maquetada — `TODO (A1 · Composición)`

- 📍 **Dónde:** `ui/components/WorkOrderCard.kt`
- 🎯 **Qué conseguir:** que la tarjeta se vea como en la captura 1 del README. Tres líneas, con
  16 dp de margen interior:
  1. la **matrícula**, con estilo `titleMedium`;
  2. el **modelo**, con estilo `bodyMedium`;
  3. **tarea · estado** (p. ej. *Cambiar aceite · Pendiente*), con estilo `bodySmall`. Los textos
     salen de `strings.xml`, no del nombre del enum ni del `Boolean`.

  La firma **no cambia**.
- ✅ **Cómo sabes que está bien:** la *preview* de `WorkOrderCard` y la lista de la app se ven
  como en la captura.
- ➡️ **Siguiente:** A2.
- 🆘 **Si no te sale:** deshaz los cambios hasta que compile y ⏭ ve a **A2**. No depende de este.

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

- 📍 **Dónde:** `ui/screens/WorkOrderDetailScreen.kt`
- 🎯 **Qué conseguir:** que la pantalla le dé a `TaskRow` el valor (`done` de la orden) y que el
  evento lo reciba ella por parámetro y lo suba hacia arriba. Ella tampoco guarda estado.
- ✅ **Cómo sabes que está bien:** el proyecto vuelve a compilar y las *previews* de `TaskRow` y de
  `WorkOrderDetailScreen` se ven.
- ➡️ **Siguiente:** A4.
- 🆘 **Si no te sale:** deshaz los cambios de A2 y A3 hasta que compile y ⏭ salta a **A4**.

#### A4 · `WorkOrderListScreen` stateless — `TODO (A4 · Estado)`

- 📍 **Dónde:** `ui/screens/WorkOrderListScreen.kt` y, al final, `BoscautoApp.kt`
- 🎯 **Qué conseguir:** que la pantalla reciba el estado del filtro y su evento por parámetro, y que
  pinte la lista que le llega sin filtrarla ella. El estado y el filtrado pasan de momento a
  `BoscautoApp` (paso 6 del TODO).
- ✅ **Cómo sabes que está bien:** compila, y el chip *Solo pendientes* filtra igual que antes.
  Al rotar todavía se pierde. Es normal, se arregla en el bloque B.
- ➡️ **Siguiente:** bloque B, B1.
- 🆘 **Si no te sale:** deshaz los cambios hasta que compile y ⏭ salta a **B1**. En B3 conectarás
  solo la lista de órdenes, porque el filtro se quedará dentro de la pantalla.

### Bloque B · MVVM

La idea del bloque: el estado de la app sale de la UI y pasa a un **ViewModel**, que sobrevive a
la rotación. La UI **lee** el estado (un `UiState` expuesto como `StateFlow`) y **avisa** de los
eventos llamando a funciones del ViewModel. Nunca cambia el estado directamente.

#### B1 · El estado de la UI — `TODO (B1 · MVVM)`

- 📍 **Dónde:** `ui/BoscautoUiState.kt` (está vacío: lo escribes tú desde cero)
- 🎯 **Qué conseguir:** una `data class BoscautoUiState` con todo lo que cambia mientras se usa la
  app: las órdenes, si el filtro está activo y qué orden se ha seleccionado.
- ✅ **Cómo sabes que está bien:** compila, y `BoscautoUiState()` sin argumentos crea un estado
  inicial válido.
- ➡️ **Siguiente:** B2.
- 🆘 **Si no te sale:** ⛔ sin `UiState` no hay ViewModel, así que **el bloque B se acaba aquí**.
  Deja el proyecto compilando y ⏭ salta a **C1**.

#### B2 · El ViewModel — `TODO (B2 · MVVM)`

- 📍 **Dónde:** `ui/BoscautoViewModel.kt`
- 🎯 **Qué conseguir:** un ViewModel que:
  - guarde el `BoscautoUiState` (empezando con las órdenes del repositorio) y lo exponga como
    `StateFlow` **de solo lectura**;
  - tenga **una función por cada evento** de la UI:
    1. cambiar el filtro *Solo pendientes* (recibe el valor nuevo),
    2. seleccionar una orden (recibe su id),
    3. marcar o desmarcar como hecha la tarea de la orden seleccionada.
- ✅ **Cómo sabes que está bien:** compila. Todavía no se usa, eso es B3.
- ➡️ **Siguiente:** B3.
- 🆘 **Si no te sale:** ⛔ **el bloque B se acaba aquí**. Deja el proyecto compilando (aunque el
  ViewModel quede a medias) y ⏭ salta a **C1**.

#### B3 · Conectar el ViewModel — `TODO (B3 · MVVM)`

- 📍 **Dónde:** `BoscautoApp.kt`
- 🎯 **Qué conseguir:** que `BoscautoApp` deje de crear estado con `remember`. Obtiene el
  ViewModel, lee el `uiState` y conecta la lista: órdenes filtradas, estado del filtro y su evento.
- ✅ **Cómo sabes que está bien:** activa *Solo pendientes* y **rota la pantalla**: el filtro sigue
  activo.
- ➡️ **Siguiente:** bloque C, C1.
- 🆘 **Si no te sale:** deshaz los cambios de `BoscautoApp.kt` hasta que compile y ⏭ salta a
  **C1**.

### Bloque C · Navegación (Navigation 3)

La idea del bloque: cada pantalla tiene una **clave**. Hay una **pila** (*back stack*) de claves,
y la pantalla que se ve es la de arriba. Navegar es **añadir** una clave a la pila; volver es
**quitar** la última.

#### C1 · Las claves — `TODO (C1 · Navegación)`

- 📍 **Dónde:** `navigation/Keys.kt`
- 🎯 **Qué conseguir:** las dos claves, `HomeScreenKey` (lista) y `DetalScreenKey` (detalle).
- ✅ **Cómo sabes que está bien:** compila.
- ➡️ **Siguiente:** C2.
- 🆘 **Si no te sale:** ⛔ sin claves no hay navegación, así que **el bloque C se acaba aquí**.
  Deja el proyecto compilando y ve a **Antes de entregar** (apartado 7). Si te queda tiempo, repasa
  los ejercicios que saltaste.

#### C2 · El back stack — `TODO (C2 · Navegación)`

- 📍 **Dónde:** `BoscautoApp.kt`
- 🎯 **Qué conseguir:** crear la pila de navegación, que empieza en la lista.
- ✅ **Cómo sabes que está bien:** compila. Todavía no verás nada nuevo, es normal.
- ➡️ **Siguiente:** C3.
- 🆘 **Si no te sale:** ⛔ C3 y C4 usan la pila, así que **el bloque C se acaba aquí**. Deja el
  proyecto compilando y ve a **Antes de entregar** (apartado 7).

#### C3 · `NavDisplay` — `TODO (C3 · Navegación)`

- 📍 **Dónde:** `BoscautoApp.kt`
- 🎯 **Qué conseguir:** que el contenido del `Scaffold` sea un `NavDisplay` con una entrada por
  clave:
  - **Lista:** al pulsar una orden, se selecciona en el ViewModel y se navega al detalle.
  - **Detalle:** muestra la orden seleccionada. Al tocar la tarea, se marca o se desmarca en el
    ViewModel.
- 🅱️ **Plan B** (si te faltan ejercicios de bloques anteriores):
  - **¿No tienes ViewModel?** Guarda el id de la orden pulsada con `remember` en `BoscautoApp` y
    búscala con `WorkOrderRepository.getWorkOrder(id)`. Marcar la tarea no hará nada, pero la
    navegación funcionará.
  - **¿No hiciste A3?** Llama a `WorkOrderDetailScreen` solo con la orden, sin el evento.
- ✅ **Cómo sabes que está bien:**
  - Pulsas una orden → ves **su** detalle (comprueba la matrícula).
  - Marcas la tarea y vuelves con el botón *atrás* del sistema → en la lista aparece
    **Terminada** (o `true`, si te saltaste A1). *(Necesita A2, A3 y el bloque B.)*
  - Con *Solo pendientes* activo, entras y sales del detalle → el filtro sigue activo.
    *(Necesita A4 y B3.)*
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
- ➡️ **Siguiente:** ¡ya está! Ve a **Antes de entregar** (apartado 7).
- 🆘 **Si no te sale:** deshaz los cambios hasta que compile y ve a **Antes de entregar**.

---

## 7. Antes de entregar ✅

- [ ] El proyecto **compila** y la app arranca.
- [ ] Las tarjetas de la lista se ven como en la captura: tres líneas, con textos en castellano.
- [ ] `TaskRow`, `WorkOrderDetailScreen` y `WorkOrderListScreen` no tienen ningún `remember`
      para el estado. Reciben valores y eventos por parámetro.
- [ ] Las *previews* compilan con las firmas nuevas.
- [ ] El filtro sobrevive a la rotación y a ir y volver del detalle.
- [ ] El detalle muestra la orden pulsada, y marcar la tarea se ve reflejado en la lista.
- [ ] La flecha de volver solo aparece en el detalle.
- [ ] Has borrado los comentarios `TODO` de lo que has terminado (opcional, pero se agradece).
