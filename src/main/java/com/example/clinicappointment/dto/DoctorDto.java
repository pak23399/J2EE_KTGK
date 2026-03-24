package com.example.clinicappointment.dto;

import jakarta.validation.constraints.*;

public class DoctorDto {
    @NotBlank
    private String name;

    @NotBlank
    private String specialty;

    @NotBlank
    private String image;

    @NotNull
    private Long departmentId;
}
