# Checkpoint 1 – Diseño de clases y base de datos (20 puntos)

## Objetivo
Definir las entidades locales, sus claves primarias, las operaciones de acceso y la base Room que almacenará la información consumida por la aplicación.

## Organización del código
Ruta: `app/src/main/java/com/manizeh/mercado/data/local/`

- `Entities.kt`: define las entidades persistentes.
- `Daos.kt`: define consultas reactivas y operaciones de inserción.
- `AppDatabase.kt`: registra las entidades y expone los DAO.

## Modelo de datos

| Tabla | Clave primaria | Campos |
|---|---|---|
| `products` | `id: Int` | title, description, price, category, thumbnail, rating |
| `posts` | `id: Int` | userId, title, body |
| `exchange_rates` | `currency: String` | rate, base, date |

## Relación entre componentes
Las tres tablas son independientes: cada API entrega un conjunto de datos distinto y no se define una relación foránea entre ellas.

```mermaid
erDiagram
    PRODUCTS {
        int id PK
        string title
        string description
        double price
        string category
        string thumbnail
        double rating
    }
    POSTS {
        int id PK
        int userId
        string title
        string body
    }
    EXCHANGE_RATES {
        string currency PK
        double rate
        string base
        string date
    }
```

## Operaciones DAO
- Productos: observar todos, filtrar por categoría, buscar por título o descripción, insertar/reemplazar y limpiar.
- Publicaciones: observar ordenadas por ID descendente e insertar/reemplazar.
- Tipos de cambio: observar ordenados por moneda e insertar/reemplazar.

La base de datos se llama `mercado_explorer.db`, usa versión 1 y exporta su esquema.

## Evidencia que debe adjuntarse
Capturas propias de Android Studio mostrando:
1. `Entities.kt` con las tres entidades.
2. `Daos.kt` con los tres DAO.
3. `AppDatabase.kt` con las entidades registradas.

No se incluyen capturas simuladas; adjunta las imágenes tomadas de tu entorno.
