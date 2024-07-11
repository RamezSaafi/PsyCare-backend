package com.proxym_it.healthcarecenter.Repository;

import com.proxym_it.healthcarecenter.Model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Long> {

}
