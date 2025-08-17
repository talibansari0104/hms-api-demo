package com.learning.springDataJpa.hospitalManagement.service;

import com.learning.springDataJpa.hospitalManagement.entity.Insurance;
import com.learning.springDataJpa.hospitalManagement.entity.Patient;
import com.learning.springDataJpa.hospitalManagement.repository.InsuranceRepository;
import com.learning.springDataJpa.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final PatientRepository patientRepository;
    private final InsuranceRepository insuranceRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()->new IllegalArgumentException("patient not find with this Id " + patientId));
        patient.setInsurance(insurance);

        insurance.setPatient(patient);
        return  patient;
    }
}
