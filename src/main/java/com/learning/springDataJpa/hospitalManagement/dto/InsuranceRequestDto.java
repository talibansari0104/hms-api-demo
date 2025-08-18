package com.learning.springDataJpa.hospitalManagement.dto;

import com.learning.springDataJpa.hospitalManagement.entity.Patient;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToOne;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class InsuranceRequestDto {


    private String policyNUmber;


    private String provider;


    private LocalDate validUntil;
}

