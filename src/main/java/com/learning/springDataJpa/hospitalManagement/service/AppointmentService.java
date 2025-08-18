package com.learning.springDataJpa.hospitalManagement.service;

//import jdk.jfr.Registered;
import com.learning.springDataJpa.hospitalManagement.dto.AppointmentResponseDto;
import com.learning.springDataJpa.hospitalManagement.dto.CreateAppointmentRequestDto;
import com.learning.springDataJpa.hospitalManagement.dto.DoctorDto;
import com.learning.springDataJpa.hospitalManagement.dto.PatientResponseDto;
import com.learning.springDataJpa.hospitalManagement.entity.Appointment;
import com.learning.springDataJpa.hospitalManagement.entity.Doctor;
import com.learning.springDataJpa.hospitalManagement.entity.Patient;
import com.learning.springDataJpa.hospitalManagement.repository.AppointmentRepository;
import com.learning.springDataJpa.hospitalManagement.repository.DoctorRepository;
import com.learning.springDataJpa.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private  final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public AppointmentResponseDto  createNewAppointment(CreateAppointmentRequestDto createAppointmentRequestDto){
        Long patientId = createAppointmentRequestDto.getPatientId();
        Long doctorId = createAppointmentRequestDto.getDoctorId();

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()->new IllegalArgumentException("Patient not found with this Id" + patientId));

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(()->new IllegalArgumentException("doctor not found with this id" + doctorId));

        Appointment appointment = Appointment.builder()
                .appointmentTime(createAppointmentRequestDto.getAppointmentTime())
                .reason(createAppointmentRequestDto.getReason())
                .build();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        patient.getAppointments().add(appointment); // maintain consistency

        doctor.getAppointments().add(appointment); // maintain  consistency


        Appointment appointment1 = appointmentRepository.save(appointment);
       return modelMapper.map(appointment1, AppointmentResponseDto.class);


    }

    @Transactional
    public  AppointmentResponseDto  reassignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(()->new IllegalArgumentException("appointment not found with this id" + appointmentId));

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("doctor not found with thi id " + doctorId));

        appointment.setDoctor(doctor);
        doctor.getAppointments().add(appointment);

        return modelMapper.map(appointment, AppointmentResponseDto.class);

    }


    @Transactional
    public List<AppointmentResponseDto> getAllAppointmentOfDoctor(Long doctorId){
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(()->new IllegalArgumentException("doctor not found with this Id " + doctorId));
   return doctor.getAppointments()
           .stream()
           .map((appointment -> modelMapper.map(appointment, AppointmentResponseDto.class)))
           .toList();

    }
    @Transactional
    public List<DoctorDto> getAllDoctor(){
        List<Doctor> doctors = doctorRepository.findAll();
        return doctors.stream().map((doctor -> modelMapper.map(doctor, DoctorDto.class))).toList();

    }


    public List<PatientResponseDto> getAllPatient(){
        List<Patient> patients = patientRepository.findAll();
        return patients.stream().map((patient -> modelMapper.map(patient, PatientResponseDto.class))).toList();

    }

}
