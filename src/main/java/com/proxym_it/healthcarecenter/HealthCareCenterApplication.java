package com.proxym_it.healthcarecenter;

import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Repository.PatientRepository;
import com.proxym_it.healthcarecenter.Util.Role;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.security.Security;
import java.sql.Date;
import java.time.LocalDate;

@SpringBootApplication
public class HealthCareCenterApplication implements CommandLineRunner {
	private final PatientRepository patientRepository;
	private final PasswordEncoder passwordEncoder;

    public HealthCareCenterApplication(PatientRepository patientRepository, PasswordEncoder passwordEncoder) {
        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public static void main(String[] args) {
		SpringApplication.run(HealthCareCenterApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		//patientRepository.save(new Patient(null,"Ramez Saafi3","saafiramez2@gmail.com","+21650398380",Date.valueOf(LocalDate.of(2002,6,13)),passwordEncoder.encode("12345"),"Male",Role.PATIENT.name(), null));

	}
}
