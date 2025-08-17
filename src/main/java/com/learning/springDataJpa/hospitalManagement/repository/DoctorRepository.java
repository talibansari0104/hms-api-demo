package com.learning.springDataJpa.hospitalManagement.repository;

import com.learning.springDataJpa.hospitalManagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
