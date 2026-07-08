package com.hospitalsystem.project.dto.response;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class DepartmentResponse {
    private Long id;
    @JsonProperty("department_name")
    private String departmentName;
}
