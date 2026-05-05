# 🎉 Microservicio de Eventos

Este microservicio permite gestionar eventos mediante una API REST construida con Spring Boot. Incluye operaciones CRUD completas y está desplegado utilizando Docker y PostgreSQL.

---

## 🚀 Tecnologías utilizadas

* Java 17
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Docker & Docker Compose

---

## 📦 Estructura del proyecto

```
api-eventos/
│── src/
│   ├── controller/
│   ├── service/
│   ├── model/
│   ├── repository/
│── Dockerfile
│── docker-compose.yml
│── pom.xml
```

---

## ⚙️ Cómo ejecutar el proyecto

### 🔧 1. Construir el proyecto

```bash
mvn clean package -DskipTests
```

---

### 🐳 2. Levantar los contenedores

```bash
docker compose up --build
```

---

### 🌐 3. Acceder al servicio

El microservicio estará disponible en:

```
http://localhost:8080
```

---

## 🔐 Autenticación

El proyecto utiliza autenticación básica (Spring Security).

Por defecto:

* Usuario: `user`
* Contraseña: (se genera automáticamente en consola)

👉 Recomendación: definir credenciales fijas en `application.properties`:

```properties
spring.security.user.name=admin
spring.security.user.password=1234
```

---

## 📌 Endpoints disponibles

| Método | Endpoint          | Descripción              |
| ------ | ----------------- | ------------------------ |
| GET    | /api/eventos      | Listar todos los eventos |
| GET    | /api/eventos/{id} | Obtener evento por ID    |
| POST   | /api/eventos      | Crear evento             |
| PUT    | /api/eventos/{id} | Actualizar evento        |
| DELETE | /api/eventos/{id} | Eliminar evento          |

---

## 🧪 Pruebas del microservicio

Puedes probar los endpoints usando herramientas como Thunder Client o Postman.

---

### ✅ 1. Listar eventos

```http
GET http://localhost:8080/api/eventos
```

---

### ✅ 2. Crear evento

```http
POST http://localhost:8080/api/eventos
```

**Body (JSON):**

```json
{
  "nombre": "Concierto",
  "lugar": "Bogotá",
  "fecha": "2026-05-05T20:00:00"
}
```

---

### ✅ 3. Obtener evento por ID

```http
GET http://localhost:8080/api/eventos/1
```

---

### ✅ 4. Actualizar evento

```http
PUT http://localhost:8080/api/eventos/1
```

**Body:**

```json
{
  "nombre": "Evento actualizado",
  "lugar": "Cali",
  "fecha": "2026-05-06T21:00:00"
}
```

---

### ✅ 5. Eliminar evento

```http
DELETE http://localhost:8080/api/eventos/1
```

---

## ⚠️ Posibles errores

| Código | Causa                      |
| ------ | -------------------------- |
| 401    | Falta autenticación        |
| 403    | Acceso denegado            |
| 404    | Recurso no encontrado      |
| 400    | Error en el JSON enviado   |
| 500    | Error interno del servidor |

---

## 💡 Notas adicionales

* La base de datos se levanta automáticamente con Docker.
* Hibernate crea las tablas automáticamente.
* Para reiniciar la base de datos completamente:

```bash
docker compose down -v
```

---

## 📈 Mejoras futuras

* Documentación con Swagger
* Manejo global de errores
* Validaciones más robustas
* Autenticación con JWT
* Integración con frontend

---

## 👨‍💻 Autor

Proyecto desarrollado como práctica de arquitectura de microservicios.
