# Smart Clinic Management System

A capstone-ready reference implementation with a Spring Boot REST API, MySQL persistence,
MongoDB prescription storage, JWT authentication, three role-based browser portals,
Docker packaging, and GitHub Actions CI.

## Stack
- Java 17, Spring Boot 3.3, Spring Data JPA, Bean Validation, Spring Security crypto
- MySQL 8, MongoDB
- HTML/CSS/vanilla JavaScript
- Maven, Docker, GitHub Actions

## Quick start
1. Install Java 17+, Maven (or use `./mvnw` after generating a Maven wrapper), MySQL 8,
   MongoDB 6+, and Docker (optional).
2. Create a MySQL database and run `database/schema-design.sql`, then
   `database/sample-data.sql`, then `database/stored-procedures.sql`.
3. Configure environment variables (see `.env.example`).
4. From `backend/`, run `mvn spring-boot:run`.
5. Serve `frontend/` using a local static server, e.g. `python3 -m http.server 5500`.
6. Open `http://localhost:5500/index.html`.

## Demo users
The schema seed inserts demo users with BCrypt hashes for password `Clinic@123`.
Use the login page and choose the role matching the account. Demo credentials:
- Admin: `admin@smartclinic.test`
- Doctor: `doctor@smartclinic.test`
- Patient: `patient@smartclinic.test`

For a production deployment, replace the demo secret, configure HTTPS, use managed
secrets, add rate limiting, audit logging, email verification, and stronger account
recovery controls.

## API overview
- `POST /api/auth/login`
- `GET /api/doctors`
- `GET /api/doctors/availability?doctorId=1&date=2026-12-23`
- `POST /api/doctors` (ADMIN)
- `GET /api/appointments/doctor/{doctorId}?date=2026-12-23`
- `GET /api/appointments/patient` (PATIENT)
- `POST /api/appointments` (PATIENT)
- `POST /api/prescriptions` (DOCTOR)

All protected endpoints use `Authorization: Bearer <JWT>`.

## Assessment mapping
See `docs/ASSESSMENT_26_QUESTIONS.md` for the exact file/link and evidence checklist.
See `docs/USER_STORIES.md`, `database/schema-design.sql`, and `docs/ARCHITECTURE.md`.

## Notes
This repository is a starter implementation intended to be run and verified in your local
environment. The source includes the required capstone classes and scripts. You must run
the database, app, screenshots, curl commands, and CI in your own environment before
submitting evidence. Do not submit fabricated screenshots or command output.
