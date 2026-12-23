package com.smartclinic.controller;
import com.smartclinic.model.Appointment; import com.smartclinic.model.Patient; import com.smartclinic.repository.PatientRepository;
import com.smartclinic.security.RequestAuth; import com.smartclinic.service.AppointmentService;
import jakarta.validation.Valid; import jakarta.validation.constraints.*; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.time.*; import java.util.Map;
@RestController @RequestMapping("/api/appointments")
public class AppointmentController {
 private final AppointmentService service; private final PatientRepository patients; private final RequestAuth auth;
 public AppointmentController(AppointmentService s,PatientRepository p,RequestAuth a){service=s;patients=p;auth=a;}
 public record BookingRequest(@NotNull Long doctorId,@NotNull LocalDateTime appointmentTime,@Size(max=500) String reason){}
 @PostMapping public ResponseEntity<?> book(@RequestHeader(value="Authorization",required=false) String token,@Valid @RequestBody BookingRequest r){
  String email=auth.email(token).orElse(null); if(email==null)return ResponseEntity.status(401).body(Map.of("success",false,"message","Invalid token"));
  Patient p=patients.findByEmail(email).orElse(null); if(p==null)return ResponseEntity.status(404).body(Map.of("success",false,"message","Patient profile not found"));
  try{return ResponseEntity.ok(Map.of("success",true,"data",service.bookAppointment(r.doctorId(),p.getId(),r.appointmentTime(),r.reason())));}
  catch(RuntimeException e){return ResponseEntity.badRequest().body(Map.of("success",false,"message",e.getMessage()));}
 }
 @GetMapping("/patient") public ResponseEntity<?> patientAppointments(@RequestHeader(value="Authorization",required=false) String token){
  String email=auth.email(token).orElse(null); if(email==null)return ResponseEntity.status(401).body(Map.of("success",false,"message","Invalid token"));
  Patient p=patients.findByEmail(email).orElse(null); if(p==null)return ResponseEntity.status(404).body(Map.of("success",false,"message","Patient not found"));
  return ResponseEntity.ok(Map.of("success",true,"data",service.getPatientAppointments(p.getId())));
 }
 @GetMapping("/doctor/{doctorId}") public ResponseEntity<?> doctorAppointments(@RequestHeader(value="Authorization",required=false) String token,@PathVariable Long doctorId,@RequestParam LocalDate date){
  if(auth.email(token).isEmpty())return ResponseEntity.status(401).body(Map.of("success",false,"message","Invalid token"));
  return ResponseEntity.ok(Map.of("success",true,"data",service.getDoctorAppointmentsByDate(doctorId,date)));
 }
}
