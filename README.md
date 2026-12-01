# BiblioADSO - Sistema de Gestión de Biblioteca Digital

Proyecto formativo SENA ADSO (Ficha 3293664) — Contenerización con Docker, Orquestación con Docker Compose (Django + MySQL 8.4 + phpMyAdmin) e Integración Continua con Jenkins y GitHub.

## Autor
- David Santiago Gil Cifuentes

## Estructura del Proyecto
- `biblio_core/`: Configuración principal de Django y conexión a MySQL con PyMySQL.
- `catalogo/`: Aplicación con el modelo `Libro`, panel administrativo y API REST `/api/libros/`.
- `Dockerfile`: Construcción Multi-Stage optimizada (`python:3.12` -> `python:3.12-slim`).
- `docker-compose.yml`: Orquestación de servicios `db`, `web` y `phpmyadmin`.
- `entrypoint.sh`: Automatización de migraciones, recolección de estáticos y arranque con Gunicorn.

## Integración Continua (CI)
- Validación automática configurada en Jenkins con Poll SCM (`*/2 * * * *`) sobre la rama `main`.

hola
g