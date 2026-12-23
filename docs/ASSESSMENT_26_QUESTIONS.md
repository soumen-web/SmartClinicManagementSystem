# Capstone submission checklist — 26 questions

Replace `YOUR_GITHUB_USERNAME` and `YOUR_REPOSITORY` in the links below after pushing the project.
The repository must be public if the assessment requires publicly accessible links.

| Q | Evidence / link | Project location |
|---|---|---|
| 1 | User stories / issues | `docs/USER_STORIES.md` (create GitHub Issues from these stories if the assessor explicitly requires Issues) |
| 2 | MySQL schema | `database/schema-design.sql` |
| 3 | Doctor entity | `backend/src/main/java/com/smartclinic/model/Doctor.java` |
| 4 | Appointment entity | `backend/src/main/java/com/smartclinic/model/Appointment.java` |
| 5 | Doctor controller | `backend/src/main/java/com/smartclinic/controller/DoctorController.java` |
| 6 | Appointment service | `backend/src/main/java/com/smartclinic/service/AppointmentService.java` |
| 7 | Prescription controller | `backend/src/main/java/com/smartclinic/controller/PrescriptionController.java` |
| 8 | Patient repository | `backend/src/main/java/com/smartclinic/repository/PatientRepository.java` |
| 9 | Token service | `backend/src/main/java/com/smartclinic/security/TokenService.java` |
| 10 | Doctor service | `backend/src/main/java/com/smartclinic/service/DoctorService.java` |
| 11 | Dockerfile | `backend/Dockerfile` |
| 12 | GitHub Actions workflow | `.github/workflows/maven.yml` |
| 13–15 | Admin / Doctor / Patient login screenshots | Capture each role login page after running frontend |
| 16 | Admin adding a doctor | Capture admin dashboard + add doctor form after successful POST |
| 17 | Patient finding a doctor | Capture patient dashboard search result |
| 18 | Doctor viewing appointments | Capture doctor dashboard appointment list |
| 19 | `SHOW TABLES;` output | Run against MySQL `cms` and capture terminal/client output |
| 20 | Exactly five Patient rows | Run `SELECT * FROM patients ORDER BY id LIMIT 5;` |
| 21 | Daily report procedure | `CALL GetDailyAppointmentReportByDoctor(CURDATE());` |
| 22 | Monthly most-patients procedure | `CALL GetDoctorWithMostPatientsByMonth(MONTH(CURDATE()), YEAR(CURDATE()));` |
| 23 | Yearly most-patients procedure | `CALL GetDoctorWithMostPatientsByYear(YEAR(CURDATE()));` |
| 24 | curl all doctors | `curl http://localhost:8080/api/doctors` |
| 25 | patient appointments | Login as patient, then GET `/api/appointments/patient` with bearer token |
| 26 | doctors by specialty and time | `curl 'http://localhost:8080/api/doctors/availability?specialty=Cardiology&date=2026-12-23'` with bearer token |

## GitHub permalink templates
- Issues: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/issues`
- Schema: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/database/schema-design.sql`
- Doctor: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/backend/src/main/java/com/smartclinic/model/Doctor.java`
- Appointment: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/backend/src/main/java/com/smartclinic/model/Appointment.java`
- DoctorController: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/backend/src/main/java/com/smartclinic/controller/DoctorController.java`
- AppointmentService: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/backend/src/main/java/com/smartclinic/service/AppointmentService.java`
- PrescriptionController: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/backend/src/main/java/com/smartclinic/controller/PrescriptionController.java`
- PatientRepository: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/backend/src/main/java/com/smartclinic/repository/PatientRepository.java`
- TokenService: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/backend/src/main/java/com/smartclinic/security/TokenService.java`
- DoctorService: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/backend/src/main/java/com/smartclinic/service/DoctorService.java`
- Dockerfile: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/backend/Dockerfile`
- Workflow: `https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY/blob/main/.github/workflows/maven.yml`

**Important:** GitHub Issues are separate from Markdown files. Create actual Issues using the role-based stories above if Q1 specifically asks for the Issues page. Do not claim the app or CI has run until verified locally.
