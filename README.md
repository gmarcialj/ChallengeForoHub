
# 🚀 ForoHub API

API REST para la gestión de foros de discusión desarrollada con **Spring Boot**.
Permite crear, consultar y administrar tópicos, respuestas, cursos y usuarios mediante autenticación segura con **JWT**.

---

## 📝 Descripción

ForoHub API es el backend de una plataforma de foros donde los usuarios pueden participar en discusiones relacionadas con cursos o temas específicos.
El sistema implementa autenticación, control de acceso por roles y operaciones CRUD para gestionar contenido dentro del foro.

Funciones principales:

- Crear, consultar, actualizar y eliminar **tópicos**
- Responder a discusiones dentro de un tópico
- Gestionar **usuarios y autenticación con JWT**
- Sistema de **roles** (USER, MODERATOR, ADMIN)
- Administración de **cursos y categorías**
- Control de permisos para proteger contenido
- Paginación y filtrado de resultados
- Migraciones de base de datos con Flyway

---

## 📊 Estado del Proyecto

**Versión:** v0.0.1-SNAPSHOT  
**Estado:** En desarrollo

### Funcionalidades implementadas

**Autenticación y Seguridad**
- Login con JWT
- Registro de usuarios
- Validación de usuarios activos
- Control de acceso por roles

**Gestión de Tópicos**
- Crear, listar, actualizar y eliminar tópicos
- Asociación de tópicos con cursos
- Prevención de duplicados
- Estados de tópico (ABIERTO / CERRADO)

**Sistema de Respuestas**
- Crear respuestas a tópicos
- Actualizar o eliminar respuestas propias
- Marcar respuestas como solución

**Gestión de Cursos**
- CRUD de cursos (solo ADMIN)
- Categorías de cursos
- Desactivación lógica de cursos

**Gestión de Usuarios**
- Actualización de email
- Eliminación lógica de cuenta
- Administración de usuarios por rol ADMIN

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Descripción |
|------------|-------------|
| Java 17 | Lenguaje principal |
| Spring Boot | Framework de desarrollo |
| Spring Security | Autenticación y autorización |
| Spring Data JPA | Persistencia de datos |
| MySQL | Base de datos |
| Flyway | Migraciones de base de datos |
| JWT | Autenticación mediante tokens |
| Maven | Gestión de dependencias |
| Lombok | Reducción de código boilerplate |

---

## ⚙️ Instalación

### Prerrequisitos

- Java JDK 17+
- MySQL 8+
- Maven 3+

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/forohub-api.git
cd forohub-api
```

### 2. Crear base de datos

```sql
CREATE DATABASE forohub_api;
```

### 3. Configurar conexión

Editar:

```
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost/forohub_api
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password

api.security.token.secret=${JWT_SECRET:clave_secreta}
```

### 4. Instalar dependencias

```bash
mvn clean install
```

### 5. Ejecutar aplicación

```bash
mvn spring-boot:run
```

La API quedará disponible en:

```
http://localhost:8080
```

---

## 📘 Uso Básico de la API

Todos los endpoints protegidos requieren un token JWT:

```
Authorization: Bearer {token}
```

### Autenticación

```
POST /auth/login
POST /auth/register
```

### Tópicos

```
POST /topicos
GET /topicos
GET /topicos/{id}
PUT /topicos/{id}
DELETE /topicos/{id}
```

### Respuestas

```
POST /respuestas
GET /respuestas
PUT /respuestas/{id}
DELETE /respuestas/{id}
PATCH /respuestas/{id}/solucion
```

### Cursos

```
POST /cursos
GET /cursos
PUT /cursos/{id}
DELETE /cursos/{id}
```

---

## 📁 Estructura del Proyecto

```
src
 ├── controller      # Endpoints REST
 ├── domain          # Entidades, DTOs y repositorios
 ├── service         # Lógica de negocio
 ├── infra           # Seguridad y manejo de excepciones
 └── resources
      └── db/migration  # Scripts de Flyway
```

Arquitectura basada en capas:

- Controller → endpoints REST
- Service → lógica de negocio
- Domain → entidades y repositorios
- Infra → configuración y seguridad

---

## 👨‍💻 Autor

**Gilberto Marcial Jiménez**

---

## 📄 Licencia

Este proyecto se distribuye bajo la **Licencia MIT**.
