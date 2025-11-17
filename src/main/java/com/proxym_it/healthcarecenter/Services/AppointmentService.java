package com.proxym_it.healthcarecenter.Services;

import com.proxym_it.healthcarecenter.DTO.AppointmentDTO;
import com.proxym_it.healthcarecenter.Model.Appointment;
import com.proxym_it.healthcarecenter.Model.Doctor;
import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Repository.AppointmentRepository;
import com.proxym_it.healthcarecenter.Repository.DoctorRepository;
import com.proxym_it.healthcarecenter.Repository.PatientRepository;
import com.proxym_it.healthcarecenter.Util.Status;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private DoctorRepository doctorRepository;

    public List<AppointmentDTO> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public AppointmentDTO getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        return convertToDTO(appointment);
    }

    public List<AppointmentDTO> findAppointmentsByDoctor(Long doctorId, LocalDateTime startDateTime, LocalDateTime endDateTime) {
        List<Appointment> appointments = appointmentRepository.findByDoctorIdAndAppointmentDateTimeBetween(doctorId, startDateTime, endDateTime);
        return appointments.stream()
                .map(this::convertToDTO)
                .toList();
    }

    public AppointmentDTO createAppointment(AppointmentDTO appointmentDTO) {
        Doctor doctor = doctorRepository.findById(appointmentDTO.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepository.findById(appointmentDTO.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDateTime(appointmentDTO.getAppointmentDateTime());
        appointment.setStatus(Status.PENDING);

        Appointment savedAppointment = appointmentRepository.save(appointment);
        return convertToDTO(savedAppointment);
    }

    public AppointmentDTO updateAppointment(Long id, AppointmentDTO appointmentDTO) {
        Appointment existingAppointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        existingAppointment.setPatient(patientRepository.findById(appointmentDTO.getPatientId()).orElse(null));
        existingAppointment.setDoctor(doctorRepository.findById(appointmentDTO.getDoctorId()).orElse(null));
        existingAppointment.setAppointmentDateTime(appointmentDTO.getAppointmentDateTime());
        Appointment updatedAppointment = appointmentRepository.save(existingAppointment);
        return convertToDTO(updatedAppointment);
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        appointmentRepository.deleteById(id);
    }

    public AppointmentDTO confirmAppointment(Long id) {
        Appointment existingAppointment = appointmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found"));
        existingAppointment.setStatus(Status.CONFIRMED);
        Appointment updatedAppointment = appointmentRepository.save(existingAppointment);
        return convertToDTO(updatedAppointment);
    }
    public AppointmentDTO cancelAppointment(Long id) {
        Appointment existingAppointment = appointmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found"));
        existingAppointment.setStatus(Status.CANCELED);
        Appointment updatedAppointment = appointmentRepository.save(existingAppointment);
        return convertToDTO(updatedAppointment);
    }
    public AppointmentDTO completeAppointment(Long id) {
        Appointment existingAppointment = appointmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found"));
        existingAppointment.setStatus(Status.COMPLETED);
        Appointment updatedAppointment = appointmentRepository.save(existingAppointment);
        return convertToDTO(updatedAppointment);
    }

    public List<AppointmentDTO> getAppointmentsByPatientIdAndStatuses(Long patientId, Status... statuses) {
        List<Appointment> appointments = appointmentRepository.findByPatientIdAndStatusIn(patientId, Arrays.asList(statuses));
        return appointments.stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    private AppointmentDTO convertToDTO(Appointment appointment) {
        AppointmentDTO dto = new AppointmentDTO();
        dto.setId(appointment.getId());
        dto.setPatientId(appointment.getPatient().getId());
        dto.setDoctorId(appointment.getDoctor().getId());
        dto.setAppointmentDateTime(appointment.getAppointmentDateTime());
        dto.setStatus(appointment.getStatus());
        return dto;
    }

    public List<AppointmentDTO> getAppointmentsByDoctorIdAndStatuses(Long doctorId, Status... statuses) {
        List<Appointment> appointments = appointmentRepository.findByDoctorIdAndStatusIn(doctorId, Arrays.asList(statuses));
        return appointments.stream().map(this::convertToDTO).collect(Collectors.toList());
    }
}
