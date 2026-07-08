package com.hospitalsystem.project.dto.request;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class AppointmentRequest {

    @JsonProperty("patient_id")
    private Long patientId;
    @JsonProperty("doctor_id")
    private Long doctorId;
}
