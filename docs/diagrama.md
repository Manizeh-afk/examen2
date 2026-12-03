# Diagramas del proyecto Mercado Explorer

Este documento contiene el diagrama de clases/capas y el diagrama entidad-relación de Room, de acuerdo con las entidades y DAO definidos en el código.

## 1. Diagrama de clases y acceso a datos

```mermaid
classDiagram
    class MainActivity {
        +onCreate(savedInstanceState)
    }
    class MercadoRepository {
        +products() Flow~List~ProductEntity~~
        +posts() Flow~List~PostEntity~~
        +rates() Flow~List~ExchangeRateEntity~~
        +refreshAll()
    }
    class AppDatabase {
        +productDao() ProductDao
        +postDao() PostDao
        +exchangeRateDao() ExchangeRateDao
    }
    class ProductDao {
        <<interface>>
        +observeAll() Flow~List~ProductEntity~~
        +observeByCategory(category) Flow~List~ProductEntity~~
        +search(query) Flow~List~ProductEntity~~
        +upsertAll(products)
        +clear()
    }
    class PostDao {
        <<interface>>
        +observeAll() Flow~List~PostEntity~~
        +upsertAll(posts)
    }
    class ExchangeRateDao {
        <<interface>>
        +observeAll() Flow~List~ExchangeRateEntity~~
        +upsertAll(rates)
    }
    class ProductEntity {
        +Int id
        +String title
        +String description
        +Double price
        +String category
        +String thumbnail
        +Double rating
    }
    class PostEntity {
        +Int id
        +Int userId
        +String title
        +String body
    }
    class ExchangeRateEntity {
        +String currency
        +Double rate
        +String base
        +String date
    }
    MainActivity --> MercadoRepository : observa datos y sincroniza
    MercadoRepository --> AppDatabase : utiliza
    AppDatabase --> ProductDao : expone
    AppDatabase --> PostDao : expone
    AppDatabase --> ExchangeRateDao : expone
    ProductDao ..> ProductEntity : consulta y guarda
    PostDao ..> PostEntity : consulta y guarda
    ExchangeRateDao ..> ExchangeRateEntity : consulta y guarda
```

## 2. Diagrama entidad-relación de Room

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

Las tres tablas son independientes. El código actual no declara claves foráneas ni relaciones entre productos, publicaciones y tipos de cambio.

## 3. Correspondencia con el código

- Entidades: `app/src/main/java/com/manizeh/mercado/data/local/Entities.kt`
- DAO: `app/src/main/java/com/manizeh/mercado/data/local/Daos.kt`
- Base de datos: `app/src/main/java/com/manizeh/mercado/data/local/AppDatabase.kt`

Los diagramas describen el modelo persistente y las relaciones entre las clases de acceso a datos; no representan relaciones que no existan en el código.
