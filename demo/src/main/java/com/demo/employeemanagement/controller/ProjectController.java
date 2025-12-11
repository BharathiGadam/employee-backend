package com.demo.employeemanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.demo.employeemanagement.dto.ProjectDTO;
import com.demo.employeemanagement.service.ProjectService;
import com.demo.employeemanagemnet.util.HttpStatusCode;
import com.demo.employeemanagemnet.util.ResponseModel;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "http://localhost:4200")
public class ProjectController {

    private final ProjectService projectService;
    private final HttpStatusCode httpStatusCode;

    @GetMapping
    public ResponseEntity<ResponseModel<List<ProjectDTO>>> getAllProjects(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status) {

        log.info("Begin ProjectController -> getAllProjects()");
        
        ResponseModel<List<ProjectDTO>> response =
                projectService.getAllProjects(page, size, search, status);

        return ResponseEntity
                .status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode()))
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseModel<ProjectDTO>> getProjectById(@PathVariable Long id) {
        ResponseModel<ProjectDTO> response = projectService.getProjectById(id);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode()))
                .body(response);
    }

    @PostMapping
    public ResponseEntity<ResponseModel<ProjectDTO>> createProject(@RequestBody ProjectDTO dto) {
        ResponseModel<ProjectDTO> response = projectService.createProject(dto);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode()))
                .body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseModel<ProjectDTO>> updateProject(@PathVariable Long id,
                                                                   @RequestBody ProjectDTO dto) {
        ResponseModel<ProjectDTO> response = projectService.updateProject(id, dto);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode()))
                .body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseModel<String>> deleteProject(@PathVariable Long id) {
        ResponseModel<String> response = projectService.deleteProject(id);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode()))
                .body(response);
    }
}