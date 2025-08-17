package com.learning.springDataJpa.hospitalManagement.service;

import com.learning.springDataJpa.hospitalManagement.entity.Patient;
import com.learning.springDataJpa.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    @Transactional//database apis call at once not twice
    public Patient findPatientById(Long id){
        Patient patient = patientRepository.findById(id).orElseThrow();
        Patient patient2 = patientRepository.findById(id).orElseThrow();
        System.out.println(patient == patient2);
        patient.setName("Yoyo");

        return patient;
    }

}
