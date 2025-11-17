package com.proxym_it.healthcarecenter.Controllers;

import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Services.JwtService;
import com.proxym_it.healthcarecenter.Services.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final JwtService jwtService;
    private final PatientService patientService;

    public PatientController(JwtService jwtService, PatientService patientService) {
        this.jwtService = jwtService;
        this.patientService = patientService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPatientById(@PathVariable Long id, @RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        String email = jwtService.extractEmail(token);
        Patient patient = patientService.getPatientById(id);
        String role= jwtService.extractRole(token);
        if (patient != null) {
            if (patient.getEmail().equals(email) || role.equals("HEALTHCARE_PROVIDER")) {
                return ResponseEntity.ok(patient);
            } else {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Forbidden: You are not authorized to view this patient");
            }
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Patient not found");
        }
    }

    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        List<Patient> patients = patientService.getAllPatients();
        return ResponseEntity.ok(patients);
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
        Patient patient = patientService.getPatientById(id);

        if (patient == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Patient not found");
        }

        if (!patient.getEmail().equals(email)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Forbidden: You are not authorized to perform this action");
        }

        try {
            patient = patientService.updatePatientProfilePic(id, profilePic);
            return ResponseEntity.ok(patient);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error uploading profile picture");
        }
    }

    @PutMapping("/{id}/updateProfile")
    public ResponseEntity<?> updateProfile(
            @PathVariable Long id,
            @RequestBody Patient newPatient,
            @RequestHeader("Authorization") String token) {

        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        String email = jwtService.extractEmail(token);
        Patient patient = patientService.getPatientById(id);

        if (patient == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Patient not found");
        }

        if (!patient.getEmail().equals(email)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Forbidden: You are not authorized to perform this action");
        }

        patient = patientService.updateProfile(id, newPatient);

        if (patient != null) {
            return ResponseEntity.ok(patient);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating patient profile");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePatient(@PathVariable Long id, @RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        String email = jwtService.extractEmail(token);
        Patient patient = patientService.getPatientById(id);
        if (patient != null && patient.getEmail().equals(email)) {
            boolean deleted = patientService.deletePatient(id);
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
