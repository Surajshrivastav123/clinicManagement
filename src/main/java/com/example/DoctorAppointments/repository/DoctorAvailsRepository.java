package com.example.DoctorAppointments.repository;

import com.example.DoctorAppointments.entity.Doctors;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorAvailsRepository extends JpaRepository<Doctors,Long> {
}
