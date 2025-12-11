package com.demo.employeemanagement.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.demo.employeemanagement.dto.EmployeeDTO;
import com.demo.employeemanagemnet.util.ResponseModel;

public interface EmployeeService {

	ResponseModel<List<EmployeeDTO>> getAllEmployees(int page, int size, String search, Long roleId);

	ResponseModel<EmployeeDTO> getEmployeeById(Long id);

	ResponseModel<EmployeeDTO> createEmployee(EmployeeDTO employeeDTO);

	ResponseModel<EmployeeDTO> updateEmployee(Long id, EmployeeDTO employeeDTO);

	ResponseModel<String> deleteEmployee(Long id);
}