package com.example.clinicappointment.service;

import com.example.clinicappointment.dto.RegisterDto;
import com.example.clinicappointment.entity.Patient;
import com.example.clinicappointment.entity.Role;
import com.example.clinicappointment.repository.PatientRepository;
import com.example.clinicappointment.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void register(RegisterDto dto) {
        Patient patient = new Patient();
        patient.setUsername(dto.getUsername());
        patient.setPassword(passwordEncoder.encode(dto.getPassword()));
        patient.setEmail(dto.getEmail());

        Role role = roleRepository.findByName("PATIENT").orElse(null);
        if (role != null) {
            patient.getRoles().add(role);
        }

        patientRepository.save(patient);
    }
}