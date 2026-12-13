package com.example.DoctorAppointments.services;

import com.example.DoctorAppointments.dto.AppointmentDto;
import com.example.DoctorAppointments.dto.AppointmentRequestDto;
import com.example.DoctorAppointments.entity.AppointmentBooking;
import com.example.DoctorAppointments.repository.AppointmentBookRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentBookRepository appointmentBookRepository;
    private final ModelMapper modelMapper;
    @Override
    public AppointmentDto createAppointment(AppointmentRequestDto appointmentRequestDto) {

        // Convert DTO into Entity
        AppointmentBooking appointmentBooking =
                modelMapper.map(appointmentRequestDto, AppointmentBooking.class);

        // Save entity
        AppointmentBooking savedAppointment =
                appointmentBookRepository.save(appointmentBooking);

        // Convert saved entity into Response DTO
        return modelMapper.map(savedAppointment, AppointmentDto.class);
    }

    @Override
    public List<AppointmentDto> getMyAppointment(Long Id) {

        // Fetch all appointments associated with the patient ID
        List<AppointmentDto> appointment =
                appointmentBookRepository.findByPatient_Id(Id);

        // Convert Entity List into DTO List
        return appointment.stream()
                .map(appointmentBooking ->
                        modelMapper.map(appointmentBooking, AppointmentDto.class))
                .toList();
    }




}
