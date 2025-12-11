package com.demo.employeemanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
	private Long id;
    private String name;
    private String email;
    private String phone;
    private Long roleId;
    private String roleName;
}

