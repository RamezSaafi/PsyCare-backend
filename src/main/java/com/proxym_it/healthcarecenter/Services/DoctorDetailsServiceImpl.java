package com.proxym_it.healthcarecenter.Services;

import com.proxym_it.healthcarecenter.Model.Doctor; // Replace with your User entity class
import com.proxym_it.healthcarecenter.Repository.DoctorRepository; // Replace with your UserRepository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class DoctorDetailsServiceImpl implements UserDetailsService {

    private final DoctorRepository doctorRepository;

    @Autowired
    public DoctorDetailsServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public Doctor loadUserByUsername(String email) throws UsernameNotFoundException {
        return doctorRepository.findDoctorByEmail(email);
    }
}
