package com.proxym_it.healthcarecenter.Repository;

import com.proxym_it.healthcarecenter.Model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient,Long> {
     Optional<Patient> findPatientByFullName(String fullName);
     Patient findPatientByEmail(String email);

}
