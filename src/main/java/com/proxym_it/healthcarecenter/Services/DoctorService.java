package com.proxym_it.healthcarecenter.Services;

import com.proxym_it.healthcarecenter.Model.Doctor;
import com.proxym_it.healthcarecenter.Repository.DoctorRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.print.Doc;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;


    public DoctorService(DoctorRepository doctorRepository,PasswordEncoder passwordEncoder) {
        this.doctorRepository = doctorRepository;
        this.passwordEncoder=passwordEncoder;
    }
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
    public boolean deleteDoctor(Long id) {
        Optional<Doctor> doctorOptional = doctorRepository.findById(id);

        if (doctorOptional.isPresent()) {
            doctorRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
    public byte[] loadCommonProfilePic() throws IOException {
        Path path = Path.of("src/main/resources/static/images/CommonProfilePic.png");
        return Files.readAllBytes(path);
    }
    public byte[] getProfilePic(Long id) {
        Doctor doctor= doctorRepository.findById(id).orElse(null);
        if(doctor != null)
            return doctor.getProfilePic();
        else
            return null;
    }

    public Doctor updateDoctorProfilePic(Long id, MultipartFile profilePic) throws IOException {
        Doctor doctor = doctorRepository.findById(id).orElse(null);
        if (doctor != null) {
            doctor.setProfilePic(profilePic);
            doctorRepository.save(doctor);
        }
        return doctor;
    }
    public Doctor updateProfile(Long id, Doctor newDoctor) {
        Doctor doctor = doctorRepository.findById(id).orElse(null);
        if (doctor != null) {
            if (newDoctor.getFullName() != null) {
                doctor.setFullName(newDoctor.getFullName());
            }
            if (newDoctor.getEmail() != null) {
                doctor.setEmail(newDoctor.getEmail());
            }
            if (newDoctor.getPhoneNum() != null) {
                doctor.setPhoneNum(newDoctor.getPhoneNum());
            }
            doctorRepository.save(doctor);
        }
        return doctor;
    }

}
