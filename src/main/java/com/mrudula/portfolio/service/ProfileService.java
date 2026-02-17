package com.mrudula.portfolio.service;

import com.mrudula.portfolio.dto.ProfileDTO;
import com.mrudula.portfolio.exception.ResourceNotFoundException;
import com.mrudula.portfolio.model.Profile;
import com.mrudula.portfolio.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for Profile entity.
 * Contains business logic for profile operations.
 */
@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    /**
     * Get all profiles
     */
    public List<ProfileDTO> getAllProfiles() {
        return profileRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get profile by ID
     */
    public ProfileDTO getProfileById(Long id) {
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profile", "id", id));
        return convertToDTO(profile);
    }

    /**
     * Get first/primary profile (usually only one)
     */
    public ProfileDTO getPrimaryProfile() {
        List<Profile> profiles = profileRepository.findAll();
        if (profiles.isEmpty()) {
            throw new ResourceNotFoundException("No profile found in the system");
        }
        return convertToDTO(profiles.get(0));
    }

    /**
     * Create a new profile
     */
    public ProfileDTO createProfile(ProfileDTO profileDTO) {
        Profile profile = convertToEntity(profileDTO);
        Profile savedProfile = profileRepository.save(profile);
        return convertToDTO(savedProfile);
    }

    /**
     * Update an existing profile
     */
    public ProfileDTO updateProfile(Long id, ProfileDTO profileDTO) {
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profile", "id", id));
        
        // Update fields
        if (profileDTO.getFullName() != null) profile.setFullName(profileDTO.getFullName());
        if (profileDTO.getRole() != null) profile.setRole(profileDTO.getRole());
        if (profileDTO.getLocation() != null) profile.setLocation(profileDTO.getLocation());
        if (profileDTO.getBio() != null) profile.setBio(profileDTO.getBio());
        if (profileDTO.getResumeUrl() != null) profile.setResumeUrl(profileDTO.getResumeUrl());
        if (profileDTO.getLinkedinUrl() != null) profile.setLinkedinUrl(profileDTO.getLinkedinUrl());
        if (profileDTO.getGithubUrl() != null) profile.setGithubUrl(profileDTO.getGithubUrl());
        if (profileDTO.getEmailAddress() != null) profile.setEmailAddress(profileDTO.getEmailAddress());
        if (profileDTO.getProfileImageUrl() != null) profile.setProfileImageUrl(profileDTO.getProfileImageUrl());
        if (profileDTO.getSummary() != null) profile.setSummary(profileDTO.getSummary());
        
        Profile updatedProfile = profileRepository.save(profile);
        return convertToDTO(updatedProfile);
    }

    /**
     * Delete a profile
     */
    public void deleteProfile(Long id) {
        if (!profileRepository.existsById(id)) {
            throw new ResourceNotFoundException("Profile", "id", id);
        }
        profileRepository.deleteById(id);
    }

    /**
     * Convert Profile entity to ProfileDTO
     */
    private ProfileDTO convertToDTO(Profile profile) {
        return new ProfileDTO(
                profile.getId(),
                profile.getFullName(),
                profile.getRole(),
                profile.getLocation(),
                profile.getBio(),
                profile.getResumeUrl(),
                profile.getLinkedinUrl(),
                profile.getGithubUrl(),
                profile.getEmailAddress(),
                profile.getProfileImageUrl(),
                profile.getSummary()
        );
    }

    /**
     * Convert ProfileDTO to Profile entity
     */
    private Profile convertToEntity(ProfileDTO profileDTO) {
        Profile profile = new Profile();
        profile.setFullName(profileDTO.getFullName());
        profile.setRole(profileDTO.getRole());
        profile.setLocation(profileDTO.getLocation());
        profile.setBio(profileDTO.getBio());
        profile.setResumeUrl(profileDTO.getResumeUrl());
        profile.setLinkedinUrl(profileDTO.getLinkedinUrl());
        profile.setGithubUrl(profileDTO.getGithubUrl());
        profile.setEmailAddress(profileDTO.getEmailAddress());
        profile.setProfileImageUrl(profileDTO.getProfileImageUrl());
        profile.setSummary(profileDTO.getSummary());
        return profile;
    }
}
