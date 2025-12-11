package com.demo.employeemanagement.serviceimpl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.demo.employeemanagement.dto.EmployeeDTO;
import com.demo.employeemanagement.entity.Employee;
import com.demo.employeemanagement.entity.Role;
import com.demo.employeemanagement.repo.EmployeeRepository;
import com.demo.employeemanagement.repo.RoleRepository;
import com.demo.employeemanagement.service.EmployeeService;
import com.demo.employeemanagemnet.util.ResponseModel;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;
	private final RoleRepository roleRepository;

	public ResponseModel<List<EmployeeDTO>> getAllEmployees(int page, int size, String search, Long roleId) {

	    log.info("Begin EmployeeService -> getAllEmployees() using native query");

	    ResponseModel<List<EmployeeDTO>> response = new ResponseModel<>();

	    try {
	        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());

	        Page<Employee> employeePage =
	                employeeRepository.findAllEmployees(search, roleId, pageable);

	        Page<EmployeeDTO> dtoPage = employeePage.map(this::convertToDTO);

	        if (dtoPage.isEmpty()) {
	            response.setStatusCode(HttpStatus.NO_CONTENT.toString());
	            response.setMessage("No employees found");
	        } else {
	            response.setStatusCode(HttpStatus.OK.toString());
	            response.setMessage("Employees fetched successfully");
	        }
	        
//	        List<EmployeeDTO> list = dtoPage.getContent();
//	        int size2 = list.size();
	        

	        response.setData(dtoPage.getContent());
	        response.setPageNumber(employeePage.getNumber());         
	        response.setPageSize(employeePage.getSize());               
	        response.setTotalCount(employeePage.getTotalElements()); 
	        response.setSortedBy(employeePage.getSort().toString());

	    } catch (Exception e) {
	        log.error("Error in getAllEmployees", e);
	        response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
	        response.setMessage("Something went wrong");
	    }

	    return response;
	}

	public ResponseModel<EmployeeDTO> getEmployeeById(Long id) {
		log.info("Begin EmployeeService -> getEmployeeById() id: {}", id);
		ResponseModel<EmployeeDTO> response = new ResponseModel<>();

		try {
			Employee employee = employeeRepository.findById(id).orElse(null);

			if (employee == null) {
				response.setStatusCode(HttpStatus.NOT_FOUND.toString());
				response.setMessage("Employee not found with id: " + id);
				return response;
			}

			response.setStatusCode(HttpStatus.OK.toString());
			response.setMessage("Employee fetched successfully");
			response.setData(convertToDTO(employee));

		} catch (Exception e) {
			log.error("Error in getEmployeeById()", e);
			response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
			response.setMessage(e.getMessage());
		}
		log.info("End EmployeeService -> getEmployeeById() id: {}", id);
		return response;
	}

	public ResponseModel<EmployeeDTO> createEmployee(EmployeeDTO dto) {
		log.info("Begin EmployeeService -> createEmployee()");
		ResponseModel<EmployeeDTO> response = new ResponseModel<>();

		try {
			Role role = roleRepository.findById(dto.getRoleId()).orElse(null);
			if (role == null) {
				response.setStatusCode(HttpStatus.BAD_REQUEST.toString());
				response.setMessage("Invalid roleId: " + dto.getRoleId());
				return response;
			}

//			if (employeeRepository.existsByEmail(dto.getEmail())) {
//				response.setStatusCode(HttpStatus.CONFLICT.toString());
//				response.setMessage("Email already exists: " + dto.getEmail());
//				return response;
//			}

			Employee employee = new Employee();
			employee.setName(dto.getName());
			employee.setEmail(dto.getEmail());
			employee.setPhone(dto.getPhone());
			employee.setRole(role);

			Employee saved = employeeRepository.save(employee);
			response.setStatusCode(HttpStatus.CREATED.toString());
			response.setMessage("Employee created successfully");
			response.setData(convertToDTO(saved));

		} catch (Exception e) {
			log.error("Error in createEmployee()", e);
			response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
			response.setMessage(e.getMessage());
		}
		log.info("End EmployeeService -> createEmployee()");
		return response;
	}

	public ResponseModel<EmployeeDTO> updateEmployee(Long id, EmployeeDTO dto) {
		log.info("Begin EmployeeService -> updateEmployee() id: {}", id);
		ResponseModel<EmployeeDTO> response = new ResponseModel<>();

		try {
			Employee employee = employeeRepository.findById(id).orElse(null);
			if (employee == null) {
				response.setStatusCode(HttpStatus.NOT_FOUND.toString());
				response.setMessage("Employee not found with id: " + id);
				return response;
			}

			Role role = roleRepository.findById(dto.getRoleId()).orElse(null);
			if (role == null) {
				response.setStatusCode(HttpStatus.BAD_REQUEST.toString());
				response.setMessage("Invalid roleId: " + dto.getRoleId());
				return response;
			}

			employee.setName(dto.getName());
			employee.setEmail(dto.getEmail());
			employee.setPhone(dto.getPhone());
			employee.setRole(role);

			Employee updated = employeeRepository.save(employee);
			response.setStatusCode(HttpStatus.OK.toString());
			response.setMessage("Employee updated successfully");
			response.setData(convertToDTO(updated));

		} catch (Exception e) {
			log.error("Error in updateEmployee()", e);
			response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
			response.setMessage(e.getMessage());
		}
		log.info("End EmployeeService -> updateEmployee() id: {}", id);
		return response;
	}

	public ResponseModel<String> deleteEmployee(Long id) {
		log.info("Begin EmployeeService -> deleteEmployee() id: {}", id);
		ResponseModel<String> response = new ResponseModel<>();

		try {
			if (!employeeRepository.existsById(id)) {
				response.setStatusCode(HttpStatus.NOT_FOUND.toString());
				response.setMessage("Employee not found with id: " + id);
				return response;
			}

			employeeRepository.deleteById(id);
			response.setStatusCode(HttpStatus.OK.toString());
			response.setMessage("Employee deleted successfully");

		} catch (Exception e) {
			log.error("Error in deleteEmployee()", e);
			response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.toString());
			response.setMessage("Cannot delete employee. It may be assigned to tasks or projects.");
		}
		log.info("End EmployeeService -> deleteEmployee() id: {}", id);
		return response;
	}

	private EmployeeDTO convertToDTO(Employee employee) {
		EmployeeDTO dto = new EmployeeDTO();
		dto.setId(employee.getId());
		dto.setName(employee.getName());
		dto.setEmail(employee.getEmail());
		dto.setPhone(employee.getPhone());
		dto.setRoleId(employee.getRole().getId());
		dto.setRoleName(employee.getRole().getName());
		return dto;
	}
}