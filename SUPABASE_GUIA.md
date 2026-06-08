# Guía de configuración en Supabase

Esta guía explica paso a paso qué debe hacer el compañero para dejar lista la base de datos del proyecto en Supabase.

---

## ¿Qué es Supabase?

Supabase es un servicio gratuito en la nube que nos permite tener una base de datos PostgreSQL sin instalar nada en el computador. Es como tener una "hoja de cálculo en internet" pero mucho más poderosa, donde el sistema guardará toda la información de usuarios, vehículos e ingresos.

---

## Paso 1 — Crear una cuenta en Supabase

1. Ir a la página: **https://supabase.com**
2. Hacer clic en **"Start your project"** (o "Sign Up").
3. Registrarse con una cuenta de GitHub o con correo electrónico.
4. Confirmar el correo si pide hacerlo.

---

## Paso 2 — Crear un nuevo proyecto

1. Una vez dentro del panel de Supabase, hacer clic en **"New Project"**.
2. Llenar los campos:
   - **Name:** `parking-uptc` (o el nombre que quieran)
   - **Database Password:** inventar una contraseña segura y **ANOTARLA**, la van a necesitar después. Por ejemplo: `Parking2026!`
   - **Region:** seleccionar **South America (São Paulo)** para que sea más rápido desde Colombia.
3. Hacer clic en **"Create new project"**.
4. Esperar 1 o 2 minutos mientras Supabase configura todo automáticamente.

---

## Paso 3 — Obtener los datos de conexión

Una vez creado el proyecto:

1. En el menú de la izquierda, hacer clic en **"Project Settings"** (ícono de engranaje ⚙️).
2. Luego hacer clic en **"Database"**.
3. Bajar hasta encontrar la sección **"Connection string"**.
4. Seleccionar la pestaña **"URI"**.
5. Copiar la URL que aparece. Se ve algo así:

```
postgresql://postgres:[TU-PASSWORD]@db.xxxxxxxxxxxx.supabase.co:5432/postgres
```

6. **Reemplazar `[TU-PASSWORD]`** por la contraseña que escribiste en el Paso 2.

> Guardar esa URL completa, es la que se necesita para conectar el backend con la base de datos.

---

## Paso 4 — Configurar las variables de entorno del backend

En la carpeta `parking-backend`, hay un archivo llamado `.env.example`. El compañero debe:

1. Crear una copia de ese archivo y nombrarla **`.env`** (sin el ".example").
2. Abrir el archivo `.env` y reemplazar los valores con los datos reales:

```
DB_URL=postgresql://postgres:TU_PASSWORD@db.xxxxxxxxxxxx.supabase.co:5432/postgres
DB_USERNAME=postgres
DB_PASSWORD=TU_PASSWORD

JWT_SECRET=cualquier_texto_largo_y_aleatorio_de_al_menos_50_caracteres
JWT_EXPIRATION=86400000

PARKING_CAPACIDAD=300

CORS_ORIGINS=http://localhost:5173

PORT=8080
```

> El `JWT_SECRET` puede ser cualquier texto largo. Por ejemplo: `parking_uptc_secreto_2026_boyaca_colombia_seguro`

---

## Paso 5 — Verificar que todo funciona

Las tablas de la base de datos **se crean solas automáticamente** cuando el backend se inicia por primera vez. No hay que crear nada manualmente en Supabase.

Para verificar que las tablas se crearon:
1. En el panel de Supabase, ir a **"Table Editor"** en el menú de la izquierda.
2. Después de correr el backend por primera vez, deberían aparecer las tablas:
   - `usuarios`
   - `vehiculos`
   - `porteros`
   - `movimientos_vehiculares`

---

## Resumen de lo que necesitas anotar

| Dato | Dónde encontrarlo |
|------|-------------------|
| URL de conexión | Project Settings > Database > Connection string > URI |
| Usuario de la BD | Siempre es `postgres` en Supabase |
| Contraseña de la BD | La que pusiste al crear el proyecto |

---

## Notas importantes

- La capa gratuita de Supabase tiene un límite de **500 MB** de almacenamiento, más que suficiente para este proyecto.
- Si el proyecto en Supabase lleva más de **1 semana sin actividad**, se puede pausar automáticamente. Solo hay que reactivarlo desde el panel.
- **Nunca compartir la contraseña ni la URL de conexión** en repositorios públicos de GitHub.
