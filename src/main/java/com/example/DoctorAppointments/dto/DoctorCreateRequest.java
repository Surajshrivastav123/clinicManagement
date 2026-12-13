package com.example.DoctorAppointments.dto;

import lombok.Data;

@Data
public class DoctorCreateRequest {
    private Long Id;
    private String name;
    private String specialzations;
    private String qualifications;
    private Long experience_years;
    private Long consultancy_fees;
}
