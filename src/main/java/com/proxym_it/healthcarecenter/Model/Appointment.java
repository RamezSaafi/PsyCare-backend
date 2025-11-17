package com.proxym_it.healthcarecenter.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.proxym_it.healthcarecenter.Util.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "appointment", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"appointment_date_time"})
})
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm")
    private Date appointmentDateTime;


    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;
}
