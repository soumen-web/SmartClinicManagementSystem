package com.smartclinic.controller;

import com.smartclinic.model.Doctor;
import com.smartclinic.model.User;
import com.smartclinic.repository.DoctorRepository;
import com.smartclinic.repository.UserRepository;
import com.smartclinic.security.RequestAuth;
import com.smartclinic.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@RestController @RequestMapping("/api/doctors")
public class DoctorController {
 private final DoctorService service; private final DoctorRepository doctors; private final UserRepository users;
 private final RequestAuth auth; private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
 public DoctorController(DoctorService s,DoctorRepository d,UserRepository u,RequestAuth a){service=s;doctors=d;users=u;auth=a;}
 @GetMapping public ResponseEntity<?> all(@RequestParam(required=false) String specialty){
  return ResponseEntity.ok(Map.of("success",true,"data",service.findDoctors(specialty)));
 }
 @GetMapping("/availability") public ResponseEntity<?> availability(
   @RequestHeader(value="Authorization",required=false) String token,
   @RequestParam(required=false) Long doctorId,@RequestParam(required=false) String specialty,
   @RequestParam LocalDate date){
  if(auth.email(token).isEmpty()) return ResponseEntity.status(401).body(Map.of("success",false,"message","Invalid or missing token"));
  List<?> result=doctorId!=null?service.getAvailableTimeSlots(doctorId,date):service.findDoctors(specialty);
  return ResponseEntity.ok(Map.of("success",true,"date",date,"data",result));
 }
 public record DoctorRequest(@jakarta.validation.constraints.Email @jakarta.validation.constraints.NotBlank String email,
  @jakarta.validation.constraints.NotBlank String password,@jakarta.validation.constraints.NotBlank String fullName,
  @jakarta.validation.constraints.NotBlank String specialty,String phone,BigDecimal consultationFee,List<String> availableTimes){}
 @PostMapping public ResponseEntity<?> create(@RequestHeader(value="Authorization",required=false) String token,@Valid @RequestBody DoctorRequest r){
  if(!"ADMIN".equals(auth.role(token).orElse(""))) return ResponseEntity.status(403).body(Map.of("success",false,"message","Admin access required"));
  if(users.findByEmail(r.email()).isPresent()) return ResponseEntity.badRequest().body(Map.of("success",false,"message","Email already exists"));
  User u=new User();u.setEmail(r.email());u.setPasswordHash(encoder.encode(r.password()));u.setRole(User.Role.DOCTOR);u.setActive(true);users.save(u);
  Doctor d=new Doctor();d.setUser(u);d.setFullName(r.fullName());d.setSpecialty(r.specialty());d.setPhone(r.phone());
  d.setConsultationFee(r.consultationFee()==null?BigDecimal.ZERO:r.consultationFee());d.setAvailableTimes(r.availableTimes()==null?List.of():r.availableTimes());
  return ResponseEntity.ok(Map.of("success",true,"message","Doctor created","data",doctors.save(d)));
 }
}
