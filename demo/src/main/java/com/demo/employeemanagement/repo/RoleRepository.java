
package com.demo.employeemanagement.repo;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.demo.employeemanagement.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Page<Role> findByNameContainingIgnoreCase(String name, Pageable pageable);
    @Query(
            value = "SELECT * FROM project_management.roles r " +
                    "WHERE (:search IS NULL OR LOWER(r.name) LIKE LOWER(CONCAT('%', :search, '%')))",
            countQuery = "SELECT COUNT(*) FROM project_management.roles r " +
                    "WHERE (:search IS NULL OR LOWER(r.name) LIKE LOWER(CONCAT('%', :search, '%')))",
            nativeQuery = true
        )
        Page<Role> findAllRolesNative(
                @Param("search") String search,
                Pageable pageable
        );
}