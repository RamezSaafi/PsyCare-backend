package com.proxym_it.healthcarecenter.Controllers;

import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Services.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/auth/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        Patient patient = patientService.getPatientById(id);
        if (patient != null)
        return new ResponseEntity<>(patient,HttpStatus.OK);
        else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        List<Patient> patients = patientService.getAllPatients();
        return new ResponseEntity<>(patients,HttpStatus.OK);
    }

    @PostMapping("/{id}/upload")
    public ResponseEntity<Patient> uploadProfilePic(@PathVariable Long id, @RequestParam("profilePic") MultipartFile profilePic) throws IOException {
        try {
            Patient patient = patientService.updatePatientProfilePic(id, profilePic);
            return new  ResponseEntity<>(patient,HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}/updateProfile")
    public ResponseEntity<Patient> updateProfile(@PathVariable Long id, @RequestBody Patient newPatient){
        Patient patient = patientService.updateProfile(id, newPatient);
        if (patient != null){
            return new ResponseEntity<>(patient,HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id){
        boolean deleted = patientService.deletePatient(id);

        if (deleted) {
            System.out.println("Deleted Successfully");
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            System.out.println("User not found");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
