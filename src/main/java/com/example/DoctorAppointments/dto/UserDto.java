package com.example.DoctorAppointments.dto;

import lombok.Data;

@Data
public class UserDto {
   private Long Id;
   private String name;
   private String email;
   private String phone_number;
}
