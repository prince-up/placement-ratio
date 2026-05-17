# Postman Guide

Create a collection with these folders:
- Auth
- Students
- Companies
- Jobs
- Applications
- Interviews
- Resume AI
- Analytics
- Notifications
- Admin

## Authentication Flow
1. Register or login through `/api/auth/login`.
2. Save the returned JWT token as a collection variable.
3. Send the header `Authorization: Bearer {{token}}` on protected requests.

## Example Variables
- `baseUrl = http://localhost:8080/api`
- `token = <jwt from login>`

## Useful Requests
- `GET {{baseUrl}}/jobs`
- `GET {{baseUrl}}/student/profile`
- `POST {{baseUrl}}/student/resume/upload`
- `GET {{baseUrl}}/analytics/summary`
- `GET {{baseUrl}}/admin/reports/pdf`
