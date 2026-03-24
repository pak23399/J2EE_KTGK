package com.example.clinicappointment.repository;

import com.example.clinicappointment.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}