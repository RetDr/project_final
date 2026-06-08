# Sistema de Gestión de Ingreso Vehicular para Parqueadero Universitario

## 1. Introducción

### 1.1 Descripción General

Actualmente la universidad no dispone de un sistema centralizado para controlar el ingreso y salida de vehículos en sus parqueaderos. Esta situación dificulta conocer la disponibilidad de espacios, identificar rápidamente a los propietarios de los vehículos y mantener un historial confiable de los movimientos realizados.

El presente proyecto propone una aplicación web que permita registrar propietarios y vehículos, así como controlar el ingreso y salida de automóviles y motocicletas mediante el registro de placas realizado por el personal de portería.

### 1.2 Objetivo General

Desarrollar una aplicación web para la gestión y control de acceso vehicular al parqueadero universitario.

### 1.3 Objetivos Específicos

* Centralizar la información de propietarios y vehículos.
* Registrar ingresos y salidas de vehículos.
* Facilitar la identificación de propietarios en situaciones de emergencia.
* Mantener un historial de movimientos vehiculares.
* Conocer en tiempo real la ocupación del parqueadero.
* Implementar mecanismos básicos de seguridad y autenticación.

---

# 2. Alcance

El sistema permitirá:

* Registrar usuarios asociados a la comunidad universitaria.
* Registrar uno o varios vehículos por usuario.
* Consultar vehículos registrados.
* Registrar ingresos y salidas mediante la placa.
* Registrar vehículos invitados.
* Consultar propietarios de vehículos.
* Visualizar la ocupación actual del parqueadero.
* Gestionar el acceso de porteros mediante autenticación.

No se contempla inicialmente:

* Reserva de espacios.
* Reconocimiento automático de placas.
* Integración con cámaras.
* Notificaciones automáticas.

---

# 3. Requisitos Funcionales

## RF-01 Registro de Usuarios

El sistema deberá permitir registrar usuarios mediante:

* Código institucional.
* Nombre completo.
* Documento de identidad.
* Correo institucional.
* Teléfono.

---

## RF-02 Registro de Vehículos

El sistema deberá permitir asociar uno o varios vehículos a un usuario.

Datos mínimos:

* Placa.
* Marca.
* Modelo.
* Color.
* Tipo de vehículo.

---

## RF-03 Consulta de Vehículos

El sistema deberá permitir buscar vehículos por placa.

---

## RF-04 Consulta de Propietario

El sistema deberá permitir consultar la información del propietario de un vehículo.

---

## RF-05 Registro de Ingreso

El portero podrá registrar el ingreso de un vehículo mediante la placa.

El sistema registrará automáticamente:

* Fecha.
* Hora.
* Vehículo.
* Portero responsable.

---

## RF-06 Registro de Salida

El portero podrá registrar la salida de un vehículo mediante la placa.

El sistema registrará automáticamente:

* Fecha.
* Hora.
* Vehículo.
* Portero responsable.

---

## RF-07 Registro de Vehículos Invitados

Si una placa no se encuentra registrada, el sistema permitirá registrar el vehículo como invitado.

---

## RF-08 Consulta de Ocupación

El sistema mostrará:

* Capacidad total.
* Espacios ocupados.
* Espacios disponibles.

---

## RF-09 Historial de Movimientos

El sistema almacenará todos los ingresos y salidas realizados.

---

## RF-10 Autenticación de Porteros

Solo los porteros autorizados podrán acceder al módulo de control vehicular.

---

# 4. Requisitos No Funcionales

## RNF-01 Seguridad

Las rutas administrativas estarán protegidas mediante JWT.

---

## RNF-02 Disponibilidad

El sistema deberá estar desplegado en la nube y disponible 24/7.

---

## RNF-03 Rendimiento

Las consultas de vehículos deberán responder en menos de 2 segundos.

---

## RNF-04 Integridad

No podrán existir vehículos con placas duplicadas.

---

## RNF-05 Mantenibilidad

El sistema deberá seguir una arquitectura desacoplada basada en capas.

---

## RNF-06 Escalabilidad

La arquitectura deberá permitir la incorporación de nuevos módulos sin afectar los existentes.

---

## RNF-07 Usabilidad

Las operaciones de ingreso y salida deberán realizarse con la menor cantidad posible de interacciones.

---

# 5. Actores

## Usuario Universitario

Persona que registra su información y vehículos en el sistema.

## Portero

Responsable de registrar ingresos, salidas y realizar consultas.

## Administrador

Responsable de gestionar cuentas de porteros y parámetros del sistema.

---

# 6. Casos de Uso

## CU-01 Registrar Usuario

Actor: Usuario Universitario

Permite registrar la información personal del propietario.

---

## CU-02 Registrar Vehículo

