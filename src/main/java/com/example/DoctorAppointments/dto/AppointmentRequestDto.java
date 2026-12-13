package com.example.DoctorAppointments.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentRequestDto {
    private  Long patient_id;
    private Long doctor_id;
    private LocalDate appointmentDate;
    private LocalTime startTime;
    private String reason;
}
