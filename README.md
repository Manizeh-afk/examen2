# Mercado Explorer

Aplicación Android en Kotlin y Jetpack Compose para explorar productos, publicaciones y tipos de cambio, consumiendo tres APIs REST y almacenando los resultados localmente con Room.

## Checkpoints del práctico

| Checkpoint | Puntaje | Entrega | Documentación |
|---|---:|---|---|
| 1. Diseño de clases y base de datos | 20 puntos | Entidades Room, DAO y AppDatabase | [Ver diseño](docs/checkpoint-1-diseno.md) |
| 2. Implementación de APIs | 40 puntos | DTO, servicios Retrofit, cliente y repositorio remoto | [Ver APIs](docs/checkpoint-2-apis.md) |
| 3. Implementación de base de datos | 40 puntos | Persistencia API → Room, Flow e interfaz Compose | [Ver persistencia](docs/checkpoint-3-persistencia.md) |

## Diagramas

- [Diagrama de clases y entidad-relación](docs/diagrama.md)
- [Diagrama de base de datos Room](docs/diagrama-base-datos.md)

## APIs utilizadas

- **DummyJSON:** https://dummyjson.com/products — listado de productos, precios, categorías e imágenes.
- **Frankfurter:** https://api.frankfurter.dev/v2/rates?base=USD&quotes=EUR,BOB — tipos de cambio desde USD a EUR y BOB.
- **JSONPlaceholder:** https://jsonplaceholder.typicode.com/posts — publicaciones con título y contenido.

## Estructura principal

```text
app/src/main/java/com/manizeh/mercado/
├── MainActivity.kt
└── data/
    ├── MercadoRepository.kt
    ├── local/
    │   ├── Entities.kt
    │   ├── Daos.kt
    │   └── AppDatabase.kt
    └── remote/
        ├── ApiModels.kt
        ├── ApiServices.kt
        ├── ApiClient.kt
        └── ApiRepository.kt
docs/
├── checkpoint-1-diseno.md
├── checkpoint-2-apis.md
├── checkpoint-3-persistencia.md
└── evidencias/
    └── README.md
```

## Persistencia y funcionamiento

Room almacena productos, publicaciones y tipos de cambio. La pantalla observa los datos locales mediante `Flow` y ofrece un botón para sincronizar con las APIs. Si falla la conexión, se conservan y muestran los registros que ya estaban guardados.

## Requisitos y ejecución

- Android Studio con soporte para la configuración Gradle del proyecto.
- JDK 25 para ejecutar Gradle en la configuración actual del repositorio.
- Android SDK 35.
- Dispositivo o emulador con Android 8.0 (API 26) o superior.
- Conexión a Internet para consultar las APIs.

Pasos:
1. Clonar o abrir este repositorio en Android Studio.
2. Esperar a que Gradle termine la sincronización.
3. Ejecutar la configuración `app`.
4. Pulsar **Actualizar información** para volver a consultar las APIs.

## Evidencias

Consulta [docs/evidencias](docs/evidencias/README.md) para la lista de capturas reales que se deben adjuntar a la entrega. Las capturas de ejecución y de compilación deben obtenerse desde el Android Studio y emulador usados para la demostración.
