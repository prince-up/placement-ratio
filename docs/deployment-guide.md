# Deployment Guide

## Local Development
1. Copy `.env.example` to `.env` and update credentials.
2. Start PostgreSQL.
3. Run backend: `mvn spring-boot:run` from `backend/`.
4. Run frontend: `npm install` then `npm run dev` from `frontend/`.

## Docker
1. Build and run all services:
   ```bash
   docker compose up --build
   ```
2. Services:
   - Frontend: `http://localhost:3000`
   - Backend: `http://localhost:8080`
   - PostgreSQL: `localhost:5432`

## Render / AWS Notes
- Backend: deploy the Spring Boot jar as a web service.
- Frontend: deploy the Vite build to a static site or Nginx container.
- Database: use managed PostgreSQL.
- Set environment variables from `.env.example`.
- Ensure `JWT_SECRET` is a strong Base64-encoded value.
- Point `VITE_API_BASE_URL` to the backend URL.

## Recommended Environment Variables
- `POSTGRES_DB`
- `POSTGRES_USER`
- `POSTGRES_PASSWORD`
- `JWT_SECRET`
- `JWT_EXPIRATION_MS`
- `VITE_API_BASE_URL`
- `UPLOAD_DIR`
