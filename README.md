# Act11 – Spring Boot MVC (Actividad 11)

Proyecto de la actividad 11 (Java avanzada) usando Spring Boot 3 y Java 21. Incluye funcionalidades avanzadas de Spring MVC: manejo de formularios, validación de datos y manejo de sesiones con vistas Thymeleaf.

## Requisitos
- `Java 21` (OpenJDK u Oracle JDK). Verifica con `java -version`.
- Maven no es necesario: el proyecto usa el wrapper `mvnw`.

## Ejecutar el proyecto
- Desde la carpeta del proyecto: `/Users/nietzshn/Downloads/act11`
- Dar permisos al wrapper si hace falta: `chmod +x mvnw`
- Iniciar: `./mvnw spring-boot:run`
- La aplicación corre en `http://localhost:8081/` (puerto configurado en `src/main/resources/application.properties`).

### Compilar y ejecutar como JAR
- Compilar: `./mvnw clean package`
- Ejecutar: `java -jar target/*.jar`

## Funcionalidades avanzadas (Spring MVC)
- Manejo de formularios (Thymeleaf):
  - Vista `GET /register` con formulario enlazado a un objeto `UserForm`.
  - Envío `POST /register` para procesar y validar datos.
- Validación de datos (Jakarta Validation):
  - `UserForm` usa anotaciones `@NotBlank`, `@Email`, `@Size`.
  - Errores se muestran en la vista con `th:errors` por campo.
- Manejo de sesiones (HttpSession):
  - Al registrarse, se guarda el usuario en sesión.
  - Dashboard `GET /dashboard` lee los datos de sesión.
  - Contador de sesión con `POST /counter/increment` que persiste mientras dure la sesión.

## Rutas principales
- `GET /` – Página de inicio con navegación del proyecto.
- `GET /register` – Formulario de registro.
- `POST /register` – Procesa el formulario y valida datos.
- `GET /dashboard` – Muestra información del usuario y el contador de sesión.
- `POST /counter/increment` – Incrementa el contador de sesión.
- `GET /hello` – Endpoint de ejemplo que responde “Hello {name}!”.

### Ejemplos rápidos
- `curl "http://localhost:8081/hello?name=Nicholas"`
- Visitar `http://localhost:8081/register` y completar el formulario.
- Luego `http://localhost:8081/dashboard` para ver datos y el contador.

## Estructura del proyecto
- Código Java: `src/main/java/com/java/act11`
  - Controladores: `controller/`
    - `HomeController` – Página de inicio (`/`).
    - `UserController` – Registro, dashboard y contador.
  - Modelos: `model/`
    - `UserForm` – DTO con validaciones.
- Vistas Thymeleaf: `src/main/resources/templates/`
  - `index.html` – Página de inicio.
  - `register.html` – Formulario con mensajes de error.
  - `dashboard.html` – Datos de sesión y contador.
- Configuración:
  - `src/main/resources/application.properties` – `server.port=8081`.
- Dependencias (en `pom.xml`):
  - `spring-boot-starter-web`
  - `spring-boot-starter-thymeleaf`
  - `spring-boot-starter-validation`

## Cambiar el puerto
- Edita `src/main/resources/application.properties` y ajusta:
  - `server.port=8081` → por ejemplo `server.port=8080`

## Pruebas
- Ejecutar pruebas: `./mvnw test`

## Notas
- Si el puerto está ocupado, ver el proceso: `lsof -nP -iTCP:8080 -sTCP:LISTEN` y terminarlo con `kill -9 <PID>`.
- Proyecto preparado para ampliarse con validaciones personalizadas y persistencia a BD si se requiere.