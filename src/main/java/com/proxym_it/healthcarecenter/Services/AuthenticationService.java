package com.proxym_it.healthcarecenter.Services;

import com.proxym_it.healthcarecenter.Controllers.AuthenticationRequest;
import com.proxym_it.healthcarecenter.Controllers.AuthenticationResponse;
import com.proxym_it.healthcarecenter.Controllers.RegisterRequest;
import com.proxym_it.healthcarecenter.Model.Doctor;
import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Repository.DoctorRepository;
import com.proxym_it.healthcarecenter.Repository.PatientRepository;
import com.proxym_it.healthcarecenter.Util.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;
    private final PatientService patientService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse register(RegisterRequest request) throws IOException {
        if (request.getRole().equals(Role.PATIENT.name())) {
            var patient = Patient.builder()
                    .fullName(request.getFullName())
                    .email(request.getEmail())
                    .phoneNum(request.getPhoneNum())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .role(Role.valueOf(Role.PATIENT.name()))
                    .profilePic(patientService.loadCommonProfilePic())
                    .build();
            patientRepository.save(patient);
            var jwtToken = jwtService.generateToken(patient);
            return AuthenticationResponse.builder()
                    .token(jwtToken)
                    .build();
        } else if (request.getRole().equals(Role.HEALTHCARE_PROVIDER.name())) {
            var doctor = Doctor.builder()
                    .fullName(request.getFullName())
                    .email(request.getEmail())
                    .phoneNum(request.getPhoneNum())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .role(Role.valueOf(Role.HEALTHCARE_PROVIDER.name()))
                    .build();
            doctorRepository.save(doctor);
            var jwtToken = jwtService.generateToken(doctor);
            return AuthenticationResponse.builder()
                    .token(jwtToken)
                    .build();
        } else {
            throw new IllegalArgumentException("Invalid role: " + request.getRole());
        }
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        if (request.getRole().equals(Role.PATIENT.name())) {
            Patient patient = patientRepository.findPatientByEmail(request.getEmail());
            String jwtToken = jwtService.generateToken(patient);
            return AuthenticationResponse.builder()
                    .token(jwtToken)
                    .build();
        } else if (request.getRole().equals(Role.HEALTHCARE_PROVIDER.name())) {
            Doctor doctor = doctorRepository.findDoctorByEmail(request.getEmail());
            String jwtToken = jwtService.generateToken(doctor);
            return AuthenticationResponse.builder()
                    .token(jwtToken)
                    .build();
        } else {
            throw new IllegalArgumentException("Invalid role: " + request.getRole());
        }
    }
}

