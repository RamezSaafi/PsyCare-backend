package com.proxym_it.healthcarecenter.Services;

import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Repository.PatientRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Date;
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
        return patientRepository.findById(id).orElse(null);
    }
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
    public boolean deletePatient(Long id) {
        Optional<Patient> patientOptional = patientRepository.findById(id);

        if (patientOptional.isPresent()) {
            patientRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
    public byte[] loadCommonProfilePic() throws IOException {
        Path path = Path.of("C:\\Users\\ASUS\\Desktop\\HealthCareCenterProject\\health-center-backend\\src\\main\\java\\com\\proxym_it\\healthcarecenter\\Util\\CommonProfilePic.png");
        return Files.readAllBytes(path);
    }
    public byte[] getProfilePic(Long id) {
        Patient patient= patientRepository.findById(id).orElse(null);
        if(patient != null)
            return patient.getProfilePic();
        else
            return null;
    }

    public Patient updatePatientProfilePic(Long id, MultipartFile profilePic) throws IOException {
        Patient patient = patientRepository.findById(id).orElse(null);
        if (patient != null) {
            patient.setProfilePic(profilePic);
            patientRepository.save(patient);
        }
        return patient;
    }
    public Patient updateProfile(Long id, Patient newPatient){
        Patient patient = patientRepository.findById(id).orElse(null);
        if(patient != null) {
            patient.setFullName(newPatient.getFullName());
            patient.setEmail(newPatient.getEmail());
            patient.setPhoneNum(newPatient.getPhoneNum());
            patient.setDateB(newPatient.getDateB());
            patientRepository.save(patient);
        }
        return patient;
    }
}
