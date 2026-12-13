package com.example.DoctorAppointments.services;

import com.example.DoctorAppointments.dto.DoctorCreateRequest;
import com.example.DoctorAppointments.dto.Doctordto;
import com.example.DoctorAppointments.entity.Doctors;
import com.example.DoctorAppointments.entity.User;
import com.example.DoctorAppointments.exceptions.ResourceNotFoundException;
import com.example.DoctorAppointments.repository.DoctorsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.boot.Banner;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class doctorServiceImpl implements doctorService{
    private final DoctorsRepository doctorsRepository;
    private final ModelMapper modelMapper;
    @Override
    public Doctordto createDoctor(DoctorCreateRequest doctorCreateRequest) {
        log.info("calling...");
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(!user.getRoles().equals("ADMIN"))
        {
            throw new UnsupportedOperationException("This user is not applicable");
        }
        Doctors doctors=modelMapper.map(doctorCreateRequest,Doctors.class);
        Doctors savedDoctor=doctorsRepository.save(doctors);
        return modelMapper.map(savedDoctor,Doctordto.class);
    }

    public Doctordto getById(Long Id){
       Doctors doctors= doctorsRepository.findById(Id).orElseThrow(()->new ResourceNotFoundException("Hotel Not exist with this Id"));
       return modelMapper.map(doctors,Doctordto.class);
    }

    public Doctordto updateDoctor(Long Id,DoctorCreateRequest doctorupdateRequest){
        Doctors doctors= doctorsRepository.findById(Id).orElseThrow(()->new ResourceNotFoundException("Hotel Not exist with this Id"));
        doctors.setId(doctorupdateRequest.getId());
        modelMapper.map(doctorupdateRequest,doctors);
        doctors=doctorsRepository.save(doctors);
        return modelMapper.map(doctors,Doctordto.class);
    }

    public void deleteDoctor(Long Id){
        doctorsRepository.deleteById(Id);
    }

    @Override
    public List<Doctordto> getAllDoctor() {
       List<Doctors> doctorList= doctorsRepository.findAll();
        return doctorList.stream().map(data-> modelMapper.map(data,Doctordto.class)).collect(Collectors.toList());
    }


}
