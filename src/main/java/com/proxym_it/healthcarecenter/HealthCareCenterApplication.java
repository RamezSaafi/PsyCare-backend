package com.proxym_it.healthcarecenter;


import com.proxym_it.healthcarecenter.Repository.AppointmentRepository;
import com.proxym_it.healthcarecenter.Repository.DoctorRepository;
import com.proxym_it.healthcarecenter.Repository.PatientRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;



@SpringBootApplication
public class HealthCareCenterApplication implements CommandLineRunner {
	private final AppointmentRepository appointmentRepository;
	private final DoctorRepository doctorRepository;
	private final PatientRepository patientRepository;
	private final PasswordEncoder passwordEncoder;

    public HealthCareCenterApplication(AppointmentRepository appointmentRepository, PatientRepository patientRepository, DoctorRepository doctorRepository, DoctorRepository doctorRepository1, PatientRepository patientRepository1, PasswordEncoder passwordEncoder) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public static void main(String[] args) {
		SpringApplication.run(HealthCareCenterApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//	patientRepository.save(new Patient(null,"Ramez Saafi3","saafiramez2@gmail.com","+21650398380",Date.valueOf(LocalDate.of(2002,6,13)),passwordEncoder.encode("12345"),"Male",Role.PATIENT, null));
//	appointmentRepository.save(new Appointment(null,patientRepository.findById(8L).orElse(null),doctorRepository.findById(1L).orElse(null),null,null));
	}
}
