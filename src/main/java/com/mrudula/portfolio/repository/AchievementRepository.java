package com.mrudula.portfolio.repository;

import com.mrudula.portfolio.model.Achievement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for Achievement entity.
 * Extends JpaRepository for basic CRUD operations and custom query methods.
 */
@Repository
public interface AchievementRepository extends JpaRepository<Achievement, Long> {
    List<Achievement> findByType(String type);
    List<Achievement> findAllByOrderByIssueDateDesc();
}
