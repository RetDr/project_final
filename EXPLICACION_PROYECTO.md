# Explicación del Proyecto — Sistema de Parqueadero UPTC

Este documento explica de forma sencilla qué se construyó, cómo está organizado y para qué sirve cada parte.

---

## ¿Qué es este proyecto?

Es una **aplicación web** que permite controlar quién entra y sale del parqueadero universitario. El portero puede registrar el ingreso y la salida de vehículos usando solo la placa, y el sistema lleva el registro automáticamente.

También permite que los estudiantes y docentes registren su información y sus vehículos para que el portero los identifique fácilmente.

---

## ¿Cómo está organizado?

El proyecto tiene **dos grandes partes** que trabajan juntas:

```
parking-backend/     ← El "cerebro" del sistema (Java / Spring Boot)
parking-frontend/    ← La "cara" del sistema (React / lo que se ve en el navegador)
```

Además hay una base de datos en la nube (Supabase / PostgreSQL) donde se guarda toda la información.

---

## Parte 1 — El Backend (`parking-backend/`)

El backend es el programa que corre "detrás de escena". El usuario no lo ve directamente, pero es el que guarda los datos, valida la información y aplica las reglas del negocio.

### ¿Qué archivos hay y para qué sirven?

#### `pom.xml`
Es como la "lista de ingredientes" del proyecto. Le dice a Java qué librerías externas necesita descargar para funcionar. Por ejemplo, aquí se declara que se usará Spring Boot, el sistema de seguridad JWT y la conexión a PostgreSQL.

---

#### Carpeta `entity/` — Los moldes de la información

Aquí se define **cómo se ve cada tipo de dato** que el sistema maneja. Es como diseñar los formularios en papel antes de llenarlos.

| Archivo | Qué representa |
|---------|---------------|
| `Usuario.java` | Un miembro de la comunidad universitaria con código, nombre, documento, correo y teléfono |
| `Vehiculo.java` | Un vehículo con placa, marca, modelo, color y tipo |
| `MovimientoVehicular.java` | Un registro de ingreso o salida: fecha, hora, vehículo y portero |
| `Portero.java` | La cuenta de un portero con correo y contraseña |
| `TipoVehiculo.java` | Lista de tipos posibles: automóvil, moto, camioneta, bicicleta |
| `EstadoMovimiento.java` | Si un vehículo está ACTIVO (adentro) o FINALIZADO (ya salió) |

---

#### Carpeta `repository/` — Los buscadores en la base de datos

Cada archivo en esta carpeta sabe cómo **buscar, guardar y consultar** un tipo de dato en la base de datos. No hay que escribir las consultas a mano, Spring Boot las genera automáticamente según el nombre del método.

Por ejemplo, `VehiculoRepository` tiene un método llamado `findByPlacaIgnoreCase` que busca un vehículo por placa sin importar si está en mayúsculas o minúsculas.

---

#### Carpeta `service/` — Las reglas del negocio

Aquí está la **lógica real** del sistema. Antes de guardar algo, el servicio verifica que sea correcto.

| Archivo | Qué hace |
|---------|---------|
| `UsuarioService.java` | Registra usuarios, verifica que no haya duplicados por código, documento o correo |
| `VehiculoService.java` | Registra vehículos, verifica que la placa no exista ya |
| `MovimientoService.java` | Registra ingresos y salidas, verifica que un vehículo no entre dos veces seguidas sin salir, y calcula la ocupación |
| `AuthService.java` | Verifica usuario y contraseña del portero y genera el token de acceso |
| `PorteroService.java` | Crea nuevas cuentas de portero con contraseña encriptada |

---

#### Carpeta `controller/` — Las puertas de entrada al sistema

Los controllers exponen los **puntos de acceso** (endpoints) que el frontend puede llamar. Son como las ventanillas de atención: el frontend "pide" algo y el controller lo recibe, lo procesa y responde.

| Archivo | Rutas que maneja |
|---------|-----------------|
| `AuthController.java` | `POST /api/auth/login` — iniciar sesión |
| `UsuarioController.java` | `POST /api/usuarios` — registrar usuario, `GET /api/usuarios` — listar |
| `VehiculoController.java` | `POST /api/vehiculos` — registrar vehículo, `GET /api/vehiculos/{placa}` — buscar |
| `MovimientoController.java` | Ingreso, salida, ocupación, historial |

---

#### Carpeta `security/` — El sistema de seguridad

Controla que solo los porteros autenticados puedan registrar ingresos y salidas.

Funciona con **JWT (JSON Web Token)**: cuando el portero inicia sesión, recibe una especie de "pase" digital. Ese pase se incluye en cada petición posterior para demostrar que ya se autenticó. Si el pase no es válido o no existe, el sistema bloquea el acceso.

| Archivo | Qué hace |
|---------|---------|
| `JwtUtil.java` | Crea y valida los tokens |
| `JwtFilter.java` | Revisa en cada petición si viene el token y si es válido |
| `SecurityConfig.java` | Define qué rutas son públicas y cuáles requieren autenticación |
| `UserDetailsServiceImpl.java` | Busca al portero en la base de datos durante el login |

---

