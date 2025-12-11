package com.demo.employeemanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.demo.employeemanagement.dto.TaskDTO;
import com.demo.employeemanagement.service.TaskService;
import com.demo.employeemanagemnet.util.HttpStatusCode;
import com.demo.employeemanagemnet.util.ResponseModel;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "http://localhost:4200")
public class TaskController {

    private final TaskService taskService;
    private final HttpStatusCode httpStatusCode;

    @GetMapping
    public ResponseEntity<ResponseModel<List<TaskDTO>>> getAllTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false) Long assignedToId
    ) {
        log.info("Begin TaskController -> getAllTasks()");
        ResponseModel<List<TaskDTO>> response = taskService.getAllTasks(page, size, search, projectId, assignedToId);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseModel<TaskDTO>> getTaskById(@PathVariable Long id) {
        log.info("Begin TaskController -> getTaskById() id: {}", id);
        ResponseModel<TaskDTO> response = taskService.getTaskById(id);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }

    @PostMapping
    public ResponseEntity<ResponseModel<TaskDTO>> saveTask(@RequestBody TaskDTO dto) {
        log.info("Begin TaskController -> saveTask()");
        ResponseModel<TaskDTO> response = taskService.saveTask(dto);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseModel<TaskDTO>> updateTask(
            @PathVariable Long id,
            @RequestBody TaskDTO dto
    ) {
        log.info("Begin TaskController -> updateTask()");
        ResponseModel<TaskDTO> response = taskService.updateTask(id, dto);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseModel<String>> deleteTask(@PathVariable Long id) {
        log.info("Begin TaskController -> deleteTask()");
        ResponseModel<String> response = taskService.deleteTask(id);
        return ResponseEntity.status(httpStatusCode.getHttpStatusFromCode(response.getStatusCode())).body(response);
    }
}