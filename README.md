# Login con Auth0 + Spring Boot + Docker

Proyecto base para autenticacion con Auth0 usando OAuth2/OIDC en Spring Boot.

## 1) Configurar Auth0

En Auth0 crea una aplicacion de tipo **Regular Web Application** y configura:

- Allowed Callback URLs:
  - `http://localhost:8080/login/oauth2/code/auth0`
  - `http://127.0.0.1:8080/login/oauth2/code/auth0` (opcional, por si abres con 127.0.0.1)
- Allowed Logout URLs:
  - `http://localhost:8080/public`
  - `http://127.0.0.1:8080/public` (opcional)
- Allowed Web Origins:
  - `http://localhost:8080`
  - `http://127.0.0.1:8080` (opcional)

## 2) Variables de entorno

Copia el ejemplo y completa valores reales:

```bash
cp .env.example .env
```

Variables requeridas:

- `AUTH0_DOMAIN` (ejemplo: `mi-tenant.us.auth0.com`)
- `AUTH0_CLIENT_ID`
- `AUTH0_CLIENT_SECRET`
- `APP_BASE_URL` (ejemplo: `http://localhost:8080`)

## 3) Levantar con Docker

```bash
docker compose up --build
```

Abrir:

- Publico: `http://localhost:8080/public`
- Protegido: `http://localhost:8080/`
- API de usuario autenticado: `http://localhost:8080/api/me`

## 4) Ejecutar sin Docker (opcional)

```bash
export AUTH0_DOMAIN=mi-tenant.us.auth0.com
export AUTH0_CLIENT_ID=xxxxx
export AUTH0_CLIENT_SECRET=xxxxx
export APP_BASE_URL=http://localhost:8080
mvn spring-boot:run
```

## Diagnostico rapido de Callback URL mismatch

Si ves `Callback URL mismatch`, revisa esto:

1. La URL en Auth0 debe coincidir exactamente con `redirect_uri` (incluyendo protocolo, host, puerto y path).
2. Si usas `localhost`, no equivale a `127.0.0.1`; agrega ambas si alternas.
3. Si cambias el puerto (ej. `8081`), agrega esa URL en Auth0 y ajusta `APP_BASE_URL`.
4. En Auth0, el tipo de app debe ser **Regular Web Application**.

## Estructura

- `src/main/java/com/example/auth0login/config/SecurityConfig.java`: seguridad y login OIDC.
- `src/main/java/com/example/auth0login/controller/HomeController.java`: rutas publica, protegida y API.
- `docker-compose.yml` + `Dockerfile`: despliegue en contenedor.
