package com.demo.employeemanagement.repo;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.demo.employeemanagement.entity.Employee;

public interface EmployeeRepository  extends JpaRepository<Employee, Long>{

    @Query(
            value = "SELECT * FROM project_management.employees e " +
                    "WHERE (:search IS NULL OR LOWER(e.name) LIKE LOWER(CONCAT('%', :search, '%')) " +
                    "   OR LOWER(e.email) LIKE LOWER(CONCAT('%', :search, '%'))) " +
                    "AND (:roleId IS NULL OR e.role_id = :roleId)",
            countQuery = "SELECT COUNT(*) FROM project_management.employees e " +
                    "WHERE (:search IS NULL OR LOWER(e.name) LIKE LOWER(CONCAT('%', :search, '%')) " +
                    "   OR LOWER(e.email) LIKE LOWER(CONCAT('%', :search, '%'))) " +
                    "AND (:roleId IS NULL OR e.role_id = :roleId)",
            nativeQuery = true
        )
        Page<Employee> findAllEmployees(
                @Param("search") String search,
                @Param("roleId") Long roleId,
                Pageable pageable
        );
}
