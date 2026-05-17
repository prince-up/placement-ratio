# Smart Placement Management System

Smart Placement Management System is a full-stack college placement portal built with Spring Boot, React, PostgreSQL, JWT security, Hibernate/JPA, Tailwind CSS, WebSockets, analytics, and Docker deployment.

## What It Covers

- Student, company, and admin authentication with role-based access control
- Student profiles, resume upload, eligibility checks, job applications, OA tracking, interviews, notifications, and leaderboard ranking
- Company job posting, shortlist flow, interview scheduling, and recruiter dashboards
- Admin analytics, approvals, placement statistics, exports, and announcements
- AI-style resume scoring and skill-gap suggestions
- Deployment-ready backend and frontend containers with PostgreSQL

## Monorepo Layout

- [backend/](backend) Spring Boot API
- [frontend/](frontend) React + Tailwind UI
- [docs/](docs) API, schema, deployment, resume, interview prep, and Postman notes
- [docker-compose.yml](docker-compose.yml) local stack
- [.env.example](.env.example) environment template

## Quick Start

1. Copy [.env.example](.env.example) to `.env` and fill the secrets.
2. Start PostgreSQL or run `docker compose up --build`.
3. Run the backend from [backend/](backend) with Maven.
4. Run the frontend from [frontend/](frontend) with Vite.

## Documentation

- [API documentation](docs/api-documentation.md)
- [Database schema](docs/database-schema.sql)
- [Deployment guide](docs/deployment-guide.md)
- [Resume description](docs/resume-description.md)
- [Interview questions](docs/interview-questions.md)
- [Postman guide](docs/postman-guide.md)

## Notes

- Backend compile verified with Maven.
- Frontend production build verified with Vite.
- Docker support is included for local deployment.
