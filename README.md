<div align="center">

<a href="https://eidan210.github.io/portafolio-junior/">
  <img src="docs/assets/banner.svg" alt="Taller de bicicletas" width="100%"/>
</a>

<br/>

![Java](https://img.shields.io/badge/Java-25-336791?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.3-336791?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-database-336791?style=for-the-badge&logo=postgresql&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-build-336791?style=for-the-badge&logo=gradle&logoColor=white)

**API REST para un taller de bicicletas.**<br/>
Registra clientes y las reparaciones de cada uno.

[Funciones](#funciones) ·
[Endpoints](#endpoints) ·
[Modelo de datos](#modelo-de-datos) ·
[Instalación](#instalación) ·
[Estado](#estado)

</div>

---

## Sobre el proyecto

Un taller necesita saber quién le dejó cada bicicleta, qué se le hizo, cuánto costó y si ya se entregó. Esta API lo resuelve con **Spring Boot**, **Spring Data JPA** y **PostgreSQL**: un CRUD de clientes y el registro de reparaciones asociadas a cada cliente.

Lo hice como **simulacro de examen** del curso de Spring Boot en Campuslands, para practicar en poco tiempo una relación uno a muchos completa, de la entidad al endpoint.

## Funciones

<img src="docs/assets/features.svg" alt="Clientes, reparaciones, relación uno a muchos y respuestas HTTP" width="100%"/>

<details>
<summary><b>Ver todas las funciones</b></summary>

- **CRUD de clientes** con validación del nombre y del correo, que además es único.
- **Registro de reparaciones** de un cliente, con descripción, costo y fecha de ingreso.
- **Relación uno a muchos** entre `Cliente` y `Reparacion`, sincronizada en los dos lados y con borrado en cascada.
- **Respuestas HTTP correctas:** `201 Created` con cabecera `Location`, `204 No Content` al borrar y `404` cuando el cliente no existe.
- **DTOs** (records) para las peticiones y las respuestas, así la API no expone las entidades.

</details>

## Endpoints

La API corre en `http://localhost:8080`.

| Método | Ruta | Qué hace |
|---|---|---|
| `POST` | `/api/clientes` | Crea un cliente |
| `GET` | `/api/clientes` | Lista los clientes |
| `GET` | `/api/clientes/{id}` | Busca un cliente por su ID |
| `PUT` | `/api/clientes/{id}` | Actualiza un cliente |
| `DELETE` | `/api/clientes/{id}` | Elimina un cliente y sus reparaciones (`204`) |
| `POST` | `/api/reparaciones/{id}/reparaciones` | Registra una reparación para el cliente `{id}` |

<details>
<summary><b>Ver ejemplos de petición</b></summary>

<br/>

Crear un cliente:

```json
POST /api/clientes
{
  "nombre": "Laura Gómez",
  "email": "laura@correo.com"
}
```

Registrar una reparación para el cliente 1:

```json
POST /api/reparaciones/1/reparaciones
{
  "descripcion": "Cambio de cadena y ajuste de frenos",
  "costo": 45000
}
```

</details>

## Modelo de datos

<img src="docs/assets/entities.svg" alt="Cliente y Reparacion, relación uno a muchos" width="100%"/>

| Entidad | Campos | Relación |
|---|---|---|
| `Cliente` | `nombre`, `email` (único) | Tiene muchas reparaciones |
| `Reparacion` | `descripcion`, `costo`, `ingreso`, `entregada` | Pertenece a un cliente |

Una reparación nueva queda con la fecha de hoy como `ingreso` y `entregada = false`.

```
tallerBicicletas/src/main/java/com/campus/tallerBicicletas
├── controller/   ClienteController, ReparacionController
├── service/      ClienteService, ReparacionService
├── repository/   ClienteRepository, ReparacionesRepository
├── entity/       Cliente, Reparacion
└── dto/          peticiones y respuestas (records)
```

<img src="docs/assets/architecture.svg" alt="Controller, Service, Repository y PostgreSQL" width="100%"/>

## Instalación

**Requisitos:** JDK 25 y PostgreSQL. Gradle viene con el wrapper.

1. Ten un PostgreSQL en el puerto `5435` con una base de datos `taller`. Por ejemplo, con Docker:

   ```bash
   docker run --name taller-db -e POSTGRES_USER=admin -e POSTGRES_PASSWORD=admin123 \
     -e POSTGRES_DB=taller -p 5435:5432 -d postgres
   ```

2. Arranca la API desde la carpeta del proyecto:

   ```bash
   cd tallerBicicletas
   ./gradlew bootRun          # Windows: gradlew.bat bootRun
   ```

Hibernate crea las tablas (`ddl-auto=update`). Los datos de conexión están en `src/main/resources/application.properties`.

> [!NOTE]
> Las credenciales de la base de datos son de desarrollo local. En un entorno real irían en variables de entorno.

## Estado

Proyecto de práctica en progreso:

- [x] CRUD de clientes
- [x] Registrar reparaciones de un cliente
- [ ] Endpoint para ver las reparaciones pendientes de entrega (la consulta ya está en el repositorio)
- [ ] Total gastado por cliente (empezado, aún comentado en el servicio)

<div align="center">
<br/>
<sub>Hecho por <a href="https://github.com/Eidan210">Eidan210</a> · <a href="https://eidan210.github.io/portafolio-junior/">Ver mi portafolio</a></sub>
</div>
