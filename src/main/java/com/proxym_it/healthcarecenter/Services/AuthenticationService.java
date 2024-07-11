package com.proxym_it.healthcarecenter.Services;

import com.proxym_it.healthcarecenter.Controllers.AuthenticationRequest;
import com.proxym_it.healthcarecenter.Controllers.AuthenticationResponse;
import com.proxym_it.healthcarecenter.Controllers.RegisterRequest;
import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Repository.PatientRepository;
import com.proxym_it.healthcarecenter.Util.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    public AuthenticationResponse register(RegisterRequest request) {
        var patient = Patient.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phoneNum(request.getPhoneNum())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.PATIENT)
                .build();
        patientRepository.save(patient);
        var jwtToken=jwtService.generateToken(patient);
        return  AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getFullName(),
                        request.getPassword()
                )
        );
        var patient = patientRepository.findPatientByFullName(request.getFullName())
                .orElseThrow();
        var jwtToken=jwtService.generateToken(patient);
        return  AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }
}
