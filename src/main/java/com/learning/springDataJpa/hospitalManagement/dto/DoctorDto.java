package com.learning.springDataJpa.hospitalManagement.dto;

import com.learning.springDataJpa.hospitalManagement.entity.Appointment;
import com.learning.springDataJpa.hospitalManagement.entity.Department;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
public class DoctorDto {

    private Long id;

    private String name;



    private String specialization;


    private String email;




}
