# Diagrama de base de datos – Mercado Explorer

Este diagrama representa las tablas registradas en Room según las entidades de `Entities.kt` y la configuración de `AppDatabase.kt`.

## Diagrama entidad-relación

```mermaid
erDiagram
    PRODUCTS {
        INT id PK
        STRING title
        STRING description
        DOUBLE price
        STRING category
        STRING thumbnail
        DOUBLE rating
    }

    POSTS {
        INT id PK
        INT userId
        STRING title
        STRING body
    }

    EXCHANGE_RATES {
        STRING currency PK
        DOUBLE rate
        STRING base
        STRING date
    }
```

## Diccionario de datos

### PRODUCTS
| Campo | Tipo | Restricción | Descripción |
|---|---|---|---|
| id | Int | PK | Identificador del producto |
| title | String | | Nombre |
| description | String | | Descripción |
| price | Double | | Precio original |
| category | String | | Categoría |
| thumbnail | String | | URL de imagen miniatura |
| rating | Double | | Calificación |

### POSTS
| Campo | Tipo | Restricción | Descripción |
|---|---|---|---|
| id | Int | PK | Identificador de publicación |
| userId | Int | | Identificador del usuario asociado |
| title | String | | Título |
| body | String | | Contenido |

### EXCHANGE_RATES
| Campo | Tipo | Restricción | Descripción |
|---|---|---|---|
| currency | String | PK | Código de moneda |
| rate | Double | | Tasa respecto a la moneda base |
| base | String | | Moneda base |
| date | String | | Fecha de la tasa |

## Relaciones

Las tres tablas no tienen relaciones entre sí en el esquema actual: no se definieron claves foráneas. Cada tabla tiene su propia clave primaria.

## Implementación en Room

- Entidades: `app/src/main/java/com/manizeh/mercado/data/local/Entities.kt`
- Configuración: `app/src/main/java/com/manizeh/mercado/data/local/AppDatabase.kt`
- Nombre de base de datos usado por la aplicación: `mercado_explorer.db`
