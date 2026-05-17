# API Documentation

Base URL: `/api`

## Auth
- `POST /auth/register` - register student, company, or admin
- `POST /auth/login` - login and receive JWT

## Students
- `GET /student/profile`
- `PUT /student/profile`
- `GET /student/jobs/eligible`
- `GET /student/applications`
- `POST /student/resume/upload`

## Companies
- `GET /company/profile`
- `POST /company/jobs`
- `GET /company/jobs`

## Jobs
- `GET /jobs`
- `GET /jobs/{id}`

## Applications
- `POST /applications/jobs/{jobId}`
- `GET /applications/me`
- `GET /applications/job/{jobId}`
- `POST /applications/{applicationId}/status?status=...`

## Interviews
- `POST /interviews`
- `GET /interviews`
- `GET /interviews/application/{applicationId}`

## Resume AI
- `POST /resume/analyze`

## Analytics
- `GET /analytics/summary`

## Notifications
- `GET /notifications/me`
- `PATCH /notifications/{id}/read`

## Leaderboard
- `GET /leaderboard`

## Admin
- `GET /admin/students`
- `GET /admin/companies`
- `GET /admin/analytics`
- `GET /admin/reports/excel`
- `GET /admin/reports/pdf`
- `POST /admin/announcements`

## Security
- Authorization header: `Bearer <jwt>`
- Roles: `ROLE_STUDENT`, `ROLE_COMPANY`, `ROLE_ADMIN`
- Passwords stored with BCrypt
