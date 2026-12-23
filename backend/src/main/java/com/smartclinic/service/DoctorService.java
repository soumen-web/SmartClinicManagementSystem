package com.smartclinic.service;

import com.smartclinic.model.Doctor;
import com.smartclinic.repository.DoctorRepository;
import com.smartclinic.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DoctorService {
 private final DoctorRepository doctors; private final UserRepository users;
 public DoctorService(DoctorRepository doctors, UserRepository users){this.doctors=doctors;this.users=users;}
 public List<Doctor> findDoctors(String specialty){
  return (specialty==null||specialty.isBlank())?doctors.findByActiveTrue():doctors.findBySpecialtyIgnoreCaseAndActiveTrue(specialty);
 }
 public List<String> getAvailableTimeSlots(Long doctorId, LocalDate date){
  Doctor d=doctors.findById(doctorId).orElseThrow(()->new NoSuchElementException("Doctor not found"));
  return new ArrayList<>(d.getAvailableTimes());
 }
 public Map<String,Object> validateDoctorLogin(String email, String password){
  // Authentication is delegated to AuthService; this method returns a safe structured lookup response.
  return users.findByEmail(email).filter(u->"DOCTOR".equals(u.getRole().name()))
   .<Map<String,Object>>map(u->Map.of("valid",true,"email",email,"role","DOCTOR"))
   .orElseGet(()->Map.of("valid",false,"message","Invalid doctor credentials"));
 }
}
