package com.proxym_it.healthcarecenter.Controllers;

import com.proxym_it.healthcarecenter.DTO.AppointmentDTO;
import com.proxym_it.healthcarecenter.Model.Appointment;
import com.proxym_it.healthcarecenter.Repository.AppointmentRepository;
import com.proxym_it.healthcarecenter.Services.AppointmentService;
import com.proxym_it.healthcarecenter.Services.JwtService;
import com.proxym_it.healthcarecenter.Services.PatientService;
import com.proxym_it.healthcarecenter.Util.Status;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    @Autowired
    private JwtService jwtService;
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    PatientService patientService;

    // Get all appointments
    @GetMapping
    public ResponseEntity<List<AppointmentDTO>> getAllAppointments() {
        List<AppointmentDTO> appointments = appointmentService.getAllAppointments();
        return ResponseEntity.ok(appointments);
    }

    // Get an appointment by ID
    @GetMapping("/{id}")
    public ResponseEntity<AppointmentDTO> getAppointmentById(@PathVariable Long id) {
        AppointmentDTO appointment = appointmentService.getAppointmentById(id);
        return ResponseEntity.ok(appointment);
    }
    @GetMapping("/doctor/{doctorId}")
    public List<AppointmentDTO> getAppointmentsByDoctor(
            @PathVariable Long doctorId,
            @RequestParam LocalDateTime startDateTime,
            @RequestParam LocalDateTime endDateTime
    ) {
        return appointmentService.findAppointmentsByDoctor(doctorId, startDateTime, endDateTime);
    }
    // Create a new appointment
    @PostMapping
    public ResponseEntity<?> createAppointment(@RequestBody AppointmentDTO appointmentDTO, @RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        if (jwtService.extractRole(token).equals("PATIENT")) {
            AppointmentDTO createdAppointment = appointmentService.createAppointment(appointmentDTO);
            return ResponseEntity.status(201).body(createdAppointment);
        }
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("access denied");

    }

    // Update an existing appointment
    @PutMapping("/{id}")
    public ResponseEntity<AppointmentDTO> updateAppointment(
            @PathVariable Long id,
            @RequestBody AppointmentDTO appointmentDTO) {
        AppointmentDTO updatedAppointment = appointmentService.updateAppointment(id, appointmentDTO);
        return ResponseEntity.ok(updatedAppointment);
    }

    // Delete an appointment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/confirm")
    public ResponseEntity<?> confirmAppointment(@PathVariable Long id, @RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        if (jwtService.extractRole(token).equals("PATIENT")) {
            Appointment appointment = appointmentRepository.findById(id).orElse(null);
            Long PatientId = jwtService.extractId(token);
                if(PatientId.equals(appointment.getPatient().getId())) {
                AppointmentDTO updatedAppointment = appointmentService.confirmAppointment(id);
                return ResponseEntity.ok(updatedAppointment);
            }
        } return ResponseEntity.status(HttpStatus.FORBIDDEN).body("access denied");
    }
    @PutMapping("/{id}/cancel")
    public ResponseEntity<?> CancelAppointment(@PathVariable Long id, @RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
            Appointment appointment = appointmentRepository.findById(id).orElse(null);
            Long Id = jwtService.extractId(token);
            if(Id.equals(appointment.getPatient().getId())|| Id.equals(appointment.getDoctor().getId())) {
                AppointmentDTO updatedAppointment = appointmentService.cancelAppointment(id);
                return ResponseEntity.ok(updatedAppointment);

        } return ResponseEntity.status(HttpStatus.FORBIDDEN).body("access denied");
    }
    @GetMapping("/patient/{id}/statuses")
    public ResponseEntity<?> getAppointmentsByPatientIdAndStatuses(
            @PathVariable Long id,
            @RequestParam List<Status> statuses,
            @RequestHeader("Authorization") String token) {

        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Long extractedId = jwtService.extractId(token);

        if (extractedId.equals(id)) {
            List<AppointmentDTO> appointments = appointmentService.getAppointmentsByPatientIdAndStatuses(id, statuses.toArray(new Status[0]));
            return ResponseEntity.ok(appointments);
        }
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied");
    }
    @GetMapping("/doctor/{id}/statuses")
    public ResponseEntity<?> getAppointmentsByDoctorIdAndStatuses(
            @PathVariable Long id,
            @RequestParam List<Status> statuses,
            @RequestHeader("Authorization") String token) {

        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Long extractedId = jwtService.extractId(token);

        if (extractedId.equals(id)) {
            List<AppointmentDTO> appointments = appointmentService.getAppointmentsByDoctorIdAndStatuses(id, statuses.toArray(new Status[0]));
            return ResponseEntity.ok(appointments);
        }
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied");
    }
    @PutMapping("/{id}/completed")
    public ResponseEntity<?> CompletedAppointment(@PathVariable Long id, @RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Appointment appointment = appointmentRepository.findById(id).orElse(null);
        Long Id = jwtService.extractId(token);
        if(Id.equals(appointment.getDoctor().getId())) {
            AppointmentDTO updatedAppointment = appointmentService.completeAppointment(id);
            return ResponseEntity.ok(updatedAppointment);

        } return ResponseEntity.status(HttpStatus.FORBIDDEN).body("access denied");
    }
}

