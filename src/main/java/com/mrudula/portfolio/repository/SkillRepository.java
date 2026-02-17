package com.mrudula.portfolio.repository;

import com.mrudula.portfolio.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for Skill entity.
 * Extends JpaRepository for basic CRUD operations and custom query methods.
 */
@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {
    List<Skill> findByCategory(String category);
    List<Skill> findByProficiencyLevel(String proficiencyLevel);
}
