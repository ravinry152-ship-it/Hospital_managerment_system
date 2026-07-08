package com.hospitalsystem.project.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString
public class AppointmentResponse {
    private Long id;

    @JsonProperty("patient_id")
    private Long patients_id;

    @JsonProperty("full_name")
    private String fullName;

    @JsonProperty("doctor_id")
    private Long doctorID;

    @JsonProperty("doctor_name")
    private String doctorName;

    @JsonProperty("date_time")
    private LocalDateTime dateTime;
}