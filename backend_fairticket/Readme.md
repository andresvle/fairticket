# FairTicket — Backend

## Información del Estudiante

**Nombre completo:** [Tu nombre completo aquí]

### Variables Asignadas

| Variable | Valor |
|---|---|
| Puerto de Hash | `HashProcessor` |
| Base Path | `/api/connect` |
| Claim JWT | `"accessGrant"` |
| Propiedad YAML | `security.hmac.key` / `security.hmac.expiry` |

---

## Descripción del Proyecto

Backend de FairTicket implementado con Spring Boot 4 y Clean Architecture. Incluye:
- CRUD de Event, Ticket, Purchase y User
- Autenticación JWT completa con Spring Security
- Contenerización con Docker

## Tecnologías

- Java 21
- Spring Boot 4.0.3
- Spring Security + JWT (jjwt 0.12.6)
- PostgreSQL 17
- Docker + Docker Compose
- Gradle
- JaCoCo (cobertura de tests)

---

## Ejecución

### Local (sin Docker)

```bash
# Iniciar la base de datos PostgreSQL (requiere Docker)
docker compose up postgres -d

# Compilar y ejecutar
./gradlew build
java -jar build/libs/fairticket-0.0.1-SNAPSHOT.jar
```

### Con Docker Compose

```bash
docker compose up --build
```

La aplicación estará disponible en `http://localhost:6001`

---

## Comandos cURL

### 1. Registro de usuario

```bash
curl -X POST http://localhost:6001/api/connect/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Carlos Vives",
    "email": "carlos@santamarta.com",
    "role": "ORGANIZER",
    "password": "miPassword123"
  }'
```

**Respuesta esperada (201 Created):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### 2. Login

```bash
curl -X POST http://localhost:6001/api/connect/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "carlos@santamarta.com",
    "password": "miPassword123"
  }'
```

**Respuesta esperada (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### 3. Acceso con token (recurso protegido)

```bash
curl -X GET http://localhost:6001/api/users \
  -H "Authorization: Bearer <TOKEN_OBTENIDO>"
```

**Respuesta esperada (200 OK):**
```json
[
  {
    "id": "uuid...",
    "name": "Carlos Vives",
    "email": "carlos@santamarta.com",
    "role": "ORGANIZER",
    "createdAt": "...",
    "updatedAt": "..."
  }
]
```

### 4. Acceso denegado (403 Forbidden)

Registrar un usuario BUYER e intentar crear un evento (solo ORGANIZER puede):

```bash
# Primero registrar un buyer
curl -X POST http://localhost:6001/api/connect/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Shakira",
    "email": "shakira@barranquilla.com",
    "role": "BUYER",
    "password": "password123"
  }'

# Luego intentar crear un evento con el token del buyer
curl -X POST http://localhost:6001/api/events \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN_DEL_BUYER>" \
  -d '{
    "name": "Concierto",
    "description": "Un concierto",
    "venue": "Estadio",
    "eventDate": "2026-06-01T20:00:00",
    "saleStartDate": "2026-05-01T00:00:00",
    "saleEndDate": "2026-05-31T23:59:59",
    "category": "MUSICAL",
    "maxTicketsPerUser": 5,
    "totalTickets": 100,
    "organizerId": "uuid-del-buyer"
  }'
```

**Respuesta esperada (403 Forbidden):**
```json
{
  "message": "Access denied: Access Denied"
}
```

---

## Arquitectura

```
src/main/java/upb/edu/co/fairticket/
├── domain/
│   ├── model/          # Entidades de dominio (User, Event, Ticket, Purchase)
│   ├── port/           # Puertos (interfaces: UserRepository, HashProcessor, etc.)
│   ├── usecase/        # Casos de uso (LoginUseCase, RegisterUserUseCase, etc.)
│   └── exception/      # Excepciones de dominio
├── adapter/
│   ├── in/rest/        # Controllers REST (AuthController, UserController, etc.)
│   └── out/persistence/ # JPA entities, mappers, gateways
└── infrastructure/
    ├── config/         # BeanConfig
    ├── exception/      # GlobalExceptionHandler
    └── security/       # JwtService, JwtAuthenticationFilter, SecurityConfig, HashProcessorAdapter
```