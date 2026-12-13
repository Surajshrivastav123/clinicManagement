package com.example.DoctorAppointments.controller;

import com.example.DoctorAppointments.dto.LoginRequestDto;
import com.example.DoctorAppointments.dto.LoginResponseDto;
import com.example.DoctorAppointments.dto.SignUpRequestDto;
import com.example.DoctorAppointments.dto.UserDto;
import com.example.DoctorAppointments.services.AuthServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/auth")
@RestController
public class AuthController {
    private final AuthServiceImpl authService;

    @GetMapping("/")
    public ResponseEntity<String> check(){
        return ResponseEntity.ok("Hello");
    }
    @PostMapping("/signup")
    public ResponseEntity<UserDto> signup(@RequestBody SignUpRequestDto signUpRequestDto){
      UserDto userdata=  authService.signUp(signUpRequestDto);
        return ResponseEntity.ok(userdata);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        LoginResponseDto userdata=   authService.login(loginRequestDto);
        return ResponseEntity.ok(userdata);
    }
}
