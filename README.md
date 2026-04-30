# Reto 1 — Backend MVC + CRUD

API REST construida con **Spring Boot 3**, arquitectura **MVC** y **CRUD** completo sobre las entidades `Producto`, `Cliente` y `Pedido`.

## Stack

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- H2 (base de datos en memoria)
- Lombok
- Maven

---

## Diagrama de estructura de carpetas

```
Reto-1-BE/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── org/example/
        │       ├── Main.java                          ← Punto de entrada (@SpringBootApplication)
        │       ├── controller/
        │       │   ├── ClienteController.java         ← C: Endpoints /api/clientes
        │       │   ├── PedidoController.java          ← C: Endpoints /api/pedidos
        │       │   └── ProductoController.java        ← C: Endpoints /api/productos
        │       ├── service/
        │       │   ├── ClienteService.java            ← Interfaz de negocio
        │       │   ├── PedidoService.java             ← Interfaz de negocio
        │       │   ├── ProductoService.java           ← Interfaz de negocio
        │       │   └── impl/
        │       │       ├── ClienteServiceImpl.java    ← Lógica de negocio
        │       │       ├── PedidoServiceImpl.java     ← Lógica de negocio
        │       │       └── ProductoServiceImpl.java   ← Lógica de negocio
        │       ├── repository/
        │       │   ├── ClienteRepository.java         ← Acceso a datos (JPA)
        │       │   ├── PedidoRepository.java          ← Acceso a datos (JPA)
        │       │   └── ProductoRepository.java        ← Acceso a datos (JPA)
        │       └── model/
        │           ├── Cliente.java                   ← M: Entidad / tabla clientes
        │           ├── Pedido.java                    ← M: Entidad / tabla pedidos
        │           └── Producto.java                  ← M: Entidad / tabla productos
        └── resources/
            ├── application.properties                 ← Configuración
            └── data.sql                               ← Datos de prueba
```

### Flujo MVC

```
Cliente HTTP
     │
     ▼
Controller  →  Service  →  Repository  →  Base de datos
     ▲              │
     └──────────────┘
         (respuesta)
```

---

## Diagrama de base de datos

```mermaid
erDiagram
    CLIENTES {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR_100 nombre "NOT NULL"
        VARCHAR_100 apellido "NOT NULL"
        VARCHAR_150 email "NOT NULL, UNIQUE"
        VARCHAR_20 telefono
        TIMESTAMP created_at
    }

    PRODUCTOS {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR_100 nombre "NOT NULL"
        VARCHAR_500 descripcion
        DOUBLE precio "NOT NULL"
        INTEGER stock "NOT NULL"
        TIMESTAMP created_at
    }

    PEDIDOS {
        BIGINT id PK "AUTO_INCREMENT"
        BIGINT cliente_id FK "NOT NULL"
        BIGINT producto_id FK "NOT NULL"
        INTEGER cantidad "NOT NULL"
        TIMESTAMP fecha_pedido
    }

    CLIENTES ||--o{ PEDIDOS : "realiza"
    PRODUCTOS ||--o{ PEDIDOS : "incluido en"
```

---

## Endpoints

### Productos `/api/productos`

| Método   | URL                      | Descripción    |
|----------|--------------------------|----------------|
| `GET`    | `/api/productos`         | Listar todos   |
| `GET`    | `/api/productos/{id}`    | Buscar por ID  |
| `POST`   | `/api/productos`         | Crear          |
| `PUT`    | `/api/productos/{id}`    | Actualizar     |
| `DELETE` | `/api/productos/{id}`    | Eliminar       |

### Clientes `/api/clientes`

| Método   | URL                      | Descripción    |
|----------|--------------------------|----------------|
| `GET`    | `/api/clientes`          | Listar todos   |
| `GET`    | `/api/clientes/{id}`     | Buscar por ID  |
| `POST`   | `/api/clientes`          | Crear          |
| `PUT`    | `/api/clientes/{id}`     | Actualizar     |
| `DELETE` | `/api/clientes/{id}`     | Eliminar       |

### Pedidos `/api/pedidos`

| Método   | URL                              | Descripción              |
|----------|----------------------------------|--------------------------|
| `GET`    | `/api/pedidos`                   | Listar todos             |
| `GET`    | `/api/pedidos/{id}`              | Buscar por ID            |
| `GET`    | `/api/pedidos/cliente/{id}`      | Pedidos de un cliente    |
| `POST`   | `/api/pedidos`                   | Crear pedido             |
| `DELETE` | `/api/pedidos/{id}`              | Eliminar                 |

### Ejemplo — Crear pedido (POST `/api/pedidos`)

```json
{
  "clienteId": 1,
  "productoId": 2,
  "cantidad": 3
}
```

---

## Cómo correr el proyecto

```bash
mvn spring-boot:run
```

La API corre en `http://localhost:8080`

Consola H2: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:retodb`
- Usuario: `sa`
- Contraseña: *(vacía)*
