package com.demo.employeemanagement.serviceimpl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.demo.employeemanagement.dto.ProjectDTO;
import com.demo.employeemanagement.entity.Project;
import com.demo.employeemanagement.repo.ProjectRepository;
import com.demo.employeemanagement.service.ProjectService;
import com.demo.employeemanagemnet.util.ResponseModel;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    @Override
    public ResponseModel<List<ProjectDTO>> getAllProjects(int page, int size, String search, String status) {

        log.info("Begin ProjectService -> getAllProjects() using native query");

        ResponseModel<List<ProjectDTO>> response = new ResponseModel<>();

        try {
            Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());

            Page<Project> projectPage =
                    projectRepository.findAllProjectsNative(search, status, pageable);

            Page<ProjectDTO> dtoPage = projectPage.map(this::convertToDTO);

            if (dtoPage.isEmpty()) {
                response.setStatusCode(HttpStatus.NO_CONTENT.toString());
                response.setMessage("No projects found");
            } else {
                response.setStatusCode(HttpStatus.OK.toString());
                response.setMessage("Projects fetched successfully");
            }

            response.setData(dtoPage.getContent());
	        response.setPageNumber(projectPage.getNumber());           // current page
	        response.setPageSize(projectPage.getSize());               // page size
	        response.setTotalCount(projectPage.getTotalElements()); 
	        response.setSortedBy(projectPage.getSort().toString());

        } catch (Exception e) {
            log.error("Error in getAllProjects()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage("Something went wrong");
        }

        return response;
    }

    @Override
    public ResponseModel<ProjectDTO> getProjectById(Long id) {
        log.info("Begin ProjectService -> getProjectById() id: {}", id);

        ResponseModel<ProjectDTO> response = new ResponseModel<>();

        try {
            Project project = projectRepository.findById(id).orElse(null);

            if (project == null) {
                response.setStatusCode(HttpStatus.NOT_FOUND.toString());
                response.setMessage("Project not found with id: " + id);
                return response;
            }

            response.setStatusCode(HttpStatus.OK.toString());
            response.setMessage("Project fetched successfully");
            response.setData(convertToDTO(project));

        } catch (Exception e) {
            log.error("Error in getProjectById()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage(e.getMessage());
        }

        return response;
    }

    @Override
    public ResponseModel<ProjectDTO> createProject(ProjectDTO dto) {
        log.info("Begin ProjectService -> createProject()");

        ResponseModel<ProjectDTO> response = new ResponseModel<>();

        try {
            Project project = new Project();
            project.setName(dto.getName());
            project.setDescription(dto.getDescription());
            project.setStartDate(dto.getStartDate());
            project.setEndDate(dto.getEndDate());
            project.setStatus(dto.getStatus());

            Project saved = projectRepository.save(project);

            response.setStatusCode(HttpStatus.CREATED.toString());
            response.setMessage("Project created successfully");
            response.setData(convertToDTO(saved));

        } catch (Exception e) {
            log.error("Error in createProject()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage("Something went wrong");
        }

        return response;
    }

    @Override
    public ResponseModel<ProjectDTO> updateProject(Long id, ProjectDTO dto) {
        log.info("Begin ProjectService -> updateProject() id: {}", id);

        ResponseModel<ProjectDTO> response = new ResponseModel<>();

        try {
            Project project = projectRepository.findById(id).orElse(null);

            if (project == null) {
                response.setStatusCode(HttpStatus.NOT_FOUND.toString());
                response.setMessage("Project not found with id: " + id);
                return response;
            }

            project.setName(dto.getName());
            project.setDescription(dto.getDescription());
            project.setStartDate(dto.getStartDate());
            project.setEndDate(dto.getEndDate());
            project.setStatus(dto.getStatus());

            Project updated = projectRepository.save(project);

            response.setStatusCode(HttpStatus.OK.toString());
            response.setMessage("Project updated successfully");
            response.setData(convertToDTO(updated));

        } catch (Exception e) {
            log.error("Error in updateProject()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage(e.getMessage());
        }

        return response;
    }

    @Override
    public ResponseModel<String> deleteProject(Long id) {
        log.info("Begin ProjectService -> deleteProject() id: {}", id);

        ResponseModel<String> response = new ResponseModel<>();

        try {
            if (!projectRepository.existsById(id)) {
                response.setStatusCode(HttpStatus.NOT_FOUND.toString());
                response.setMessage("Project not found with id: " + id);
                return response;
            }

            projectRepository.deleteById(id);

            response.setStatusCode(HttpStatus.OK.toString());
            response.setMessage("Project deleted successfully");

        } catch (Exception e) {
            log.error("Error in deleteProject()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage("Cannot delete project. It may be assigned to employees or tasks.");
        }

        return response;
    }

    private ProjectDTO convertToDTO(Project project) {
        ProjectDTO dto = new ProjectDTO();

        dto.setId(project.getId());
        dto.setName(project.getName());
        dto.setDescription(project.getDescription());
        dto.setStartDate(project.getStartDate());
        dto.setEndDate(project.getEndDate());
        dto.setStatus(project.getStatus());

        return dto;
    }
}