package com.demo.employeemanagement.controller;

import java.util.List;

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

import com.demo.employeemanagement.dto.RoleDTO;
import com.demo.employeemanagement.service.RoleService;
import com.demo.employeemanagemnet.util.HttpStatusCode;
import com.demo.employeemanagemnet.util.ResponseModel;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "http://localhost:4200")
public class RoleController {

    private final RoleService roleService;
    private final HttpStatusCode httpStatusCode;

    @GetMapping
    public ResponseEntity<ResponseModel<List<RoleDTO>>> getAllRoles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {

        log.info("Begin RoleController -> getAllRoles() page: {}, size: {}, search: {}", 
                 page, size, search);

        ResponseModel<List<RoleDTO>> response = roleService.getAllRoles(page, size, search);

        return ResponseEntity
            .status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode()))
            .body(response);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ResponseModel<RoleDTO>> getRoleById(@PathVariable Long id) {
        log.info("Begin RoleController -> getRoleById() id: {}", id);
        ResponseModel<RoleDTO> response = roleService.getRoleById(id);
        log.info("End RoleController -> getRoleById() id: {}", id);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }

    @PostMapping
    public ResponseEntity<ResponseModel<RoleDTO>> createRole(@RequestBody RoleDTO roleDTO) {
        log.info("Begin RoleController -> createRole()");
        ResponseModel<RoleDTO> response = roleService.createRole(roleDTO);
        log.info("End RoleController -> createRole()");
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseModel<RoleDTO>> updateRole(@PathVariable Long id, @RequestBody RoleDTO roleDTO) {
        log.info("Begin RoleController -> updateRole() id: {}", id);
        ResponseModel<RoleDTO> response = roleService.updateRole(id, roleDTO);
        log.info("End RoleController -> updateRole() id: {}", id);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseModel<String>> deleteRole(@PathVariable Long id) {
        log.info("Begin RoleController -> deleteRole() id: {}", id);
        ResponseModel<String> response = roleService.deleteRole(id);
        log.info("End RoleController -> deleteRole() id: {}", id);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }
}