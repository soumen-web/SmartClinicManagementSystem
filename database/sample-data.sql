USE cms;
-- Extra sample appointments; adjust dates when collecting live evidence.
INSERT IGNORE INTO appointments(id,doctor_id,patient_id,appointment_time,status,reason) VALUES
(1,1,1,DATE_ADD(CURDATE(), INTERVAL 1 DAY) + INTERVAL 9 HOUR,'BOOKED','Routine consultation'),
(2,1,2,DATE_ADD(CURDATE(), INTERVAL 1 DAY) + INTERVAL 930 MINUTE,'BOOKED','Follow-up'),
(3,1,3,DATE_ADD(CURDATE(), INTERVAL 2 DAY) + INTERVAL 10 HOUR,'BOOKED','Chest discomfort'),
(4,1,4,DATE_ADD(CURDATE(), INTERVAL 2 DAY) + INTERVAL 630 MINUTE,'COMPLETED','Annual check-up'),
(5,1,5,DATE_ADD(CURDATE(), INTERVAL 3 DAY) + INTERVAL 11 HOUR,'BOOKED','Consultation');
