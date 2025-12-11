package com.demo.employeemanagement.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.demo.employeemanagement.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Query(
        value = "SELECT * FROM project_management.projects p " +
                "WHERE (:search IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%')) " +
                "   OR LOWER(p.description) LIKE LOWER(CONCAT('%', :search, '%'))) " +
                "AND (:status IS NULL OR p.status = :status)",
        countQuery = "SELECT COUNT(*) FROM project_management.projects p " +
                "WHERE (:search IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%')) " +
                "   OR LOWER(p.description) LIKE LOWER(CONCAT('%', :search, '%'))) " +
                "AND (:status IS NULL OR p.status = :status)",
        nativeQuery = true
    )
    Page<Project> findAllProjectsNative(
            @Param("search") String search,
            @Param("status") String status,
            Pageable pageable
    );
}