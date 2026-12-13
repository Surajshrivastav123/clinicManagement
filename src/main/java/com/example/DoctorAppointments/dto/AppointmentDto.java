package com.example.DoctorAppointments.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentDto {
    private Long Id;
    private Long patient_id;
    private Long doctor_id;
    private LocalDate appointment_date;
    private LocalTime startTime;
    private String status;
    private String reason;
}
