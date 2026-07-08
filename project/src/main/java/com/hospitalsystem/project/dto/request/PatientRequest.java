package com.hospitalsystem.project.dto.request;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@Getter
@Setter
@ToString
public class PatientRequest {
    @JsonProperty("full_name")
    @Column(name= "full_name")
    private String FullName;
    @JsonProperty("gender")
    @Column(name= "gender")
    private String gender;
    @JsonProperty("date_of_birth")
    @Column(name = "date_of_birth")
    private String date_of_birth;
    @JsonProperty("phone_number")
    @Column(name= " phone_number")
    private String phone_number;
    @JsonProperty("address")
    @Column(name="address")
    private String address;
    @JsonProperty("blood_type")
    @Column(name = "blood_type")
    private String blood_type;
}
