# Sistema Contable — Instrucciones de desarrollo

Este proyecto Spring Boot usa MySQL en producción/desarrollo y H2 en memoria para tests.

## Qué hice aquí
- Añadí dependencia H2 para que los tests usen una BD en memoria.
- Añadí `src/test/resources/application.properties` para que los tests no intenten conectar a MySQL.
- Añadí las instrucciones y un `docker-compose.yml` para levantar MySQL localmente.

## Levantar MySQL local (Docker)
Si tienes Docker instalado, puedes levantar una instancia de MySQL para desarrollo:

```powershell
# Desde la raíz del proyecto
docker compose up -d
# Espera unos segundos para que MySQL inicialice
```

El servicio expone el puerto `3306` y crea una base de datos `sistema_contable` y un usuario `appuser` con contraseña `secret` (cámbialos para producción).

## Configuración de Spring
- `src/main/resources/application.properties` por defecto apunta a MySQL en `localhost:3306`.
- Para desarrollo con el `docker-compose.yml` de este repo, activa el perfil `dev`:
- Si no tienes Docker o prefieres ejecutar la app sin MySQL, puedes usar el perfil `local` que arranca la aplicación con H2 en memoria.

Para desarrollo con el `docker-compose.yml` de este repo, activa el perfil `dev`:

```powershell
# Ejecutar la aplicación con el perfil dev
$env:SPRING_PROFILES_ACTIVE="dev"; .\mvnw.cmd spring-boot:run
```

Credenciales por defecto para el perfil `local` (H2):

Usuario: `admin`

Contraseña: `admin123`

_Estas credenciales solo deben usarse en desarrollo local._

- Los tests usan H2 y no requieren MySQL. Ejecuta:

```powershell
.\mvnw.cmd test
```

## Archivos añadidos
- `docker-compose.yml` — configura MySQL para desarrollo
- `README.md` — esta guía
- `src/test/resources/application.properties` — configura H2 en memoria para tests
- `src/main/resources/application-dev.properties` — ejemplo de configuración para perfil `dev`

## Notas y recomendaciones
- No uses credenciales por defecto en producción. Reemplaza con secretos o variables de entorno.
- Considera usar Flyway o Liquibase para migraciones en lugar de `ddl-auto`.
- Si los tests aún fallan en CI, asegúrate de que el perfil `test` esté activo o que H2 esté disponible.

Si quieres, puedo:
- Añadir `docker-compose.override.yml` para datos persistentes específicos.
- Configurar Flyway con migraciones iniciales.
- Crear un script de inicialización SQL en `src/main/resources/db`.

Dime qué quieres que agregue después.