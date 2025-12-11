package com.demo.employeemanagement.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.employeemanagement.dto.EmployeeDTO;
import com.demo.employeemanagement.dto.RoleDTO;
import com.demo.employeemanagement.service.EmployeeService;
import com.demo.employeemanagemnet.util.HttpStatusCode;
import com.demo.employeemanagemnet.util.ResponseModel;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final HttpStatusCode httpStatusCode;
    @GetMapping
    public ResponseEntity<ResponseModel<List<EmployeeDTO>>> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long roleId) {

        log.info("Begin EmployeeController -> getAllEmployees() page: {}, size: {}, search: {}, roleId: {}", page, size, search, roleId);
        ResponseModel<List<EmployeeDTO>> response = employeeService.getAllEmployees(page, size, search, roleId);
        log.info("End EmployeeController -> getAllEmployees()");
        return ResponseEntity
            .status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode()))
            .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseModel<EmployeeDTO>> getEmployeeById(@PathVariable Long id) {
        log.info("Begin EmployeeController -> getEmployeeById() id: {}", id);
        ResponseModel<EmployeeDTO> response = employeeService.getEmployeeById(id);
        log.info("End EmployeeController -> getEmployeeById() id: {}", id);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }

    @PostMapping
    public ResponseEntity<ResponseModel<EmployeeDTO>> createEmployee(@RequestBody EmployeeDTO employeeDTO) {
        log.info("Begin EmployeeController -> createEmployee()");
        ResponseModel<EmployeeDTO> response = employeeService.createEmployee(employeeDTO);
        log.info("End EmployeeController -> createEmployee()");
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseModel<EmployeeDTO>> updateEmployee(@PathVariable Long id, @RequestBody EmployeeDTO employeeDTO) {
        log.info("Begin EmployeeController -> updateEmployee() id: {}", id);
        ResponseModel<EmployeeDTO> response = employeeService.updateEmployee(id, employeeDTO);
        log.info("End EmployeeController -> updateEmployee() id: {}", id);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseModel<String>> deleteEmployee(@PathVariable Long id) {
        log.info("Begin EmployeeController -> deleteEmployee() id: {}", id);
        ResponseModel<String> response = employeeService.deleteEmployee(id);
        log.info("End EmployeeController -> deleteEmployee() id: {}", id);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }
}