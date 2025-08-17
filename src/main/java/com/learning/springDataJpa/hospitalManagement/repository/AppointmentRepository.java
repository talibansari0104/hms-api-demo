package com.learning.springDataJpa.hospitalManagement.repository;

import com.learning.springDataJpa.hospitalManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}
