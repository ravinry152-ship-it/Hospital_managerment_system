package com.hospitalsystem.project.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class DepartmentRequest {
    @JsonProperty("department_name")
    private String departmentName;
}

