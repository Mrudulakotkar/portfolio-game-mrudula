package com.mrudula.portfolio.repository;

import com.mrudula.portfolio.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for Project entity.
 * Extends JpaRepository for basic CRUD operations and custom query methods.
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findAllByOrderByPriorityAsc();
    List<Project> findByOrderByStartDateDesc();
}
