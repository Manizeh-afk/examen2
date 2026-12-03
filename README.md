# Mercado Explorer
Aplicación Android en Kotlin + Jetpack Compose que reúne productos, publicaciones y tipos de cambio en una sola pantalla.

## APIs integradas
- DummyJSON: https://dummyjson.com/products
- Frankfurter: https://api.frankfurter.dev/v2/rates?base=USD&quotes=EUR,BOB
- JSONPlaceholder: https://jsonplaceholder.typicode.com/posts

## Persistencia
Room almacena productos, publicaciones y tipos de cambio. La pantalla observa los datos locales mediante Flow y ofrece un botón para sincronizar con las APIs. Si falla la conexión, conserva la información previamente guardada.

## Checkpoints
- Checkpoint 1: estructura Gradle, entidades Room, DAO y definición de AppDatabase.
- Checkpoint 2: DTO, servicios Retrofit y cliente para las tres APIs.
- Checkpoint 3: repositorio que sincroniza APIs con Room e interfaz Compose para visualizar los datos.

## Ejecución
1. Abrir la carpeta raíz en Android Studio.
2. Usar JDK 17 y Android SDK 35.
3. Esperar la sincronización de Gradle.
4. Ejecutar la configuración app en un emulador o dispositivo con Android 8.0 o superior.
