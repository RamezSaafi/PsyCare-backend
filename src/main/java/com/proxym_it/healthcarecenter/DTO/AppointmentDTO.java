package com.proxym_it.healthcarecenter.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.proxym_it.healthcarecenter.Util.Status;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;


import java.util.Date;
@Data
public class AppointmentDTO {

    private Long id;
    private Status status;
    private Long patientId;
    private Long doctorId;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm")
    private Date appointmentDateTime;



}

