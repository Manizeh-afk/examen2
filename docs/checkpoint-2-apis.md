# Checkpoint 2 – Implementación de APIs (40 puntos)

## Objetivo
Consumir tres servicios REST mediante Retrofit y convertir sus respuestas JSON en modelos Kotlin.

## Organización del código
Ruta: `app/src/main/java/com/manizeh/mercado/data/remote/`

- `ApiModels.kt`: DTO de productos, publicaciones y tipos de cambio.
- `ApiServices.kt`: interfaces Retrofit y rutas HTTP.
- `ApiClient.kt`: instancias Retrofit y conversor Gson.
- `ApiRepository.kt`: métodos de acceso a cada servicio.

## Servicios integrados

| Servicio | URL base | Ruta | Uso |
|---|---|---|---|
| DummyJSON | `https://dummyjson.com/` | `products` | Productos, precios, categorías e imágenes |
| Frankfurter | `https://api.frankfurter.dev/` | `v2/rates?base=USD&quotes=EUR,BOB` | Tipos de cambio desde USD |
| JSONPlaceholder | `https://jsonplaceholder.typicode.com/` | `posts` | Publicaciones con título y contenido |

## Flujo de consumo
1. La interfaz solicita actualizar los datos al repositorio de dominio.
2. `ApiRepository` llama los métodos Retrofit suspendidos.
3. Gson convierte las respuestas en `ProductsResponse`, `PostDto` y `ExchangeRateDto`.
4. `MercadoRepository` transforma los DTO en entidades Room y los guarda.

## Permisos
El manifiesto declara `android.permission.INTERNET`.

## Evidencia que debe adjuntarse
Capturas propias de:
1. `ApiServices.kt` mostrando los tres endpoints.
2. `ApiClient.kt` mostrando las URL base.
3. Aplicación ejecutándose y mostrando datos recibidos de los servicios.

Para demostrar respuesta real, realiza la sincronización desde un dispositivo/emulador con conexión a Internet. No se afirma aquí que las APIs hayan sido probadas en un entorno externo.
