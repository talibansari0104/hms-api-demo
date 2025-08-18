package com.learning.springDataJpa.hospitalManagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   @Column(nullable = false)
    private LocalDateTime appointmentTime;

   @Column(length = 500)
    private String reason;


   @ManyToOne
   @ToString.Exclude
   @JoinColumn(nullable = false, name = "patient_id")
   private Patient patient;


   @ManyToOne
   @ToString.Exclude
   @JoinColumn(nullable = false)
   private Doctor doctor;
}
