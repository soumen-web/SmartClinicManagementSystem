package com.smartclinic.controller;
import com.smartclinic.model.Prescription; import com.smartclinic.repository.PrescriptionRepository; import com.smartclinic.security.RequestAuth;
import jakarta.validation.Valid; import jakarta.validation.constraints.*; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/prescriptions")
public class PrescriptionController {
 public record PrescriptionRequest(@NotNull Long appointmentId,@NotNull Long doctorId,@NotNull Long patientId,
  @NotBlank String diagnosis,@NotEmpty List<@Valid MedicineRequest> medicines,@Size(max=1000) String advice){}
 public record MedicineRequest(@NotBlank String name,@NotBlank String dosage,@NotBlank String duration){}
 private final PrescriptionRepository prescriptions; private final RequestAuth auth;
 public PrescriptionController(PrescriptionRepository p,RequestAuth a){prescriptions=p;auth=a;}
 @PostMapping public ResponseEntity<?> create(@RequestHeader(value="Authorization",required=false) String token,@Valid @RequestBody PrescriptionRequest r){
  if(!"DOCTOR".equals(auth.role(token).orElse("")))return ResponseEntity.status(403).body(Map.of("success",false,"message","Doctor access required"));
  try{Prescription p=new Prescription();p.setAppointmentId(r.appointmentId());p.setDoctorId(r.doctorId());p.setPatientId(r.patientId());p.setDiagnosis(r.diagnosis());
   p.setMedicines(r.medicines().stream().map(m->new Prescription.Medicine(m.name(),m.dosage(),m.duration())).toList());p.setAdvice(r.advice());
   return ResponseEntity.ok(Map.of("success",true,"message","Prescription saved","data",prescriptions.save(p)));
  }catch(Exception e){return ResponseEntity.internalServerError().body(Map.of("success",false,"message","Unable to save prescription"));}
 }
}
