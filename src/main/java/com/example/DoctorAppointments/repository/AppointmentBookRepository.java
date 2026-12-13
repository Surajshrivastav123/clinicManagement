package com.example.DoctorAppointments.repository;

import com.example.DoctorAppointments.dto.AppointmentDto;
import com.example.DoctorAppointments.entity.AppointmentBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentBookRepository
        extends JpaRepository<AppointmentBooking, Long> {

    List<AppointmentDto> findByPatient_Id(Long id);
}
