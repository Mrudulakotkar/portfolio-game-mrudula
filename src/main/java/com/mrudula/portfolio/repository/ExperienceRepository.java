package com.mrudula.portfolio.repository;

import com.mrudula.portfolio.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for Experience entity.
 * Extends JpaRepository for basic CRUD operations and custom query methods.
 */
@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findByIsCurrentJobOrderByStartDateDesc(Boolean isCurrentJob);
    List<Experience> findAllByOrderByStartDateDesc();
}
