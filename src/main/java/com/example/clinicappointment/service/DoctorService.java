package com.example.clinicappointment.service;

import com.example.clinicappointment.entity.Department;
import com.example.clinicappointment.entity.Doctor;
import com.example.clinicappointment.repository.DepartmentRepository;
import com.example.clinicappointment.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public Page<Doctor> getDoctors(String keyword, int page) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return doctorRepository.findByNameContainingIgnoreCase(keyword, PageRequest.of(page, 5));
        }
        return doctorRepository.findAll(PageRequest.of(page, 5));
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    public void saveDoctor(Doctor doctor) {
        doctorRepository.save(doctor);
    }

    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }
}