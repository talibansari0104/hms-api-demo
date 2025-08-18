package com.learning.springDataJpa.hospitalManagement.controller;

import com.learning.springDataJpa.hospitalManagement.dto.AppointmentResponseDto;
import com.learning.springDataJpa.hospitalManagement.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.LifecycleState;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class DoctorController {

    private final AppointmentService appointmentService;

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointmentOfDoctor(@PathVariable Long doctorId){
        List<AppointmentResponseDto> allAppointmentOfDoctor = appointmentService.getAllAppointmentOfDoctor(doctorId);
         return ResponseEntity.ok(allAppointmentOfDoctor);
    }
}
