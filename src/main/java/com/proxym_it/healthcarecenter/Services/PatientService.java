package com.proxym_it.healthcarecenter.Services;

import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Repository.PatientRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;


    public PatientService(PatientRepository patientRepository,PasswordEncoder passwordEncoder) {
        this.patientRepository = patientRepository;
        this.passwordEncoder=passwordEncoder;
    }
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient not found"));
    }
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
//    public boolean deletePatient(Long id) {
//        Optional<Patient> patientOptional = patientRepository.findById(id);
//
//        if (patientOptional.isPresent()) {
//            patientRepository.deleteById(id);
//            return true;
//        } else {
//            return false;
//        }
//    }
}
