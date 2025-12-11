package com.demo.employeemanagement.serviceimpl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.demo.employeemanagement.dto.RoleDTO;
import com.demo.employeemanagement.entity.Role;
import com.demo.employeemanagement.repo.RoleRepository;
import com.demo.employeemanagement.service.RoleService;
import com.demo.employeemanagemnet.util.ResponseModel;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public ResponseModel<List<RoleDTO>> getAllRoles(int page, int size, String search) {

        log.info("Begin RoleService -> getAllRoles() using native query");

        ResponseModel<List<RoleDTO>> response = new ResponseModel<>();

        try {
            Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());

            Page<Role> rolePage =
                    roleRepository.findAllRolesNative(search, pageable);

            Page<RoleDTO> dtoPage = rolePage.map(this::convertToDTO);

            if (dtoPage.isEmpty()) {
                response.setStatusCode(HttpStatus.NO_CONTENT.toString());
                response.setMessage("No roles found");
            } else {
                response.setStatusCode(HttpStatus.OK.toString());
                response.setMessage("Roles fetched successfully");
            }

            response.setData(dtoPage.getContent());
	        response.setPageNumber(rolePage.getNumber());           // current page
	        response.setPageSize(rolePage.getSize());               // page size
	        response.setTotalCount(rolePage.getTotalElements()); 
	        response.setSortedBy(rolePage.getSort().toString());

        } catch (Exception e) {
            log.error("Error in getAllRoles", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage("Something went wrong");
        }

        return response;
    }


    public ResponseModel<RoleDTO> getRoleById(Long id) {
        log.info("Begin RoleService -> getRoleById() id: {}", id);
        ResponseModel<RoleDTO> response = new ResponseModel<>();

        try {
            Role role = roleRepository.findById(id).orElse(null);
            if (role == null) {
                response.setStatusCode(HttpStatus.NOT_FOUND.toString());
                response.setMessage("Role not found with id: " + id);
                return response;
            }

            response.setStatusCode(HttpStatus.OK.toString());
            response.setMessage("Role fetched successfully");
            response.setData(convertToDTO(role));

        } catch (Exception e) {
            log.error("Error in getRoleById()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage(e.getMessage());
        }
        log.info("End RoleService -> getRoleById() id: {}", id);
        return response;
    }

    public ResponseModel<RoleDTO> createRole(RoleDTO dto) {
        log.info("Begin RoleService -> createRole()");
        ResponseModel<RoleDTO> response = new ResponseModel<>();

        try {
//            if (roleRepository.existsByName(dto.getName())) {
//                response.setStatusCode(HttpStatus.CONFLICT.toString());
//                response.setMessage("Role already exists with name: " + dto.getName());
//                return response;
//            }

            Role role = new Role();
            role.setName(dto.getName());

            Role saved = roleRepository.save(role);
            response.setStatusCode(HttpStatus.CREATED.toString());
            response.setMessage("Role created successfully");
            response.setData(convertToDTO(saved));

        } catch (Exception e) {
            log.error("Error in createRole()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage(e.getMessage());
        }
        log.info("End RoleService -> createRole()");
        return response;
    }

    public ResponseModel<RoleDTO> updateRole(Long id, RoleDTO dto) {
        log.info("Begin RoleService -> updateRole() id: {}", id);
        ResponseModel<RoleDTO> response = new ResponseModel<>();

        try {
            Role role = roleRepository.findById(id).orElse(null);
            if (role == null) {
                response.setStatusCode(HttpStatus.NOT_FOUND.toString());
                response.setMessage("Role not found with id: " + id);
                return response;
            }

//            if (!role.getName().equals(dto.getName()) && roleRepository.existsByName(dto.getName())) {
//                response.setStatusCode(HttpStatus.CONFLICT.toString());
//                response.setMessage("Role name already exists: " + dto.getName());
//                return response;
//            }

            role.setName(dto.getName());
            Role updated = roleRepository.save(role);

            response.setStatusCode(HttpStatus.OK.toString());
            response.setMessage("Role updated successfully");
            response.setData(convertToDTO(updated));

        } catch (Exception e) {
            log.error("Error in updateRole()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage(e.getMessage());
        }
        log.info("End RoleService -> updateRole() id: {}", id);
        return response;
    }

    public ResponseModel<String> deleteRole(Long id) {
        log.info("Begin RoleService -> deleteRole() id: {}", id);
        ResponseModel<String> response = new ResponseModel<>();

        try {
            if (!roleRepository.existsById(id)) {
                response.setStatusCode(HttpStatus.NOT_FOUND.toString());
                response.setMessage("Role not found with id: " + id);
                return response;
            }

            roleRepository.deleteById(id);
            response.setStatusCode(HttpStatus.OK.toString());
            response.setMessage("Role deleted successfully");

        } catch (Exception e) {
            log.error("Error in deleteRole()", e);
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            response.setMessage("Cannot delete role.");
        }
        log.info("End RoleService -> deleteRole() id: {}", id);
        return response;
    }

    private RoleDTO convertToDTO(Role role) {
        RoleDTO dto = new RoleDTO();
        dto.setId(role.getId());
        dto.setName(role.getName());
        return dto;
    }

}
