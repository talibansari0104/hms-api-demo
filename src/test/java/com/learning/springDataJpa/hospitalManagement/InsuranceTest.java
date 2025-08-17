package com.learning.springDataJpa.hospitalManagement;

import com.learning.springDataJpa.hospitalManagement.entity.Appointment;
import com.learning.springDataJpa.hospitalManagement.entity.Insurance;
import com.learning.springDataJpa.hospitalManagement.entity.Patient;
import com.learning.springDataJpa.hospitalManagement.service.AppointmentService;
import com.learning.springDataJpa.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {
   @Autowired
    private InsuranceService insuranceService;
   @Autowired
   private AppointmentService appointmentService;



    @Test
    public void testInsurance(){
        Insurance insurance  = Insurance.builder()
                .policyNUmber("HDFC_111")
                .provider("PNB_BANK")
                .validUntil(LocalDate.of(2026,7, 15)).build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
    }

    @Test
    public void testAppointment(){
        Appointment appointment = Appointment.builder()
                        .appointmentTime(LocalDateTime.of(2025,11, 1, 14, 0, 0))
                        .reason("Kidney")
                         .build();
         appointmentService.createAppointment(appointment, 1L, 1L);

    }


}
