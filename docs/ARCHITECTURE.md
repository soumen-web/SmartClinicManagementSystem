# Architecture

The project is organized as a small layered application suitable for a capstone:
- **Presentation:** role-based HTML/CSS/JavaScript portals.
- **API:** Spring MVC REST controllers with request validation and structured responses.
- **Application:** service classes implement booking, availability, and reporting rules.
- **Persistence:** Spring Data JPA repositories map users, doctors, patients, and appointments to MySQL.
- **Document storage:** Spring Data MongoDB stores prescriptions as documents.
- **Security:** JWT bearer tokens identify the caller; role checks protect write and private-read routes.
- **Delivery:** Docker multi-stage build and GitHub Actions Maven compile/test workflow.

## Main domain relationships
A Doctor has many Appointments. A Patient has many Appointments. Each Appointment belongs to one Doctor
and one Patient. A Prescription document references an appointment, doctor, and patient identifiers.