Actor: Usuario Universitario

Permite asociar uno o varios vehículos al usuario.

---

## CU-03 Iniciar Sesión

Actor: Portero

Permite acceder al sistema mediante credenciales.

---

## CU-04 Registrar Ingreso

Actor: Portero

Permite registrar el ingreso de un vehículo.

---

## CU-05 Registrar Salida

Actor: Portero

Permite registrar la salida de un vehículo.

---

## CU-06 Consultar Vehículo

Actor: Portero

Permite consultar la información asociada a una placa.

---

## CU-07 Consultar Propietario

Actor: Portero

Permite visualizar la información del propietario.

---

## CU-08 Consultar Ocupación

Actor: Portero

Permite visualizar el estado actual del parqueadero.

---

# 7. Arquitectura del Sistema

Se implementará una arquitectura de tres capas.

```text
Frontend React
        |
REST API
        |
Spring Boot
        |
PostgreSQL
```

## Capas

### Presentación

* React
* Bootstrap
* Axios

Responsable de la interacción con los usuarios.

### Lógica de Negocio

* Spring Boot
* Services
* DTOs

Responsable de las reglas del negocio.

### Persistencia

* Spring Data JPA
* PostgreSQL

Responsable del almacenamiento de información.

---

# 8. Arquitectura 4+1

La arquitectura 4+1 permite describir el sistema desde diferentes perspectivas.

## 8.1 Vista de Casos de Uso (+1)

Representa los requerimientos funcionales principales.

### Actores

* Usuario Universitario
* Portero
* Administrador

### Casos de Uso Principales

* Registrar Usuario
* Registrar Vehículo
* Iniciar Sesión
* Registrar Ingreso
* Registrar Salida
* Consultar Vehículo
* Consultar Propietario
* Consultar Ocupación

---

## 8.2 Vista Lógica

Describe la estructura conceptual del sistema.

### Entidades Principales

#### Usuario

```text
Usuario
- id
- codigoInstitucional
- nombreCompleto
- documento
- correoInstitucional
- telefono
```

#### Vehiculo

```text
Vehiculo
- id
- placa
- marca
- modelo
- color
- tipo
- esInvitado
```

#### MovimientoVehicular

```text
MovimientoVehicular
- id
- fechaHoraIngreso
- fechaHoraSalida
- estado
```

#### Portero

```text
Portero
- id
- nombre
- correo
- password
```

### Relaciones

```text
Usuario 1 ------ N Vehiculo

Vehiculo 1 ------ N MovimientoVehicular

Portero 1 ------ N MovimientoVehicular
```

---

## 8.3 Vista de Desarrollo

Describe la organización del código.

```text
src
│
├── controller
├── service
├── repository
├── entity
├── dto
├── security
├── config
├── exception
└── util
```

### Responsabilidades

#### Controller

Expone endpoints REST.

#### Service

Implementa reglas de negocio.

#### Repository

Acceso a datos mediante JPA.

#### DTO

Transferencia de datos entre capas.

#### Security

Autenticación y autorización.

---

## 8.4 Vista de Procesos

Describe la interacción entre componentes durante la ejecución.

### Registro de Ingreso

```text
Portero
   |
Frontend
   |
API REST
   |
Servicio de Movimientos
   |
Repositorio
   |
Base de Datos
```

### Flujo

1. El portero ingresa una placa.
2. El sistema busca el vehículo.
3. Se registra la fecha y hora.
4. Se crea un movimiento activo.
5. Se actualiza la ocupación.

---

## 8.5 Vista Física (Despliegue)

Describe dónde se ejecutará el sistema.

```text
Usuario/Portero
        |
Internet
        |
Frontend (Vercel)
        |
Backend (Render)
        |
PostgreSQL (Neon)
```

### Componentes

#### Frontend

* React
* Vercel

#### Backend

* Spring Boot
* Render

#### Base de Datos

* PostgreSQL
* Neon

---

# 9. Modelo de Datos

## Usuario

* id
* codigoInstitucional
* nombreCompleto
* documento
* correoInstitucional
* telefono

---

## Vehiculo

* id
* placa
* marca
* modelo
* color
* tipo
* esInvitado

---

## MovimientoVehicular

* id
* fechaHoraIngreso
* fechaHoraSalida
* estado

---

## Portero

* id
* nombre
* correo
* password
* activo

---

# 10. DTOs

## Usuario

```text
UsuarioRequestDTO
UsuarioResponseDTO
```

## Vehículo

```text
VehiculoRequestDTO
VehiculoResponseDTO
```

## Movimiento

```text
IngresoVehiculoDTO
SalidaVehiculoDTO
MovimientoVehicularDTO
```

## Autenticación

```text
LoginRequestDTO
LoginResponseDTO
```

