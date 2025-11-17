package com.proxym_it.healthcarecenter.Services;

import com.proxym_it.healthcarecenter.Model.Patient; // Replace with your User entity class
import com.proxym_it.healthcarecenter.Repository.PatientRepository; // Replace with your UserRepository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class PatientDetailsServiceImpl implements UserDetailsService {

    private final PatientRepository patientRepository;

    @Autowired
    public PatientDetailsServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public Patient loadUserByUsername(String email) throws UsernameNotFoundException {
        return patientRepository.findPatientByEmail(email);
    }
}
