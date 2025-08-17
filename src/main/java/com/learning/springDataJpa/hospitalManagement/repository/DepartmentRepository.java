package com.learning.springDataJpa.hospitalManagement.repository;

import com.learning.springDataJpa.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
