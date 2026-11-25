# Laboratorio 10: Docker, SonarQube y MySQL con Spring Boot

Proyecto del curso Programación III basado en arquitectura hexagonal, Spring Boot, MySQL 8.4, Docker Compose, JUnit 5, JaCoCo y SonarQube Community Build.

## Estructura del repositorio

- `compose.yaml`: servicios locales de MySQL 8.4 (`127.0.0.1:3307`) y SonarQube Community (`127.0.0.1:9000`) con H2 integrado.
- `.env.example`: plantilla de variables de entorno sin credenciales reales.
- `ms-pedidos/`: microservicio Spring Boot (Java 21, Maven) bajo arquitectura hexagonal con persistencia JPA en MySQL, validación REST, pruebas unitarias con JUnit 5, cobertura con JaCoCo y `Dockerfile`.
- `.github/workflows/maven.yml`: compilación y pruebas unitarias automatizadas con GitHub Actions.

## Uso rápido

1. Copiar `.env.example` a `.env` y definir contraseñas propias.
2. Levantar los contenedores:
   ```powershell
   docker compose up -d
   ```
3. Ejecutar pruebas y reporte JaCoCo:
   ```powershell
   cd ms-pedidos
   .\mvnw.cmd clean verify
   ```
4. Iniciar el microservicio con las variables `DB_URL`, `DB_USER` y `DB_PASSWORD`:
   ```powershell
   $env:DB_URL = "jdbc:mysql://localhost:3307/bd_pedidos"
   $env:DB_USER = "pedidos_app"
   $env:DB_PASSWORD = Read-Host "Clave de pedidos_app"
   .\mvnw.cmd spring-boot:run
   ```
