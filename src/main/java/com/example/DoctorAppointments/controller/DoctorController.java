package com.example.DoctorAppointments.controller;

import com.example.DoctorAppointments.dto.DoctorCreateRequest;
import com.example.DoctorAppointments.dto.Doctordto;
import com.example.DoctorAppointments.entity.Doctors;
import com.example.DoctorAppointments.repository.DoctorsRepository;
import com.example.DoctorAppointments.services.doctorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Slf4j
public class DoctorController {
    private final doctorService doctorService;
    @PostMapping("/doctor")
    public ResponseEntity<Doctordto> createDoctor(@RequestBody DoctorCreateRequest doctorCreateRequest){
          Doctordto doc=doctorService.createDoctor(doctorCreateRequest);
          return ResponseEntity.status(HttpStatus.CREATED).body(doc);
    }

    @GetMapping("/doctor/:doctorId")
    public ResponseEntity<Doctordto> getDoctor(@PathVariable Long doctorId){
        Doctordto doc=doctorService.getById(doctorId);
        return ResponseEntity.ok(doc);
    }

    @PutMapping("/doctor/:doctorId")
    public ResponseEntity<Doctordto> getDoctorById(@PathVariable Long doctorId, @RequestBody DoctorCreateRequest doctorCreateRequest){
        Doctordto doc=doctorService.updateDoctor(doctorId,doctorCreateRequest);
        return ResponseEntity.ok(doc);
    }

    @DeleteMapping("/doctor/:doctorId")
    public ResponseEntity<Doctordto> getDoctorById(@PathVariable Long doctorId){
        doctorService.deleteDoctor(doctorId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/doctors/all")
    public ResponseEntity<List<Doctordto>> getDoctorAll(){
        doctorService.getAllDoctor();
        return ResponseEntity.noContent().build();
    }






}
