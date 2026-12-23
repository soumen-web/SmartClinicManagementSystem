package com.smartclinic.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity @Table(name="appointments", uniqueConstraints=@UniqueConstraint(columnNames={"doctor_id","appointment_time"}))
public class Appointment {
 public enum Status { BOOKED, COMPLETED, CANCELLED }
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="doctor_id",nullable=false) private Doctor doctor;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="patient_id",nullable=false) private Patient patient;
 @NotNull @FutureOrPresent @Column(name="appointment_time",nullable=false) private LocalDateTime appointmentTime;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Status status=Status.BOOKED;
 @Size(max=500) private String reason;
 public Long getId(){return id;} public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
 public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;}
 public LocalDateTime getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(LocalDateTime v){appointmentTime=v;}
 public Status getStatus(){return status;} public void setStatus(Status v){status=v;}
 public String getReason(){return reason;} public void setReason(String v){reason=v;}
}
