package com.smartclinic.repository;
import com.smartclinic.model.Appointment; import org.springframework.data.jpa.repository.JpaRepository; import java.time.LocalDateTime; import java.util.List;
public interface AppointmentRepository extends JpaRepository<Appointment,Long>{
 List<Appointment> findByDoctorIdAndAppointmentTimeBetweenAndStatusNot(Long doctorId, LocalDateTime start, LocalDateTime end, Appointment.Status status);
 List<Appointment> findByPatientIdOrderByAppointmentTimeDesc(Long patientId);
 List<Appointment> findByDoctorIdOrderByAppointmentTimeDesc(Long doctorId);
 boolean existsByDoctorIdAndAppointmentTimeAndStatusNot(Long doctorId, LocalDateTime time, Appointment.Status status);
}