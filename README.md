# Reto 1 — Backend MVC + CRUD

API REST construida con **Spring Boot 3**, arquitectura **MVC** y **CRUD** completo sobre la entidad `Producto`.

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
        │       ├── Main.java                        ← Punto de entrada (@SpringBootApplication)
        │       ├── controller/
        │       │   └── ProductoController.java      ← C: Recibe peticiones HTTP
        │       ├── service/
        │       │   ├── ProductoService.java         ← Interfaz de negocio
        │       │   └── impl/
        │       │       └── ProductoServiceImpl.java ← Lógica de negocio
        │       ├── repository/
        │       │   └── ProductoRepository.java      ← Acceso a datos (JPA)
        │       └── model/
        │           └── Producto.java                ← M: Entidad / tabla DB
        └── resources/
            ├── application.properties               ← Configuración
            └── data.sql                             ← Datos de prueba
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
    PRODUCTOS {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR_100 nombre "NOT NULL"
        VARCHAR_500 descripcion
        DOUBLE precio "NOT NULL"
        INTEGER stock "NOT NULL"
        TIMESTAMP created_at "Auto al crear"
    }
```

---

## Endpoints

| Método   | URL                    | Descripción          |
|----------|------------------------|----------------------|
| `GET`    | `/api/productos`       | Listar todos         |
| `GET`    | `/api/productos/{id}`  | Buscar por ID        |
| `POST`   | `/api/productos`       | Crear nuevo          |
| `PUT`    | `/api/productos/{id}`  | Actualizar           |
| `DELETE` | `/api/productos/{id}`  | Eliminar             |

### Ejemplo — Crear producto (POST)

```json
{
  "nombre": "Laptop Pro",
  "descripcion": "Laptop 16GB RAM",
  "precio": 1299.99,
  "stock": 10
}
```

---

## Cómo correr el proyecto

```bash
# Con Maven de IntelliJ (o mvn si está instalado globalmente)
mvn spring-boot:run
```

La API corre en `http://localhost:8080`

Consola H2: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:retodb`
- Usuario: `sa`
- Contraseña: *(vacía)*
