package com.example.DoctorAppointments.services;

import com.example.DoctorAppointments.dto.SignUpRequestDto;
import com.example.DoctorAppointments.dto.UserDto;
import com.example.DoctorAppointments.entity.User;
import com.example.DoctorAppointments.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {
    public UserDto signUp(SignUpRequestDto signUpRequestDto);
    User getUserById(Long Id);

}
