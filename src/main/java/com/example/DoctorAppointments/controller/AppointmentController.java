package com.example.DoctorAppointments.controller;

import com.example.DoctorAppointments.dto.AppointmentDto;
import com.example.DoctorAppointments.dto.AppointmentRequestDto;
import com.example.DoctorAppointments.dto.Doctordto;
import com.example.DoctorAppointments.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/appointments")
@RestController
@RequiredArgsConstructor
@Slf4j
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping("/create")
    public ResponseEntity<AppointmentDto> createAppointment(@RequestBody AppointmentRequestDto appointmentRequestDto){
         AppointmentDto appointmentDto= appointmentService.createAppointment(appointmentRequestDto);
         return ResponseEntity.ok(appointmentDto);
    }

    @GetMapping("/my")
    public ResponseEntity<List<AppointmentDto>> getMyAppointment(@RequestParam Long Id){
       List<AppointmentDto> appointment=  appointmentService.getMyAppointment(Id);
       return ResponseEntity.ok(appointment);
    }

}
