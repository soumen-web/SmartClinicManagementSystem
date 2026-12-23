package com.smartclinic.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant; import java.util.List;
@Document(collection="prescriptions")
public class Prescription {
 @Id private String id; private Long appointmentId; private Long doctorId; private Long patientId;
 private String diagnosis; private List<Medicine> medicines; private String advice; private Instant createdAt=Instant.now();
 public record Medicine(String name,String dosage,String duration){}
 public String getId(){return id;} public Long getAppointmentId(){return appointmentId;} public void setAppointmentId(Long v){appointmentId=v;}
 public Long getDoctorId(){return doctorId;} public void setDoctorId(Long v){doctorId=v;}
 public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
 public String getDiagnosis(){return diagnosis;} public void setDiagnosis(String v){diagnosis=v;}
 public List<Medicine> getMedicines(){return medicines;} public void setMedicines(List<Medicine> v){medicines=v;}
 public String getAdvice(){return advice;} public void setAdvice(String v){advice=v;}
 public Instant getCreatedAt(){return createdAt;}
}
