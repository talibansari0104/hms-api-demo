package com.learning.springDataJpa.hospitalManagement.controller;


import com.learning.springDataJpa.hospitalManagement.dto.AppointmentResponseDto;
import com.learning.springDataJpa.hospitalManagement.dto.CreateAppointmentRequestDto;
import com.learning.springDataJpa.hospitalManagement.dto.DoctorDto;
import com.learning.springDataJpa.hospitalManagement.dto.PatientResponseDto;
import com.learning.springDataJpa.hospitalManagement.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AdminController {
    private final AppointmentService appointmentService;


    @PostMapping("/appointment")
    public ResponseEntity<AppointmentResponseDto> createNewAppointment(@RequestBody CreateAppointmentRequestDto createAppointmentRequestDto){
        AppointmentResponseDto newAppointment = appointmentService.createNewAppointment(createAppointmentRequestDto);
       return ResponseEntity.status(HttpStatus.CREATED).body(newAppointment);
    }


   @PatchMapping("/appointment/{appointmentId}")
    public ResponseEntity<AppointmentResponseDto> reAssignAppointmentToAnotherDoctor(@PathVariable Long appointmentId, @RequestBody Long doctorId){
       AppointmentResponseDto appointmentResponseDto = appointmentService.reassignAppointmentToAnotherDoctor(appointmentId, doctorId);
       return ResponseEntity.ok(appointmentResponseDto);
   }


   @GetMapping("/doctors")
    public ResponseEntity<List<DoctorDto>> getAllDoctor(){
       List<DoctorDto> allDoctor = appointmentService.getAllDoctor();
       return ResponseEntity.ok(allDoctor);
   }


   @GetMapping("/patients")
    public ResponseEntity<List<PatientResponseDto>> getAllPatient(){
       List<PatientResponseDto> allPatient = appointmentService.getAllPatient();
       return ResponseEntity.ok(allPatient);
   }


}
