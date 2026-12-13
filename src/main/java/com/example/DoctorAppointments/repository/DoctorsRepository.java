package com.example.DoctorAppointments.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorsRepository extends JpaRepository<com.example.DoctorAppointments.entity.Doctors,Long> {
}
