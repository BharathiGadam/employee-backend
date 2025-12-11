package com.demo.employeemanagement.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.demo.employeemanagement.dto.RoleDTO;
import com.demo.employeemanagemnet.util.ResponseModel;

public interface RoleService {

	ResponseModel<List<RoleDTO>> getAllRoles(int page, int size, String search);

	ResponseModel<RoleDTO> getRoleById(Long id);

	ResponseModel<RoleDTO> createRole(RoleDTO roleDTO);

	ResponseModel<RoleDTO> updateRole(Long id, RoleDTO roleDTO);

	ResponseModel<String> deleteRole(Long id);

}
