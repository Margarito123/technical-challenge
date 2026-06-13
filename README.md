# Technical Challenge - Transaction Processing Platform

Sistema de procesamiento de transacciones desarrollado como solución para un reto técnico utilizando Spring Boot, Angular, OpenFeign, H2, BCrypt y AES.

## Arquitectura

```text
Angular Frontend
      |
      v
Gateway Service
      |
      | OpenFeign
      v
Processor Service
      |
      v
H2 Database
```

## Tecnologías Utilizadas

| Tecnología      | Versión |
| --------------- | ------- |
| Java            | 21      |
| Spring Boot     | 3.5.15  |
| Angular         | 21      |
| Maven           | 3.x     |
| Spring Data JPA | Sí      |
| OpenFeign       | Sí      |
| H2 Database     | Sí      |
| BCrypt          | Sí      |
| AES-256         | Sí      |
| Swagger/OpenAPI | Sí      |
| JUnit 5         | Sí      |
| Mockito         | Sí      |

## Módulos del Proyecto

### processor-service

Responsable de:

* Persistencia de transacciones.
* Persistencia de usuarios.
* Validación de credenciales mediante BCrypt.
* Consulta paginada utilizando Spring Data JPA.
* Actualización de estatus mediante PATCH.
* Exposición de APIs REST.
* Base de datos H2 en memoria.

### gateway-service

Responsable de:

* Exposición de APIs para el frontend.
* Comunicación con Processor Service mediante OpenFeign.
* Descifrado de información sensible.
* Configuración CORS.
* Orquestación de peticiones.

### challenge-front

Aplicación Angular responsable de:

* Login de usuarios.
* Registro de transacciones.
* Cifrado AES del campo secreto.
* Consulta paginada de transacciones.
* Validaciones de formularios.
* Interfaz de usuario.

## Funcionalidades Implementadas

* Login con BCrypt.
* Registro de transacciones.
* Generación de referencia única.
* Cifrado AES.
* Comunicación entre microservicios mediante OpenFeign.
* Persistencia con JPA.
* Consulta paginada.
* Actualización mediante PATCH.
* Swagger/OpenAPI.
* Validaciones frontend y backend.
* Pruebas unitarias con JUnit y Mockito.

## Credenciales de Prueba

```text
Usuario: admin
Password: admin123
```

## Ejecución Local

### Processor Service

```bash
cd processor-service
mvn clean install
mvn spring-boot:run
```

Disponible en:

```text
http://localhost:8081
```

### Gateway Service

```bash
cd gateway-service
mvn clean install
mvn spring-boot:run
```

Disponible en:

```text
http://localhost:8080
```

### Frontend Angular

```bash
cd challenge-front
npm install
npm start
```

Disponible en:

```text
http://localhost:4200
```

## Swagger

### Gateway Service

```text
http://localhost:8080/swagger-ui/index.html
```

### Processor Service

```text
http://localhost:8081/swagger-ui/index.html
```

## H2 Console

```text
http://localhost:8081/h2-console
```

## Endpoints Principales

### Login

```http
POST /api/v1/auth/login
```

### Crear Transacción

```http
POST /api/v1/transactions
```

### Consultar Transacciones

```http
GET /api/v1/transactions?page=0&size=5&sortBy=id&direction=desc
```

### Cancelar Transacción

```http
PATCH /api/v1/transactions/cancel
```

## Pruebas

Ejecutar:

```bash
mvn test
```

Se incluyen pruebas unitarias utilizando JUnit 5 y Mockito.

## Evidencias

Las capturas de pantalla se encuentran en la carpeta:

```text
screenshots/
```

## Mejoras Futuras

* Despliegue completo en la nube.
* Integración con base de datos persistente.
* JWT para autenticación.
* Dockerización de servicios.
* Pipeline CI/CD.
