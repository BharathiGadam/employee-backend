package com.demo.employeemanagement.service;

import java.util.List;

import com.demo.employeemanagement.dto.TaskDTO;
import com.demo.employeemanagemnet.util.ResponseModel;

public interface TaskService {

    ResponseModel<List<TaskDTO>> getAllTasks(int page, int size, String search, Long projectId, Long assignedToId);

    ResponseModel<TaskDTO> getTaskById(Long id);

    ResponseModel<TaskDTO> saveTask(TaskDTO taskDTO);

    ResponseModel<TaskDTO> updateTask(Long id, TaskDTO taskDTO);

    ResponseModel<String> deleteTask(Long id);
}