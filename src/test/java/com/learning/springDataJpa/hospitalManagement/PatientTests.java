package com.learning.springDataJpa.hospitalManagement;

import com.learning.springDataJpa.hospitalManagement.entity.Patient;
import com.learning.springDataJpa.hospitalManagement.repository.PatientRepository;
import com.learning.springDataJpa.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private PatientService patientService;
    @Test
    public void testPatientRepo(){
        List<Patient>  patientList = patientRepository.findAll();
        System.out.println(patientList);
    }

//    @Test
//    public void testFindById(){
//        Patient patientById = patientService.findPatientById(1L);
//        List<Patient> patients = patientRepository.findByName("Amit Sharma");
//        System.out.println(patients);
//    }

}