---

# 11. Tecnologías

## Backend

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* Hibernate
* JWT

## Frontend

* React
* React Router
* Axios
* Bootstrap

## Base de Datos

* PostgreSQL

## Despliegue

* Vercel
* Render
* Supabase

Deja el .env para confifigurar las variables de entorno necesarias para la conexión a la base de datos y otros parámetros sensibles como las credenciales de acceso y despliegue.

---

# 12. Mejoras Futuras

* Reconocimiento automático de placas.
* Integración con cámaras de seguridad.
* Notificaciones por correo.
* Dashboard estadístico avanzado.
* Aplicación móvil.
* Reserva de espacios.
* Integración con sistemas institucionales.
* Generación de reportes PDF.
* Control de acceso mediante QR.

```
```


# 13. Diseño de Interfaz de Usuario

## 13.1 Principios de Diseño

La interfaz será desarrollada bajo los siguientes principios:

* Simplicidad de uso.
* Mínima cantidad de clics para registrar ingresos y salidas.
* Diseño responsivo para dispositivos móviles y computadores.
* Retroalimentación visual inmediata para las operaciones realizadas.
* Navegación intuitiva.

---

## 13.2 Pantalla de Inicio

### Objetivo

Permitir a los usuarios universitarios registrar sus datos y vehículos.

### Componentes

* Encabezado institucional.
* Información general del sistema.
* Botón "Registrar Usuario".
* Botón "Registrar Vehículo".

### Mockup Conceptual

```text
+----------------------------------+
| Sistema de Parqueadero           |
+----------------------------------+
|                                  |
| Registre su información para     |
| agilizar el ingreso al campus    |
|                                  |
| [Registrar Usuario]              |
| [Registrar Vehículo]             |
|                                  |
+----------------------------------+
```

---

## 13.3 Registro de Usuario

### Campos

* Código institucional.
* Nombre completo.
* Documento.
* Correo institucional.
* Teléfono.

### Acciones

* Guardar.
* Limpiar formulario.

---

## 13.4 Registro de Vehículo

### Campos

* Placa.
* Marca.
* Modelo.
* Color.
* Tipo de vehículo.
* Propietario.

### Acciones

* Registrar vehículo.

---

## 13.5 Inicio de Sesión para Porteros

### Campos

* Correo.
* Contraseña.

### Acciones

* Iniciar sesión.

### Mockup Conceptual

```text
+--------------------------+
| Inicio de Sesión         |
+--------------------------+
| Correo                   |
| [____________________]   |
|                          |
| Contraseña              |
| [____________________]   |
|                          |
| [Ingresar]              |
+--------------------------+
```

---

## 13.6 Dashboard de Portería

### Objetivo

Permitir visualizar el estado general del parqueadero.

### Información mostrada

* Espacios totales.
* Espacios ocupados.
* Espacios disponibles.
* Ingresos recientes.

### Mockup Conceptual

```text
+-----------------------------------+
| Dashboard                         |
+-----------------------------------+
| Total: 300                        |
| Ocupados: 185                     |
| Disponibles: 115                  |
+-----------------------------------+
| Últimos ingresos                  |
|                                   |
| ABC123 - 08:05 AM                |
| XYZ456 - 08:12 AM                |
+-----------------------------------+
```

---

## 13.7 Registro de Ingreso y Salida

### Objetivo

Permitir registrar movimientos de manera rápida.

### Campos

* Placa.

### Acciones

* Registrar ingreso.
* Registrar salida.

### Mockup Conceptual

```text
+-----------------------------------+
| Control de Acceso                 |
+-----------------------------------+
| Placa                             |
| [____________________]            |
|                                   |
| [Registrar Ingreso]               |
| [Registrar Salida]                |
+-----------------------------------+
```

---

## 13.8 Consulta de Vehículo

### Objetivo

Permitir localizar información de un vehículo.

### Búsqueda

* Por placa.

### Resultado

* Datos del vehículo.
* Datos del propietario.
* Estado actual.
* Último ingreso registrado.

### Mockup Conceptual

```text
+-----------------------------------+
| Consulta de Vehículo              |
+-----------------------------------+
| Placa                             |
| [ABC123___________] [Buscar]      |
+-----------------------------------+
| Propietario: Juan Pérez           |
| Teléfono: 3001234567              |
| Estado: Dentro del campus         |
| Último ingreso: 08:05 AM          |
+-----------------------------------+
```

---

## 13.9 Flujo de Navegación

```text
Inicio
 │
 ├── Registro Usuario
 │
 ├── Registro Vehículo
 │
 └── Login Portero
        │
        ├── Dashboard
        │
        ├── Control de Acceso
        │
        └── Consulta de Vehículos
```
