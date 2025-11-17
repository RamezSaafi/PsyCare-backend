package com.proxym_it.healthcarecenter.Repository;

import com.proxym_it.healthcarecenter.Model.Appointment;
import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Util.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPatientIdAndStatusIn(Long patientId, List<Status> statuses);
    List<Appointment> findByDoctorIdAndAppointmentDateTimeBetween(Long doctorId, LocalDateTime startDateTime, LocalDateTime endDateTime);

    List<Appointment> findByDoctorIdAndStatusIn(Long doctorId, List<Status> statuses);
}