#### Carpeta `exception/` — Manejo de errores

En lugar de que el sistema explote con un error feo, estas clases capturan los errores y devuelven mensajes claros en español. Por ejemplo: "La placa ya está registrada" o "El vehículo no tiene un ingreso activo".

---

#### Carpeta `config/`

| Archivo | Qué hace |
|---------|---------|
| `DataInitializer.java` | Al arrancar por primera vez, crea automáticamente un portero de prueba: `admin@uptc.edu.co` con contraseña `admin123` |

---

#### `application.properties`

Es el **archivo de configuración** del backend. Define cosas como el puerto donde corre, cómo conectarse a la base de datos y cuánto tiempo dura el token de sesión. Los valores reales (contraseñas, URL de la BD) se leen desde un archivo `.env` para no estar escritos directamente en el código.

---

## Parte 2 — El Frontend (`parking-frontend/`)

El frontend es **lo que ve el usuario en el navegador**. Está hecho en React y se comunica con el backend para guardar y obtener información.

### Páginas de la aplicación

#### Página de Inicio (`Home.jsx`)
La pantalla principal que cualquier persona puede ver. Tiene dos botones:
- **Registrar Usuario** — para que estudiantes/docentes dejen sus datos
- **Registrar Vehículo** — para asociar un vehículo a un usuario registrado

---

#### Registro de Usuario (`RegisterUser.jsx`)
Un formulario con los campos: código institucional, nombre completo, documento, correo y teléfono. Es de acceso público, no requiere contraseña.

---

#### Registro de Vehículo (`RegisterVehicle.jsx`)
Un formulario para registrar un vehículo con placa, marca, modelo, color, tipo y el ID del propietario. Si no se pone propietario, el vehículo queda como "invitado".

---

#### Inicio de Sesión (`Login.jsx`)
Solo para porteros. Se ingresa correo y contraseña. Si es correcto, el sistema guarda el "pase digital" (token) en el navegador y redirige al dashboard.

---

#### Dashboard (`Dashboard.jsx`)
La pantalla principal del portero. Muestra:
- Cuántos espacios hay en total, cuántos están ocupados y cuántos disponibles
- Una barra de progreso visual de la ocupación
- Los últimos 20 movimientos registrados

Se actualiza automáticamente cada 30 segundos.

---

#### Control de Acceso (`AccessControl.jsx`)
La pantalla más importante para el portero. Solo tiene un campo de texto para escribir la placa y dos botones: **Registrar Ingreso** y **Registrar Salida**.

Si la placa no está registrada en el sistema, se registra automáticamente como vehículo invitado. Si el vehículo ya está adentro y se intenta registrar de nuevo, el sistema avisa con un error.

---

#### Consulta de Vehículo (`VehicleQuery.jsx`)
El portero escribe una placa y el sistema muestra:
- Datos del vehículo
- Datos del propietario (nombre, teléfono, correo)
- Si está dentro o fuera del campus en este momento
- El historial completo de ingresos y salidas

---

### Archivos de soporte del frontend

| Archivo | Qué hace |
|---------|---------|
| `api/axios.js` | Configura las llamadas al backend. Automáticamente agrega el token de sesión a cada petición y redirige al login si el token expira |
| `context/AuthContext.jsx` | Guarda la información del portero que inició sesión y la comparte con todas las páginas |
| `components/ProtectedRoute.jsx` | Bloquea el acceso a las páginas del portero si no hay sesión activa, redirigiendo al login |
| `components/NavBar.jsx` | La barra de navegación superior. Muestra distintas opciones según si hay sesión o no |

---

## ¿Cómo se comunican las dos partes?

```
Navegador (Frontend React)
        |
        | "Quiero registrar un ingreso para la placa ABC123"
        |  → POST /api/movimientos/ingreso  + Token JWT
        ↓
Servidor (Backend Spring Boot)
        |
        | 1. Verifica el token
        | 2. Busca el vehículo en la base de datos
        | 3. Crea el registro de movimiento
        | 4. Responde con los datos del vehículo
        ↓
Base de datos (PostgreSQL en Supabase)
```

---

## Rutas que NO requieren contraseña (públicas)

- Página de inicio
- Formulario de registro de usuario
- Formulario de registro de vehículo
- Página de login

## Rutas que SÍ requieren haber iniciado sesión

- Dashboard
- Control de acceso (ingreso/salida)
- Consulta de vehículos

---

## Credenciales de prueba

Al iniciar el backend por primera vez, se crea automáticamente:

| Campo | Valor |
|-------|-------|
| Correo | `admin@uptc.edu.co` |
| Contraseña | `admin123` |

---

## Tecnologías usadas

| Tecnología | Para qué |
|-----------|---------|
| Java 21 + Spring Boot | El servidor / backend |
| Spring Security + JWT | La autenticación y seguridad |
| PostgreSQL + Supabase | La base de datos en la nube |
| React + Vite | La interfaz visual en el navegador |
| Bootstrap 5 | El diseño y los estilos visuales |
| Axios | Las llamadas del frontend al backend |
| Vercel | Para publicar el frontend en internet |
| Render | Para publicar el backend en internet |
