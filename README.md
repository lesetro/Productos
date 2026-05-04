# Trabajo Práctico — Productos (Android, MVVM)

Aplicación Android en **Java** que permite cargar y listar productos en memoria,
implementada con el patrón **MVVM**, **LiveData** y **RecyclerView con CardView**,
siguiendo el patrón del ejemplo de cátedra `EjemploInmueblesRecycleView`.

## Consigna

Aplicación con menú principal navegable y tres opciones:

- **Cargar**: formulario con código, descripción y precio. Valida que ningún
  campo esté vacío y que no se repitan códigos.
- **Listar**: muestra todos los productos cargados en un `RecyclerView`
  ordenados alfabéticamente por descripción.
- **Salir**: muestra un `AlertDialog` de confirmación y cierra la app.

Los productos se almacenan en un `ArrayList<Producto>` **público y estático**
en `MainActivity` (sin persistencia en archivo ni base de datos).



## Decisiones de diseño

**Un ViewModel por Activity.** Cada Activity tiene su propio ViewModel con el
prefijo de su nombre (`MainActivityViewModel`, `CargarActivityViewModel`,
`ListarActivityViewModel`). La Activity solo dibuja y dispara acciones; toda
la lógica vive en el ViewModel.

**Validaciones en el ViewModel.** La Activity solo lee los `EditText` y se los
pasa al ViewModel como `String`. El ViewModel decide si están vacíos, si el
código se repite y si el precio es numérico, y publica el resultado a través
de un `LiveData<String>` que la Activity observa.

**MutableLiveData con null + lazy init.** El campo arranca en `null` 
y se crea recién cuando alguien llama al getter por primera vez. 
Esto se complementa con el orden de operaciones
en la Activity: primero se hace `observe(...)` (que crea el LiveData), y
después se llama al método de carga (que setea el primer valor real), por
lo que el observer nunca recibe `null`.

**ViewBinding.** Activado en `build.gradle.kts` con
`buildFeatures { viewBinding = true }`. Se infla en `onCreate` y se accede
a las vistas vía `binding.xxx`. No se usa `findViewById` en las Activities;
solo en el ViewHolder del Adapter.

**Lista estática como fuente de verdad en memoria.** `MainActivity.productos`
es la lista compartida que pide el enunciado. Los ViewModels la leen y le
escriben directamente. No se persiste en archivo ni base de datos: al cerrar
la app, los datos se pierden (es lo que pide la consigna).

## Cómo ejecutar

1. Abrir el proyecto en Android Studio.
2. Esperar a que sincronice Gradle.
3. Ejecutar en un emulador o dispositivo físico con Android 7.0 (API 24) o
   superior.

## Tecnologías

- Java 11
- AndroidX (AppCompat, Material 3, RecyclerView, **CardView**, ConstraintLayout, Lifecycle)
- ViewBinding
- Patrón MVVM con `AndroidViewModel` + `LiveData`
