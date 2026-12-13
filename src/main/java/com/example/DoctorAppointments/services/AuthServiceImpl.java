    package com.example.DoctorAppointments.services;

    import com.example.DoctorAppointments.dto.LoginRequestDto;
    import com.example.DoctorAppointments.dto.LoginResponseDto;
    import com.example.DoctorAppointments.dto.SignUpRequestDto;
    import com.example.DoctorAppointments.dto.UserDto;
    import com.example.DoctorAppointments.entity.User;
    import com.example.DoctorAppointments.entity.enums.Roles;
    import com.example.DoctorAppointments.exceptions.ResourceNotFoundException;
    import com.example.DoctorAppointments.repository.UserRepository;
    import lombok.RequiredArgsConstructor;
    import org.modelmapper.ModelMapper;
    import org.springframework.security.authentication.AuthenticationManager;
    import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
    import org.springframework.security.core.Authentication;
    import org.springframework.security.core.userdetails.UserDetails;
    import org.springframework.security.core.userdetails.UserDetailsService;
    import org.springframework.security.core.userdetails.UsernameNotFoundException;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.stereotype.Service;

    import java.util.Optional;
    import java.util.Set;

    @Service
    @RequiredArgsConstructor
    public class AuthServiceImpl implements AuthService {
        private final UserRepository userRepository;
        private final ModelMapper modelMapper;
        private final AuthenticationManager authenticationManager;
        private final PasswordEncoder passwordEncoder;
        private final JWTService jwtService;
        @Override
        public UserDto signUp(SignUpRequestDto signUpRequestDto) {
            User newuser=modelMapper.map(signUpRequestDto,User.class);
            newuser.setPassword(passwordEncoder.encode(signUpRequestDto.getPassword()));
            newuser.setRoles(Set.of(Roles.PATIENT));
            userRepository.save(newuser);
            return modelMapper.map(newuser,UserDto.class);
        }

        @Override
        public User getUserById(Long Id) {
            return userRepository.findById(Id).orElseThrow(()->new ResourceNotFoundException("User Not Found"));
        }

        public LoginResponseDto login(LoginRequestDto loginRequestDto) {
            userRepository.findByEmail(loginRequestDto.getEmail())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "User Not Found with this email Id"
                    ));

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequestDto.getEmail(),
                            loginRequestDto.getPassword()
                    )
            );

            User user = (User) authentication.getPrincipal();

            String accessToken = jwtService.generateAccessToken(user);
            String refreshToken = jwtService.generateRefreshToken(user);

            return new LoginResponseDto(accessToken, refreshToken);
        }




    }
