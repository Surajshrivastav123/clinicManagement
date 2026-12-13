package com.example.DoctorAppointments.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Doctors {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String specialzations;

    @Column(nullable = false)
    private String qualifications;

    @Column(nullable = false)
    private Long experience_years;

    @Column(nullable = false)
    private Long consultancy_fees;
}
