package com.example.DoctorAppointments.services;

import com.example.DoctorAppointments.dto.DoctorCreateRequest;
import com.example.DoctorAppointments.dto.Doctordto;

import java.util.List;

public interface doctorService {
    Doctordto createDoctor(DoctorCreateRequest doctorCreateRequest);
    Doctordto getById(Long Id);
    Doctordto updateDoctor(Long Id,DoctorCreateRequest doctorupdateRequest);
    void deleteDoctor(Long Id);
   List<Doctordto> getAllDoctor();
}
