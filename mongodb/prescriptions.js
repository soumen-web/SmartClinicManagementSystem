// Run in mongosh after selecting the cms database.
use('cms');
db.createCollection('prescriptions');
db.prescriptions.createIndex({ appointmentId: 1 }, { unique: true });
db.prescriptions.createIndex({ patientId: 1, createdAt: -1 });
db.prescriptions.insertOne({
  appointmentId: 1,
  doctorId: 1,
  patientId: 1,
  diagnosis: "Routine follow-up",
  medicines: [{ name: "Example medicine", dosage: "As directed", duration: "5 days" }],
  advice: "Demo record only — replace with clinician-approved content.",
  createdAt: new Date()
});
