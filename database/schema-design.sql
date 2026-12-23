CREATE DATABASE IF NOT EXISTS cms;
USE cms;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  email VARCHAR(160) NOT NULL UNIQUE,
  password_hash VARCHAR(100) NOT NULL,
  role ENUM('ADMIN','DOCTOR','PATIENT') NOT NULL,
  active BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS doctors (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL UNIQUE,
  full_name VARCHAR(120) NOT NULL,
  specialty VARCHAR(100) NOT NULL,
  phone VARCHAR(20),
  consultation_fee DECIMAL(10,2) NOT NULL DEFAULT 0,
  active BOOLEAN NOT NULL DEFAULT TRUE,
  CONSTRAINT fk_doctor_user FOREIGN KEY (user_id) REFERENCES users(id)
);
CREATE TABLE IF NOT EXISTS doctor_available_times (
  doctor_id BIGINT NOT NULL,
  available_time VARCHAR(10) NOT NULL,
  CONSTRAINT fk_available_doctor FOREIGN KEY (doctor_id) REFERENCES doctors(id),
  PRIMARY KEY (doctor_id, available_time)
);
CREATE TABLE IF NOT EXISTS patients (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL UNIQUE,
  full_name VARCHAR(120) NOT NULL,
  email VARCHAR(160) NOT NULL UNIQUE,
  phone VARCHAR(20) UNIQUE,
  date_of_birth DATE,
  gender VARCHAR(20),
  CONSTRAINT fk_patient_user FOREIGN KEY (user_id) REFERENCES users(id)
);
CREATE TABLE IF NOT EXISTS appointments (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  doctor_id BIGINT NOT NULL,
  patient_id BIGINT NOT NULL,
  appointment_time DATETIME NOT NULL,
  status ENUM('BOOKED','COMPLETED','CANCELLED') NOT NULL DEFAULT 'BOOKED',
  reason VARCHAR(500),
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_appointment_doctor FOREIGN KEY (doctor_id) REFERENCES doctors(id),
  CONSTRAINT fk_appointment_patient FOREIGN KEY (patient_id) REFERENCES patients(id),
  CONSTRAINT uq_doctor_slot UNIQUE (doctor_id, appointment_time)
);
CREATE INDEX idx_appointments_patient ON appointments(patient_id, appointment_time);
CREATE INDEX idx_appointments_doctor_time ON appointments(doctor_id, appointment_time);
CREATE INDEX idx_doctors_specialty ON doctors(specialty);

-- Demo password: Clinic@123
INSERT IGNORE INTO users(id,email,password_hash,role,active) VALUES
(1,'admin@smartclinic.test','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','ADMIN',TRUE),
(2,'doctor@smartclinic.test','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','DOCTOR',TRUE),
(3,'patient@smartclinic.test','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','PATIENT',TRUE),
(4,'mita.user@smartclinic.test','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','PATIENT',TRUE),
(5,'arjun.user@smartclinic.test','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','PATIENT',TRUE),
(6,'nisha.user@smartclinic.test','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','PATIENT',TRUE),
(7,'sourav.user@smartclinic.test','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','PATIENT',TRUE);

INSERT IGNORE INTO doctors(id,user_id,full_name,specialty,phone,consultation_fee,active)
VALUES (1,2,'Dr. Ananya Sen','Cardiology','9876543210',700.00,TRUE);
INSERT IGNORE INTO doctor_available_times(doctor_id,available_time) VALUES
(1,'09:00'),(1,'09:30'),(1,'10:00'),(1,'10:30'),(1,'11:00'),(1,'14:00'),(1,'14:30');

INSERT IGNORE INTO patients(id,user_id,full_name,email,phone,date_of_birth,gender) VALUES
(1,3,'Rahul Das','patient@smartclinic.test','9000000001','1995-04-12','Male'),
(2,4,'Mita Roy','mita.user@smartclinic.test','9000000002','1990-08-20','Female'),
(3,5,'Arjun Paul','arjun.user@smartclinic.test','9000000003','1988-01-15','Male'),
(4,6,'Nisha Dey','nisha.user@smartclinic.test','9000000004','1998-03-02','Female'),
(5,7,'Sourav Ghosh','sourav.user@smartclinic.test','9000000005','1985-11-22','Male');
