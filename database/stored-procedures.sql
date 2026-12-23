USE cms;
DROP PROCEDURE IF EXISTS GetDailyAppointmentReportByDoctor;
DROP PROCEDURE IF EXISTS GetDoctorWithMostPatientsByMonth;
DROP PROCEDURE IF EXISTS GetDoctorWithMostPatientsByYear;
DELIMITER $$
CREATE PROCEDURE GetDailyAppointmentReportByDoctor(IN report_date DATE)
BEGIN
  SELECT d.id AS doctor_id, d.full_name AS doctor_name,
         COUNT(a.id) AS appointment_count
  FROM doctors d
  LEFT JOIN appointments a
    ON a.doctor_id = d.id
   AND DATE(a.appointment_time) = report_date
   AND a.status <> 'CANCELLED'
  GROUP BY d.id, d.full_name
  ORDER BY appointment_count DESC, d.full_name;
END$$

CREATE PROCEDURE GetDoctorWithMostPatientsByMonth(IN input_month INT, IN input_year INT)
BEGIN
  SELECT d.id AS doctor_id, d.full_name AS doctor_name,
         COUNT(DISTINCT a.patient_id) AS patient_count
  FROM doctors d
  JOIN appointments a ON a.doctor_id = d.id
  WHERE MONTH(a.appointment_time) = input_month
    AND YEAR(a.appointment_time) = input_year
    AND a.status <> 'CANCELLED'
  GROUP BY d.id, d.full_name
  ORDER BY patient_count DESC
  LIMIT 1;
END$$

CREATE PROCEDURE GetDoctorWithMostPatientsByYear(IN input_year INT)
BEGIN
  SELECT d.id AS doctor_id, d.full_name AS doctor_name,
         COUNT(DISTINCT a.patient_id) AS patient_count
  FROM doctors d
  JOIN appointments a ON a.doctor_id = d.id
  WHERE YEAR(a.appointment_time) = input_year
    AND a.status <> 'CANCELLED'
  GROUP BY d.id, d.full_name
  ORDER BY patient_count DESC
  LIMIT 1;
END$$
DELIMITER ;
