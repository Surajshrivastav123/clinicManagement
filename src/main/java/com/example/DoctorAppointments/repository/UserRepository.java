package com.example.DoctorAppointments.repository;

import com.example.DoctorAppointments.dto.UserDto;
import com.example.DoctorAppointments.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User>  findByEmail(String email);
}
