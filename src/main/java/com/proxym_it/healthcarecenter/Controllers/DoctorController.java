package com.proxym_it.healthcarecenter.Controllers;

import com.proxym_it.healthcarecenter.Model.Doctor;
import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Services.JwtService;
import com.proxym_it.healthcarecenter.Services.DoctorService;
import com.proxym_it.healthcarecenter.Services.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final JwtService jwtService;
    private final DoctorService doctorService;
    private final PatientService patientService;

    public DoctorController(JwtService jwtService, DoctorService doctorService, PatientService patientService) {
        this.jwtService = jwtService;
        this.doctorService = doctorService;
        this.patientService = patientService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDoctorById(@PathVariable Long id, @RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        String email = jwtService.extractEmail(token);
        String role= jwtService.extractRole(token);
        Doctor doctor = doctorService.getDoctorById(id);
        if (doctor != null) {
            if (doctor.getEmail().equals(email) || role.equals("PATIENT")) {
                return ResponseEntity.ok(doctor);
            } else {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Forbidden: You are not authorized to view this doctor");
            }
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Doctor not found");
        }
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();
        return ResponseEntity.ok(doctors);
    }

    @PostMapping("/{id}/upload")
    public ResponseEntity<?> uploadProfilePic(
            @PathVariable Long id,
            @RequestParam("profilePic") MultipartFile profilePic,
            @RequestHeader("Authorization") String token) throws IOException {

        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        String email = jwtService.extractEmail(token);
        Doctor doctor = doctorService.getDoctorById(id);

        if (doctor == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Doctor not found");
        }

        if (!doctor.getEmail().equals(email)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Forbidden: You are not authorized to perform this action");
        }

        try {
            doctor = doctorService.updateDoctorProfilePic(id, profilePic);
            return ResponseEntity.ok(doctor);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error uploading profile picture");
        }
    }

    @PutMapping("/{id}/updateProfile")
    public ResponseEntity<?> updateProfile(
            @PathVariable Long id,
            @RequestBody Doctor newDoctor,
            @RequestHeader("Authorization") String token) {

        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        String email = jwtService.extractEmail(token);
        Doctor doctor = doctorService.getDoctorById(id);

        if (doctor == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Doctor not found");
        }

        if (!doctor.getEmail().equals(email)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Forbidden: You are not authorized to perform this action");
        }

        doctor = doctorService.updateProfile(id, newDoctor);

        if (doctor != null) {
            return ResponseEntity.ok(doctor);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating doctor profile");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDoctor(@PathVariable Long id, @RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        String email = jwtService.extractEmail(token);
        Doctor doctor = doctorService.getDoctorById(id);
        if (doctor != null && doctor.getEmail().equals(email)) {
            boolean deleted = doctorService.deleteDoctor(id);
            if (deleted) {
                return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
            }
        } else {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Forbidden: You are not authorized to perform this action");
        }
    }

}
