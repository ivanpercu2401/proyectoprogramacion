# carrito-compras

Backend REST para un carrito de compras construido con **Java 17 + Spring Boot 3 + Maven + MySQL + Spring Data JPA + Lombok + Validation**.

## 1) Tecnologías

- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- MySQL Driver
- Lombok
- Bean Validation
- Maven

## 2) Estructura del proyecto

```text
src/main/java/com/carrito/compras
 ├── controller
 ├── service
 │   └── serviceImpl
 ├── repository
 ├── entity
 ├── dto
 ├── config
 ├── exception
 └── CarritoComprasApplication.java
```

## 3) Perfiles y ambientes

El proyecto está preparado para simular tres ambientes:

- **DEV (dev):** desarrollo activo, pruebas locales y cambios frecuentes.
- **QA (qa):** validación funcional, regresión y pruebas de integración.
- **MAIN (main):** ambiente estable/listo para producción (solo código aprobado).

### Ramas sugeridas

- `dev`: implementación de nuevas funcionalidades.
- `qa`: validación de historias terminadas.
- `main`: versión aprobada y estable.

## 4) Configuración por ambiente

Archivos incluidos:

- `src/main/resources/application.properties` (perfil activo por defecto `dev`)
- `src/main/resources/application-dev.properties`
- `src/main/resources/application-qa.properties`
- `src/main/resources/application-main.properties`

### Cambiar perfil de Spring Boot

Opción 1 (archivo):

```properties
spring.profiles.active=qa
```

Opción 2 (línea de comandos):

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=main
```

## 5) Base de datos

Script SQL disponible en:

- `src/main/resources/db/script.sql`

Incluye:

- Creación de bases: `carrito_dev`, `carrito_qa`, `carrito_main`
- Tablas `usuario`, `producto`, `factura`, `detalle_factura`
- PK, FK, `correo` único y restricciones de integridad

> Ajusta usuario/contraseña de MySQL en los `application-*.properties` según tu entorno.

## 6) Ejecución del proyecto

### Requisitos

- JDK 17
- Maven 3.9+
- MySQL 8+

### Pasos

1. Crear BD/tablas ejecutando `src/main/resources/db/script.sql`.
2. Configurar credenciales en `application-dev.properties` (o QA/MAIN).
3. Ejecutar:

```bash
mvn clean spring-boot:run
```

## 7) Endpoints REST

### Usuario

- `POST /api/usuarios`
- `GET /api/usuarios`
- `GET /api/usuarios/{id}`

### Producto

- `POST /api/productos`
- `GET /api/productos`
- `GET /api/productos/{id}`

### Factura

- `POST /api/facturas`
- `GET /api/facturas`
- `GET /api/facturas/{id}`

### Detalle Factura

- `POST /api/detalles`
- `GET /api/detalles`
- `GET /api/detalles/factura/{idFactura}`

## 8) JSON de prueba (Postman)

### Crear usuario

```json
{
  "nombre": "Ivan Dario",
  "correo": "ivan@email.com",
  "password": "123456",
  "estado": true
}
```

### Crear producto

```json
{
  "nombreProducto": "Mouse",
  "precio": 35000,
  "stock": 10,
  "estado": true
}
```

### Crear factura

```json
{
  "idUsuario": 1,
  "estado": "GENERADA"
}
```

### Crear detalle

```json
{
  "idFactura": 1,
  "idProducto": 1,
  "cantidad": 2
}
```

## 9) Reglas de negocio implementadas

1. No se crea factura si el usuario no existe.
2. No se crea detalle si la factura no existe.
3. No se crea detalle si el producto no existe.
4. Cantidad mayor que 0.
5. Stock no negativo.
6. Precio no negativo.
7. `subtotal = cantidad * precioUnitario`.
8. Total de factura = suma de subtotales.
9. Al agregar detalle se recalcula total automáticamente.
10. Se valida stock suficiente.
11. Al registrar detalle se descuenta stock del producto.

## 10) Manejo de errores

Se implementó:

- `ResourceNotFoundException`
- `BadRequestException`
- `GlobalExceptionHandler` (`@RestControllerAdvice`)

Formato JSON de error:

```json
{
  "timestamp": "2026-04-15T00:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Mensaje de validación",
  "path": "/api/detalles"
}
```
