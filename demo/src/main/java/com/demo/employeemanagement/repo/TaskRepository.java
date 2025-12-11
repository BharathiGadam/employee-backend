package com.demo.employeemanagement.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.demo.employeemanagement.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    @Query(
        value = "SELECT * FROM project_management.tasks t " +
                "WHERE (:search IS NULL OR LOWER(t.title) LIKE LOWER(CONCAT('%', :search, '%')) " +
                "   OR LOWER(t.description) LIKE LOWER(CONCAT('%', :search, '%'))) " +
                "AND (:projectId IS NULL OR t.project_id = :projectId) " +
                "AND (:assignedToId IS NULL OR t.assigned_to = :assignedToId)",
        countQuery = "SELECT COUNT(*) FROM project_management.tasks t " +
                "WHERE (:search IS NULL OR LOWER(t.title) LIKE LOWER(CONCAT('%', :search, '%')) " +
                "   OR LOWER(t.description) LIKE LOWER(CONCAT('%', :search, '%'))) " +
                "AND (:projectId IS NULL OR t.project_id = :projectId) " +
                "AND (:assignedToId IS NULL OR t.assigned_to = :assignedToId)",
        nativeQuery = true
    )
    Page<Task> findAllTasksNative(
        @Param("search") String search,
        @Param("projectId") Long projectId,
        @Param("assignedToId") Long assignedToId,
        Pageable pageable
    );
}