package com.example.DoctorAppointments.services;


import com.example.DoctorAppointments.dto.AppointmentDto;
import com.example.DoctorAppointments.dto.AppointmentRequestDto;

import java.util.List;

public interface AppointmentService {
    AppointmentDto createAppointment(AppointmentRequestDto appointmentRequestDto);
    List<AppointmentDto> getMyAppointment(Long Id);


}
