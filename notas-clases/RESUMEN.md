# Resumen de clases atrasadas

> El código del proyecto es el del profesor (zip del 02/12). Mi versión anterior quedó en
> `Downloads\proyecto-springboot-k4 (version anterior).zip`.

## Lunes 30/11 – Práctica de refuerzo
- **DetalleVentaController**: CRUD de detalles. El controlador solo llama al servicio.
- **GlobalExceptionHandler** (repaso): 404 entidad no encontrada, 400 validaciones, 404 ruta inexistente, 400 JSON mal formado, 500 genérico.
- **Swagger / OpenAPI** (dependencia `springdoc-openapi-starter-webmvc-ui` 3.0.1)
  - UI en `http://localhost:8080/swagger-ui.html`
  - `config/OpenApiConfig`: título, versión y descripción.
  - Anotaciones: `@Tag`, `@Operation(summary, description)`, `@ApiResponses/@ApiResponse`, `@Schema(description, example)`.
  - La documentación **no afecta el código**; solo le explica al frontend cómo consumir la API.
  - **Tarea:** documentar las 3 APIs con sus respuestas.
- **@RequestParam** (filtros con `?`), diferente de `@PathVariable` (`/{id}`).

## Martes 01/12 – Spring Security + JWT
- Al agregar `spring-boot-starter-security` **todos** los endpoints quedan protegidos.
- Sesiones = celador que te recuerda; JWT = carnet que presentas en cada petición.
- JWT = `header.payload.firma` (HS256; subject = username, iat, exp). Solo quien tiene la **clave secreta** puede generar tokens válidos.
- Dependencias: `jjwt-api`, `jjwt-impl`, `jjwt-jackson` (0.11.5).
- Archivos: `config/JwtService` (`generateToken`, `validarToken`), `config/JwtFilter`, `config/SecurityConfig`, `auth/AuthController`.

### Correcciones al JwtFilter del profesor
El código del zip no funcionaba (todas las respuestas salían vacías, incluido el login):
1. Faltaba `SecurityContextHolder.getContext().setAuthentication(auth);`.
2. `chain.doFilter(request, response);` estaba dentro del `if`; debe ir al final, afuera.

## Tarea hecha: login contra la tabla `usuario`
- Tabla `usuario` (id, username único, password cifrada con BCrypt), en `db/schema.sql`.
- `POST /auth/registro?username=X&password=Y` crea el usuario (201).
- `POST /auth/login?username=admin&password=1234` devuelve el token (el usuario admin ya está registrado).
- Credenciales malas → 400 "Credenciales invalidas!".
- Piezas: `model/Usuario`, `repository/UsuarioRepository`, `service/UsuarioService` + `impl/UsuarioServiceImpl`, `PasswordEncoder` en `SecurityConfig`.

## Errores del código del profesor que se corrigieron
- `DetalleVentaController` estaba vacío → ahora tiene CRUD completo en `/api/detalle`.
- `VentaController` no tenía PUT ni DELETE → agregados (con `actualizar` y `eliminar` en `VentaService`).
  Una venta con detalles asociados no se puede borrar (igual que producto).
- `VentaRequestDto` tenía `@Id/@GeneratedValue` (son de entidades, no de DTOs) y `@NotEmpty` en un `BigDecimal`
  (crear venta fallaba) → se quitó el id y se usa `@NotNull`. También se quitó `v.setId(dto.id())` del `VentaMapper`.

## Frontend del profesor (`Downloads\frontend_poscampus`)
- Abrir la carpeta en VS Code → clic derecho en `index.html` → Open with Live Server (puerto 5500).
- `index.html`: login (`POST /auth/login` con JSON) y guarda el token en localStorage.
- `view/vistas.html` + `posibles_endpoints.js`: CRUD de productos enviando `Authorization: Bearer <token>`.
- Correcciones en `posibles_endpoints.js`: `return` en cada función, manejo de 204 al eliminar,
  mensajes de error reales del backend, 403 = sesión expirada, y se quitó el `alert("ENTRA")`.
- Backend: `ProductoRequestDto` ahora acepta precios de hasta 10 dígitos (antes 5).
- Login del profe actualizado: `auth/LoginRequest` (record) + `@RequestBody`, responde `{"token": "..."}`.

## SecurityConfig y OpenApiConfig actualizados (como los del profesor)
- `@EnableMethodSecurity` en `SecurityConfig`.
- **CORS**: bean `corsConfigurationSource` que permite a `http://127.0.0.1:5500` y `http://localhost:5500`
  (Live Server de VS Code) consumir la API con GET, PUT, DELETE, POST y OPTIONS. Se activa con `.cors(...)`.
- Swagger libre sin token: `/swagger-ui/**`, `/v3/api-docs/**`, `/swagger-ui.html`.
- `OpenApiConfig` con esquema `bearerAuth`: Swagger muestra el botón **Authorize** para pegar el token.
