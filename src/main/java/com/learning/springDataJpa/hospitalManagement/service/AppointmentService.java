package com.learning.springDataJpa.hospitalManagement.service;

//import jdk.jfr.Registered;
import com.learning.springDataJpa.hospitalManagement.entity.Appointment;
import com.learning.springDataJpa.hospitalManagement.entity.Doctor;
import com.learning.springDataJpa.hospitalManagement.entity.Patient;
import com.learning.springDataJpa.hospitalManagement.repository.AppointmentRepository;
import com.learning.springDataJpa.hospitalManagement.repository.DoctorRepository;
import com.learning.springDataJpa.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private  final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    @Transactional
    public Appointment createAppointment(Appointment appointment, Long patientId, Long doctorId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        if (appointment.getId() != null) throw new IllegalArgumentException("it should not be ");

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        patient.getAppointments().add(appointment);
        return appointmentRepository.save(appointment);



    }
}
