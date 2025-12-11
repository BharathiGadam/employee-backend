package com.demo.employeemanagement.serviceimpl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.demo.employeemanagement.dto.TaskDTO;
import com.demo.employeemanagement.entity.Employee;
import com.demo.employeemanagement.entity.Project;
import com.demo.employeemanagement.entity.Task;
import com.demo.employeemanagement.repo.EmployeeRepository;
import com.demo.employeemanagement.repo.ProjectRepository;
import com.demo.employeemanagement.repo.TaskRepository;
import com.demo.employeemanagement.service.TaskService;
import com.demo.employeemanagemnet.util.ResponseModel;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public ResponseModel<List<TaskDTO>> getAllTasks(int page, int size, String search, Long projectId, Long assignedToId) {

        log.info("Begin TaskService -> getAllTasks()");

        ResponseModel<List<TaskDTO>> response = new ResponseModel<>();

        try {
            Pageable pageable = PageRequest.of(page, size, Sort.by("title").ascending());

            Page<Task> taskPage =
                    taskRepository.findAllTasksNative(search, projectId, assignedToId, pageable);

            Page<TaskDTO> dtoPage = taskPage.map(this::convertToDTO);

            if (dtoPage.isEmpty()) {
                response.setStatusCode(HttpStatus.NO_CONTENT.toString());
                response.setMessage("No tasks found");
            } else {
                response.setStatusCode(HttpStatus.OK.toString());
                response.setMessage("Tasks fetched successfully");
            }

            response.setData(dtoPage.getContent());
	        response.setPageNumber(taskPage.getNumber());           // current page
	        response.setPageSize(taskPage.getSize());               // page size
	        response.setTotalCount(taskPage.getTotalElements()); 
	        response.setSortedBy(taskPage.getSort().toString());

        } catch (Exception e) {
            log.error("Error in getAllTasks()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage("Something went wrong");
        }

        return response;
    }

    @Override
    public ResponseModel<TaskDTO> getTaskById(Long id) {
        log.info("Begin TaskService -> getTaskById() id: {}", id);

        ResponseModel<TaskDTO> response = new ResponseModel<>();

        try {
            Task task = taskRepository.findById(id).orElse(null);

            if (task == null) {
                response.setStatusCode(HttpStatus.NOT_FOUND.toString());
                response.setMessage("Task not found with id: " + id);
                return response;
            }

            response.setStatusCode(HttpStatus.OK.toString());
            response.setMessage("Task fetched successfully");
            response.setData(convertToDTO(task));

        } catch (Exception e) {
            log.error("Error in getTaskById()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage(e.getMessage());
        }

        return response;
    }

    @Override
    public ResponseModel<TaskDTO> saveTask(TaskDTO dto) {

        log.info("Begin TaskService -> createTask()");

        ResponseModel<TaskDTO> response = new ResponseModel<>();

        try {
            Project project = projectRepository.findById(dto.getProjectId()).orElse(null);
            if (project == null) {
                response.setStatusCode(HttpStatus.BAD_REQUEST.toString());
                response.setMessage("Invalid projectId: " + dto.getProjectId());
                return response;
            }

            Employee employee = null;
            if (dto.getAssignedToId() != null) {
                employee = employeeRepository.findById(dto.getAssignedToId()).orElse(null);
                if (employee == null) {
                    response.setStatusCode(HttpStatus.BAD_REQUEST.toString());
                    response.setMessage("Invalid assignedToId: " + dto.getAssignedToId());
                    return response;
                }
            }

            Task task = new Task();
            task.setTitle(dto.getTitle());
            task.setDescription(dto.getDescription());
            task.setStatus(dto.getStatus());
            task.setDueDate(dto.getDueDate());
            task.setProject(project);
            task.setAssignedTo(employee);

            Task saved = taskRepository.save(task);

            response.setStatusCode(HttpStatus.CREATED.toString());
            response.setMessage("Task created successfully");
            response.setData(convertToDTO(saved));

        } catch (Exception e) {
            log.error("Error in createTask()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage("Something went wrong");
        }

        return response;
    }

    @Override
    public ResponseModel<TaskDTO> updateTask(Long id, TaskDTO dto) {

        log.info("Begin TaskService -> updateTask() id: {}", id);

        ResponseModel<TaskDTO> response = new ResponseModel<>();

        try {
            Task task = taskRepository.findById(id).orElse(null);
            if (task == null) {
                response.setStatusCode(HttpStatus.NOT_FOUND.toString());
                response.setMessage("Task not found with id: " + id);
                return response;
            }

            Project project = projectRepository.findById(dto.getProjectId()).orElse(null);
            if (project == null) {
                response.setStatusCode(HttpStatus.BAD_REQUEST.toString());
                response.setMessage("Invalid projectId: " + dto.getProjectId());
                return response;
            }

            Employee employee = null;
            if (dto.getAssignedToId() != null) {
                employee = employeeRepository.findById(dto.getAssignedToId()).orElse(null);
                if (employee == null) {
                    response.setStatusCode(HttpStatus.BAD_REQUEST.toString());
                    response.setMessage("Invalid assignedToId: " + dto.getAssignedToId());
                    return response;
                }
            }

            task.setTitle(dto.getTitle());
            task.setDescription(dto.getDescription());
            task.setStatus(dto.getStatus());
            task.setDueDate(dto.getDueDate());
            task.setProject(project);
            task.setAssignedTo(employee);

            Task updated = taskRepository.save(task);

            response.setStatusCode(HttpStatus.OK.toString());
            response.setMessage("Task updated successfully");
            response.setData(convertToDTO(updated));

        } catch (Exception e) {
            log.error("Error in updateTask()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage("Something went wrong");
        }

        return response;
    }

    @Override
    public ResponseModel<String> deleteTask(Long id) {

        log.info("Begin TaskService -> deleteTask() id: {}", id);

        ResponseModel<String> response = new ResponseModel<>();

        try {
            if (!taskRepository.existsById(id)) {
                response.setStatusCode(HttpStatus.NOT_FOUND.toString());
                response.setMessage("Task not found with id: " + id);
                return response;
            }

            taskRepository.deleteById(id);

            response.setStatusCode(HttpStatus.OK.toString());
            response.setMessage("Task deleted successfully");

        } catch (Exception e) {
            log.error("Error in deleteTask()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage("Task cannot be deleted");
        }

        return response;
    }

    private TaskDTO convertToDTO(Task task) {
        TaskDTO dto = new TaskDTO();

        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setDueDate(task.getDueDate());

        dto.setProjectId(task.getProject().getId());
        dto.setProjectName(task.getProject().getName());

        if (task.getAssignedTo() != null) {
            dto.setAssignedToId(task.getAssignedTo().getId());
            dto.setAssignedToName(task.getAssignedTo().getName());
        }

        return dto;
    }
}