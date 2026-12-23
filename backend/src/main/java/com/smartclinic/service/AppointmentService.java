package com.smartclinic.service;

import com.smartclinic.model.*;
import com.smartclinic.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.util.List;

@Service
public class AppointmentService {
 private final AppointmentRepository appointments; private final DoctorRepository doctors; private final PatientRepository patients;
 public AppointmentService(AppointmentRepository a,DoctorRepository d,PatientRepository p){appointments=a;doctors=d;patients=p;}
 @Transactional
 public Appointment bookAppointment(Long doctorId,Long patientId,LocalDateTime appointmentTime,String reason){
  if(appointmentTime==null||appointmentTime.isBefore(LocalDateTime.now())) throw new IllegalArgumentException("Appointment must be in the future");
  Doctor doctor=doctors.findById(doctorId).orElseThrow(()->new IllegalArgumentException("Doctor not found"));
  Patient patient=patients.findById(patientId).orElseThrow(()->new IllegalArgumentException("Patient not found"));
  if(appointments.existsByDoctorIdAndAppointmentTimeAndStatusNot(doctorId,appointmentTime,Appointment.Status.CANCELLED))
   throw new IllegalStateException("Time slot is already booked");
  Appointment a=new Appointment(); a.setDoctor(doctor); a.setPatient(patient); a.setAppointmentTime(appointmentTime); a.setReason(reason);
  return appointments.save(a);
 }
 public List<Appointment> getDoctorAppointmentsByDate(Long doctorId,LocalDate date){
  return appointments.findByDoctorIdAndAppointmentTimeBetweenAndStatusNot(doctorId,date.atStartOfDay(),date.plusDays(1).atStartOfDay(),Appointment.Status.CANCELLED);
 }
 public List<Appointment> getPatientAppointments(Long patientId){return appointments.findByPatientIdOrderByAppointmentTimeDesc(patientId);}
}
