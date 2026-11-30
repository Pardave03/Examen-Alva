# Examen Alva: alquiler de CDs

API REST en Spring Boot para gestionar el alquiler de CDs: catálogo de CDs, clientes, alquileres y el detalle de cada alquiler.

Proyecto del examen de recuperación (Examen 1, Unidad 1). El código está dentro de la carpeta `EXAMEN 1 RECUPERACIÓN U1 LP2/`.

## Tecnologías

- Java 21
- Spring Boot 3.5.5 (Web, Data JPA, Validation)
- Oracle (driver `ojdbc11`)
- Lombok y MapStruct 1.6.0 (mapeo de entidades y DTO)
- springdoc-openapi 2.5.0 (documentación Swagger UI)
- Gradle (con wrapper)

## Endpoints

Base: `http://localhost:9091`

| Recurso | Ruta base | Métodos |
| --- | --- | --- |
| CDs | `/api/v1/CDs` | GET (lista y `/{id}`), POST, PUT `/{id}`, DELETE `/{id}` |
| Clientes | `/api/v1/clientes` | GET (lista y `/{id}`), POST, PUT `/{id}`, DELETE `/{id}` |
| Alquileres | `/api/v1/alquileres` | GET (lista y `/{id}`), POST, PUT `/{id}`, DELETE `/{id}` |
| Detalles de alquiler | `/api/v1/detalles-alquiler` | GET (lista y `/{id}`), POST, PUT `/{id}`, DELETE `/{id}` |

## Estructura de carpetas

```text
Examen-Alva/
└── EXAMEN 1 RECUPERACIÓN U1 LP2/
    ├── build.gradle / settings.gradle
    ├── gradlew / gradlew.bat
    └── src/main/
        ├── java/pe/edu/upeu/pruebita/
        │   ├── controller/      # general (recursos REST) y exceptions (manejo de errores)
        │   ├── dto/             # AlquilerDTO, CDDTO, ClienteDTO, DetalleAlquilerDTO
        │   ├── entity/          # Alquiler, CD, Cliente, DetalleAlquiler
        │   ├── mapper/          # Mappers de MapStruct
        │   ├── repository/      # Repositorios JPA
        │   └── service/         # Interfaces e implementaciones
        └── resources/application.properties
```

## Requisitos

- JDK 21
- Oracle Database con el servicio `XEPDB1` y el esquema indicado en la configuración (por completar: script de creación de tablas, que no está en el repositorio)

## Configuración

Las propiedades están en `src/main/resources/application.properties`:

| Propiedad | Valor en el proyecto |
| --- | --- |
| `server.port` | `9091` |
| `spring.datasource.url` | `jdbc:oracle:thin:@<host>:1521/XEPDB1` |
| `spring.datasource.username` | Usuario del esquema de Oracle |
| `spring.datasource.password` | Contraseña del usuario (no se incluye aquí) |
| `spring.jpa.hibernate.ddl-auto` | `validate`: Hibernate valida las tablas, no las crea |

Variables de entorno necesarias: no hay variables definidas en el proyecto. Por completar: usar `SPRING_DATASOURCE_PASSWORD` en lugar de escribir la contraseña en el archivo.

## Cómo ejecutarlo

Desde la carpeta del proyecto:

```bash
cd "EXAMEN 1 RECUPERACIÓN U1 LP2"
./gradlew bootRun        # En Windows: gradlew.bat bootRun
```

Pruebas:

```bash
./gradlew test
```

## Autor

**Pardave03**
