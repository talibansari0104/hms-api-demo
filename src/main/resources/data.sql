INSERT INTO patient (name, gender, email, blood_group, birth_date)
VALUES
('Amit Sharma', 'Male', 'amit.sharma@example.com', 'O_POSITIVE', '1995-03-12'),
('Priya Verma', 'Female', 'priya.verma@example.com', 'B_POSITIVE', '1998-07-25'),
('Rahul Mehta', 'Male', 'rahul.mehta@example.com', 'O_NEGATIVE', '1992-11-05'),
('Sneha Kapoor', 'Female', 'sneha.kapoor@example.com', 'A_POSITIVE', '1996-01-19'),
('Vikram Singh', 'Male', 'vikram.singh@example.com', 'B_NEGATIVE', '1990-09-30'),
('Ananya Gupta', 'Female', 'ananya.gupta@example.com', 'O_POSITIVE', '1994-06-14');


INSERT INTO doctor (name, specialization, email)
VALUES
    ('Dr. Rakesh Mehta', 'Cardiology', 'rakesh.mehta@example.com'),
    ('Dr. Sneha Kapoor', 'Dermatology', 'sneha.kapoor@example.com'),
    ('Dr. Arjun Nair', 'Orthopedics', 'arjun.nair@example.com');



INSERT INTO appointment (appointment_time, reason, doctor_id, patient_id)
VALUES
  ('2025-07-01 10:30:00', 'General Checkup', 1, 2),
  ('2025-07-02 11:00:00', 'Skin Rash', 2, 2),
  ('2025-07-03 09:45:00', 'Knee Pain', 3, 3),
  ('2025-07-04 14:00:00', 'Follow-up Visit', 1, 1),
  ('2025-07-05 16:15:00', 'Consultation', 1, 4),
  ('2025-07-06 08:30:00', 'Allergy Treatment', 2, 5);