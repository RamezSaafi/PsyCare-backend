package com.proxym_it.healthcarecenter.Repository;

import com.proxym_it.healthcarecenter.Model.Doctor;
import com.proxym_it.healthcarecenter.Model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
    Optional<Doctor> findDoctorByFullName(String fullName);
    Doctor findDoctorByEmail(String email);

}
