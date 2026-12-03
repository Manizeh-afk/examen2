# Checkpoint 3 – Implementación de base de datos (40 puntos)

## Objetivo
Persistir en Room la información obtenida de las APIs y mostrar los registros almacenados en una interfaz Jetpack Compose.

## Archivos principales
- `data/MercadoRepository.kt`: expone flujos de productos, publicaciones y tipos de cambio; ejecuta la actualización completa.
- `data/local/AppDatabase.kt`: base Room.
- `data/local/Daos.kt`: consultas e inserciones.
- `MainActivity.kt`: crea la base, observa los flujos y presenta los datos.

## Flujo de persistencia

```mermaid
flowchart TD
    A[DummyJSON] --> D[ApiRepository]
    B[Frankfurter] --> D
    C[JSONPlaceholder] --> D
    D --> E[MercadoRepository]
    E --> F[ProductDao / PostDao / ExchangeRateDao]
    F --> G[(Room: mercado_explorer.db)]
    G --> H[Flow]
    H --> I[Jetpack Compose]
```

## Comportamiento implementado
- Al iniciar la pantalla se intenta actualizar la información.
- El botón **Actualizar información** permite repetir la sincronización.
- Los resultados se insertan con estrategia `REPLACE`.
- Compose observa los datos locales mediante `Flow` y actualiza la pantalla cuando Room emite cambios.
- Si la actualización falla, la interfaz muestra un mensaje y conserva los registros que ya existían localmente.
- La pantalla muestra productos, tipo de cambio y hasta 20 publicaciones.

## Evidencia que debe adjuntarse
Capturas propias de:
1. Pantalla de la aplicación mostrando productos e imágenes.
2. Sección de tipos de cambio.
3. Sección de publicaciones.
4. Mensaje de actualización correcta.
5. Ventana Build con `BUILD SUCCESSFUL`.

La compilación exitosa indicada por la estudiante no se sustituye por una captura: adjunta la evidencia de tu propio Android Studio.
