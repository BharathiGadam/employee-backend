package com.demo.employeemanagement.service;

import java.util.List;

import com.demo.employeemanagement.dto.ProjectDTO;
import com.demo.employeemanagemnet.util.ResponseModel;

public interface ProjectService {

    ResponseModel<List<ProjectDTO>> getAllProjects(int page, int size, String search, String status);

    ResponseModel<ProjectDTO> getProjectById(Long id);

    ResponseModel<ProjectDTO> createProject(ProjectDTO projectDTO);

    ResponseModel<ProjectDTO> updateProject(Long id, ProjectDTO projectDTO);

    ResponseModel<String> deleteProject(Long id);
}