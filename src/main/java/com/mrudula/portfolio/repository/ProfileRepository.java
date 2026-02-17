package com.mrudula.portfolio.repository;

import com.mrudula.portfolio.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Profile entity.
 * Extends JpaRepository for basic CRUD operations.
 */
@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
