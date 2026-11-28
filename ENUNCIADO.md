# Examen · Boscauto 🔧

## ⚠️ ANTES DE EMPEZAR, LEE ESTO

Tómate **10 minutos** para leer este documento entero y para probar la app antes de escribir código.
No es tiempo perdido.

**Este enunciado es tu brújula.** El examen es una secuencia de ejercicios cortos. En todo momento
tienes que saber en qué ejercicio estás. Cada ejercicio te dice:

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
- **El "cómo" está en el código.** Cada ejercicio tiene un comentario `TODO` con pistas paso a paso.
  Para verlos todos: **View → Tool Windows → TODO**.
- **No hace falta tocar** `model/`, `data/`, `ui/theme/` ni `WorkOrderCard`.

---

## 1. La aplicación

Boscauto es la app que lleva en la PDA el técnico de un taller. Por la mañana tiene una lista de
**órdenes de trabajo**: cada orden es un coche y **una** tarea que hay que hacerle (cambiar
aceite, cambiar ruedas…). Cuando termina la tarea, la marca como **terminada**. Mientras no lo
haga, la orden sigue **pendiente**.

Cuando termines el examen, la app tendrá dos pantallas:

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
| **A · Estado** | Convertir componentes *stateful* en *stateless* (*state hoisting*) | 1, 2, 3 |
| **B · MVVM** | Sacar el estado a un `UiState` + `ViewModel` con `StateFlow` | 4, 5, 6 |
| **C · Navegación** | Navegar lista → detalle con Navigation 3 y una `TopAppBar` | 7, 8, 9, 10 |

### Mapa de dependencias

Una flecha `X ──► Y` quiere decir que para hacer **Y** necesitas **X** hecho. Los tres bloques
empiezan por separado. Aunque un bloque se te atasque, **siempre puedes empezar el siguiente**.

```
A · Estado         1 ──► 2         3
B · MVVM           4 ──► 5 ──► 6
C · Navegación     7 ──► 8 ──► 9 ──► 10
```

El ejercicio 9 usa cosas de los bloques A y B. Si no los tienes, el ejercicio 9 trae un
**plan B** para que puedas seguir.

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
├── BoscautoApp.kt                 ✏️ Ej. 3 (temporal), 6, 8, 9, 10
├── MainActivity.kt                   (no se toca)
├── data/WorkOrderRepository.kt       (no se toca) los datos
├── model/                            (no se toca) WorkOrder, Vehicle, TaskType
├── navigation/Keys.kt             ✏️ Ej. 7
└── ui/
    ├── BoscautoUiState.kt         ✏️ Ej. 4
    ├── BoscautoViewModel.kt       ✏️ Ej. 5
    ├── components/
    │   ├── TaskRow.kt             ✏️ Ej. 1
    │   ├── WorkOrderCard.kt          (no se toca) 👀 ejemplo de componente stateless
    │   └── BackButton.kt             (no se toca) lo usarás en el Ej. 10
    └── screens/
        ├── WorkOrderDetailScreen.kt  ✏️ Ej. 2
        └── WorkOrderListScreen.kt    ✏️ Ej. 3
