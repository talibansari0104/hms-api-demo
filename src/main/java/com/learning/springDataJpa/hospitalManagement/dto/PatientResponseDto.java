package com.learning.springDataJpa.hospitalManagement.dto;

import com.learning.springDataJpa.hospitalManagement.entity.Appointment;
import com.learning.springDataJpa.hospitalManagement.entity.Insurance;
import com.learning.springDataJpa.hospitalManagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class PatientResponseDto {
    private Long id;

    private String name;

    private LocalDate birthDate;


    private String email;

    private String gender;


    private LocalDateTime createdAt;


    private BloodGroupType bloodGroup;





}
