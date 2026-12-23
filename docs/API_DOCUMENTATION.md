# API examples

## Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"email":"patient@smartclinic.test","password":"Clinic@123","role":"PATIENT"}'
```
Copy `data.token` from the response:
```bash
TOKEN='paste-token-here'
curl http://localhost:8080/api/doctors
curl -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/appointments/patient
curl -H "Authorization: Bearer $TOKEN" \
 'http://localhost:8080/api/doctors/availability?specialty=Cardiology&date=2026-12-23'
```

## Booking
```bash
curl -X POST http://localhost:8080/api/appointments \
 -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' \
 -d '{"doctorId":1,"appointmentTime":"2026-12-24T09:00:00","reason":"Consultation"}'
```