```

## 5. Prueba la app antes de tocar nada

Ejecútala y fíjate en lo siguiente (vas a arreglar estos fallos):

1. Pulsa *Solo pendientes*: la lista se filtra. **Ahora rota la pantalla**: el filtro se ha perdido. ❌
2. Pulsa una orden: **no pasa nada**. Todavía no hay navegación. ❌
3. Abre `WorkOrderDetailScreen.kt` y mira la *preview*. Ahí está la pantalla de detalle, pero no se
   puede llegar a ella desde la app. ❌

---

## 6. Ejercicios

> En cada ejercicio, **lee el `TODO` del archivo entero antes de escribir**. Los pasos vienen
> numerados.

### Bloque A · Estado (*state hoisting*)

La idea del bloque: un componente **stateless** no guarda nada. Recibe **el valor** por parámetro
y avisa con **un evento** (una lambda) cuando el usuario hace algo. Quién guarda el estado lo
decide el que lo llama. `WorkOrderCard` ya está hecho así: míralo como ejemplo.

#### Ejercicio 1 · `TaskRow` stateless — `TODO (Estado · 1)`

- 📍 **Dónde:** `ui/components/TaskRow.kt`
- 🎯 **Qué conseguir:** que `TaskRow` deje de guardar su propio `done`. Recibirá el valor y el
  evento por parámetro.
- ⚠️ **Ojo:** al cambiar la firma, `WorkOrderDetailScreen.kt` **deja de compilar**. Es lo esperado:
  lo arreglas en el ejercicio 2.
- ➡️ **Siguiente:** ve directamente al ejercicio 2.
- 🆘 **Si no te sale:** deshaz los cambios hasta que compile y ⏭ salta al **ejercicio 3**. El 2
  depende de este.

#### Ejercicio 2 · `WorkOrderDetailScreen` pasa el evento hacia arriba — `TODO (Estado · 2)`

- 📍 **Dónde:** `ui/screens/WorkOrderDetailScreen.kt`
- 🎯 **Qué conseguir:** que la pantalla le dé a `TaskRow` el valor (`done` de la orden) y que el
  evento lo reciba ella por parámetro y lo suba hacia arriba. Ella tampoco guarda estado.
- ✅ **Cómo sabes que está bien:** el proyecto vuelve a compilar y las *previews* de `TaskRow` y de
  `WorkOrderDetailScreen` se ven.
- ➡️ **Siguiente:** ejercicio 3.
- 🆘 **Si no te sale:** deshaz los cambios de los ejercicios 1 y 2 hasta que compile y ⏭ salta al
  **ejercicio 3**.

#### Ejercicio 3 · `WorkOrderListScreen` stateless — `TODO (Estado · 3)`

- 📍 **Dónde:** `ui/screens/WorkOrderListScreen.kt` y, al final, `BoscautoApp.kt`
- 🎯 **Qué conseguir:** que la pantalla reciba el estado del filtro y su evento por parámetro, y que
  pinte la lista que le llega sin filtrarla ella. El estado y el filtrado pasan de momento a
  `BoscautoApp` (paso 6 del TODO).
- ✅ **Cómo sabes que está bien:** compila, y el chip *Solo pendientes* filtra igual que antes.
  Al rotar todavía se pierde. Es normal, se arregla en el bloque B.
- ➡️ **Siguiente:** bloque B, ejercicio 4.
- 🆘 **Si no te sale:** deshaz los cambios hasta que compile y ⏭ salta al **ejercicio 4**. En el
  ejercicio 6 conectarás solo la lista de órdenes, porque el filtro se quedará dentro de la
  pantalla.

### Bloque B · MVVM

La idea del bloque: el estado de la app sale de la UI y pasa a un **ViewModel**, que sobrevive a
la rotación. La UI **lee** el estado (un `UiState` expuesto como `StateFlow`) y **avisa** de los
eventos llamando a funciones del ViewModel. Nunca cambia el estado directamente.

#### Ejercicio 4 · El estado de la UI — `TODO (MVVM · 1)`

- 📍 **Dónde:** `ui/BoscautoUiState.kt` (está vacío: lo escribes tú desde cero)
- 🎯 **Qué conseguir:** una `data class BoscautoUiState` con todo lo que cambia mientras se usa la
  app: las órdenes, si el filtro está activo y qué orden se ha seleccionado.
- ✅ **Cómo sabes que está bien:** compila, y `BoscautoUiState()` sin argumentos crea un estado
  inicial válido.
- ➡️ **Siguiente:** ejercicio 5.
- 🆘 **Si no te sale:** ⛔ sin `UiState` no hay ViewModel, así que **el bloque B se acaba aquí**.
  Deja el proyecto compilando y ⏭ salta al **ejercicio 7** (bloque C).

#### Ejercicio 5 · El ViewModel — `TODO (MVVM · 2)`

- 📍 **Dónde:** `ui/BoscautoViewModel.kt`
- 🎯 **Qué conseguir:** un ViewModel que:
  - guarde el `BoscautoUiState` (empezando con las órdenes del repositorio) y lo exponga como
    `StateFlow` **de solo lectura**;
  - tenga **una función por cada evento** de la UI:
    1. cambiar el filtro *Solo pendientes* (recibe el valor nuevo),
    2. seleccionar una orden (recibe su id),
    3. marcar o desmarcar como hecha la tarea de la orden seleccionada.
- ✅ **Cómo sabes que está bien:** compila. Todavía no se usa, eso es el ejercicio 6.
- ➡️ **Siguiente:** ejercicio 6.
- 🆘 **Si no te sale:** ⛔ **el bloque B se acaba aquí**. Deja el proyecto compilando (aunque el
  ViewModel quede a medias) y ⏭ salta al **ejercicio 7**.

#### Ejercicio 6 · Conectar el ViewModel — `TODO (MVVM · 3)`

- 📍 **Dónde:** `BoscautoApp.kt`
- 🎯 **Qué conseguir:** que `BoscautoApp` deje de crear estado con `remember`. Obtiene el
  ViewModel, lee el `uiState` y conecta la lista: órdenes filtradas, estado del filtro y su evento.
- ✅ **Cómo sabes que está bien:** activa *Solo pendientes* y **rota la pantalla**: el filtro sigue
  activo.
- ➡️ **Siguiente:** bloque C, ejercicio 7.
- 🆘 **Si no te sale:** deshaz los cambios de `BoscautoApp.kt` hasta que compile y ⏭ salta al
  **ejercicio 7**.

### Bloque C · Navegación (Navigation 3)

La idea del bloque: cada pantalla tiene una **clave**. Hay una **pila** (*back stack*) de claves,
y la pantalla que se ve es la de arriba. Navegar es **añadir** una clave a la pila; volver es
**quitar** la última.

#### Ejercicio 7 · Las claves — `TODO (Navegación · 1)`

- 📍 **Dónde:** `navigation/Keys.kt`
- 🎯 **Qué conseguir:** las dos claves, `HomeScreenKey` (lista) y `DetalScreenKey` (detalle).
- ✅ **Cómo sabes que está bien:** compila.
- ➡️ **Siguiente:** ejercicio 8.
- 🆘 **Si no te sale:** ⛔ sin claves no hay navegación, así que **el bloque C se acaba aquí**.
  Deja el proyecto compilando y ve a **Antes de entregar** (apartado 7). Si te queda tiempo, repasa
  los ejercicios que saltaste.

#### Ejercicio 8 · El back stack — `TODO (Navegación · 2)`

- 📍 **Dónde:** `BoscautoApp.kt`
- 🎯 **Qué conseguir:** crear la pila de navegación, que empieza en la lista.
- ✅ **Cómo sabes que está bien:** compila. Todavía no verás nada nuevo, es normal.
- ➡️ **Siguiente:** ejercicio 9.
- 🆘 **Si no te sale:** ⛔ los ejercicios 9 y 10 usan la pila, así que **el bloque C se acaba
  aquí**. Deja el proyecto compilando y ve a **Antes de entregar** (apartado 7).

#### Ejercicio 9 · `NavDisplay` — `TODO (Navegación · 3)`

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
  - **¿No hiciste el ejercicio 2?** Llama a `WorkOrderDetailScreen` solo con la orden, sin el evento.
- ✅ **Cómo sabes que está bien:**
  - Pulsas una orden → ves **su** detalle (comprueba la matrícula).
  - Marcas la tarea y vuelves con el botón *atrás* del sistema → en la lista aparece
    **Terminada**. *(Necesita los bloques A y B.)*
  - Con *Solo pendientes* activo, entras y sales del detalle → el filtro sigue activo.
    *(Necesita los ejercicios 3 y 6.)*
- ➡️ **Siguiente:** ejercicio 10.
- 🆘 **Si no te sale:** deshaz los cambios del `NavDisplay` hasta que compile y ⏭ haz igualmente el
  **ejercicio 10**. Sin navegación solo podrás ver el título de la lista, pero la barra se puede
  hacer.

#### Ejercicio 10 · `TopAppBar` — `TODO (Navegación · 4)`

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
- [ ] `TaskRow`, `WorkOrderDetailScreen` y `WorkOrderListScreen` no tienen ningún `remember`
      para el estado. Reciben valores y eventos por parámetro.
- [ ] Las *previews* compilan con las firmas nuevas.
- [ ] El filtro sobrevive a la rotación y a ir y volver del detalle.
- [ ] El detalle muestra la orden pulsada, y marcar la tarea se ve reflejado en la lista.
- [ ] La flecha de volver solo aparece en el detalle.
- [ ] Has borrado los comentarios `TODO` de lo que has terminado (opcional, pero se agradece).
