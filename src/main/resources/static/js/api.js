/**
 * API Client Module
 * Handles all communication with the backend Spring Boot API
 */

class APIClient {
    constructor(baseURL = 'http://localhost:8080/api') {
        this.baseURL = baseURL;
        this.timeout = 10000; // 10 seconds
    }

    /**
     * Fetch wrapper with error handling
     */
    async fetch(endpoint, options = {}) {
        const url = `${this.baseURL}${endpoint}`;
        const defaultOptions = {
            headers: {
                'Content-Type': 'application/json',
                'Accept': 'application/json'
            }
        };

        const finalOptions = {
            ...defaultOptions,
            ...options,
            headers: {
                ...defaultOptions.headers,
                ...(options.headers || {})
            }
        };

        try {
            const controller = new AbortController();
            const timeoutId = setTimeout(() => controller.abort(), this.timeout);

            const response = await fetch(url, {
                ...finalOptions,
                signal: controller.signal
            });

            clearTimeout(timeoutId);

            if (!response.ok) {
                const errorData = await response.json().catch(() => ({}));
                throw new APIError(
                    errorData.message || `HTTP Error: ${response.status}`,
                    response.status,
                    errorData
                );
            }

            return await response.json();
        } catch (error) {
            if (error instanceof APIError) {
                throw error;
            }
            throw new APIError(
                error.message || 'Network request failed',
                0,
                { originalError: error }
            );
        }
    }

    // ==================== PROFILE ENDPOINTS ====================

    /**
     * Get all profiles
     */
    async getProfiles() {
        return this.fetch('/profile');
    }

    /**
     * Get profile by ID
     */
    async getProfileById(id) {
        return this.fetch(`/profile/${id}`);
    }

    /**
     * Get primary profile
     */
    async getPrimaryProfile() {
        return this.fetch('/profile/primary');
    }

    /**
     * Create new profile
     */
    async createProfile(profileData) {
        return this.fetch('/profile', {
            method: 'POST',
            body: JSON.stringify(profileData)
        });
    }

    /**
     * Update profile
     */
    async updateProfile(id, profileData) {
        return this.fetch(`/profile/${id}`, {
            method: 'PUT',
            body: JSON.stringify(profileData)
        });
    }

    /**
     * Delete profile
     */
    async deleteProfile(id) {
        return this.fetch(`/profile/${id}`, {
            method: 'DELETE'
        });
    }

    // ==================== SKILLS ENDPOINTS ====================

    /**
     * Get all skills
     */
    async getSkills() {
        return this.fetch('/skills');
    }

    /**
     * Get skill by ID
     */
    async getSkillById(id) {
        return this.fetch(`/skills/${id}`);
    }

    /**
     * Get skills by category
     */
    async getSkillsByCategory(category) {
        return this.fetch(`/skills/category/${category}`);
    }

    /**
     * Get skills by proficiency level
     */
    async getSkillsByProficiency(level) {
        return this.fetch(`/skills/proficiency/${level}`);
    }

    /**
     * Create new skill
     */
    async createSkill(skillData) {
        return this.fetch('/skills', {
            method: 'POST',
            body: JSON.stringify(skillData)
        });
    }

    /**
     * Update skill
     */
    async updateSkill(id, skillData) {
        return this.fetch(`/skills/${id}`, {
            method: 'PUT',
            body: JSON.stringify(skillData)
        });
    }

    /**
     * Delete skill
     */
    async deleteSkill(id) {
        return this.fetch(`/skills/${id}`, {
            method: 'DELETE'
        });
    }

    // ==================== EXPERIENCE ENDPOINTS ====================

    /**
     * Get all experiences
     */
    async getExperiences() {
        return this.fetch('/experience');
    }

    /**
     * Get experience by ID
     */
    async getExperienceById(id) {
        return this.fetch(`/experience/${id}`);
    }

    /**
     * Get current jobs only
     */
    async getCurrentJobs() {
        return this.fetch('/experience/current');
    }

    /**
     * Create new experience
     */
    async createExperience(experienceData) {
        return this.fetch('/experience', {
            method: 'POST',
            body: JSON.stringify(experienceData)
        });
    }

    /**
     * Update experience
     */
    async updateExperience(id, experienceData) {
        return this.fetch(`/experience/${id}`, {
            method: 'PUT',
            body: JSON.stringify(experienceData)
        });
    }

    /**
     * Delete experience
     */
    async deleteExperience(id) {
        return this.fetch(`/experience/${id}`, {
            method: 'DELETE'
        });
    }

    // ==================== PROJECTS ENDPOINTS ====================

    /**
     * Get all projects
     */
    async getProjects() {
        return this.fetch('/projects');
    }

    /**
     * Get project by ID
     */
    async getProjectById(id) {
        return this.fetch(`/projects/${id}`);
    }

    /**
     * Create new project
     */
    async createProject(projectData) {
        return this.fetch('/projects', {
            method: 'POST',
            body: JSON.stringify(projectData)
        });
    }

    /**
     * Update project
     */
    async updateProject(id, projectData) {
        return this.fetch(`/projects/${id}`, {
            method: 'PUT',
            body: JSON.stringify(projectData)
        });
    }

    /**
     * Delete project
     */
    async deleteProject(id) {
        return this.fetch(`/projects/${id}`, {
            method: 'DELETE'
        });
    }

    // ==================== ACHIEVEMENTS ENDPOINTS ====================

    /**
     * Get all achievements
     */
    async getAchievements() {
        return this.fetch('/achievements');
    }

    /**
     * Get achievement by ID
     */
    async getAchievementById(id) {
        return this.fetch(`/achievements/${id}`);
    }

    /**
     * Get achievements by type
     */
    async getAchievementsByType(type) {
        return this.fetch(`/achievements/type/${type}`);
    }

    /**
     * Create new achievement
     */
    async createAchievement(achievementData) {
        return this.fetch('/achievements', {
            method: 'POST',
            body: JSON.stringify(achievementData)
        });
    }

    /**
     * Update achievement
     */
    async updateAchievement(id, achievementData) {
        return this.fetch(`/achievements/${id}`, {
            method: 'PUT',
            body: JSON.stringify(achievementData)
        });
    }

    /**
     * Delete achievement
     */
    async deleteAchievement(id) {
        return this.fetch(`/achievements/${id}`, {
            method: 'DELETE'
        });
    }

    // ==================== CONTACT ENDPOINTS ====================

    /**
     * Get contact information
     */
    async getContactInfo() {
        return this.fetch('/contact');
    }

    /**
     * Submit contact form
     */
    async submitContactForm(contactData) {
        return this.fetch('/contact', {
            method: 'POST',
            body: JSON.stringify(contactData)
        });
    }
}

/**
 * Custom API Error Class
 */
class APIError extends Error {
    constructor(message, statusCode, data = {}) {
        super(message);
        this.name = 'APIError';
        this.statusCode = statusCode;
        this.data = data;
    }
}

// Create global API client instance
const api = new APIClient();
