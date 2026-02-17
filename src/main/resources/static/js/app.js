/**
 * Main Application Logic
 * Game initialization, level navigation, and data binding
 */

class PortfolioGame {
    constructor() {
        this.api = api;
        this.gameState = gameState;
        this.animations = AnimationUtils;
        this.isLoading = false;
        this.selectedFilter = 'all';
        
        // DOM Elements
        this.levelButtons = document.querySelectorAll('.level-button');
        this.levelContents = document.querySelectorAll('.level-content');
        this.levelIndicator = document.getElementById('levelIndicator');
        this.unlockedCount = document.getElementById('unlockedCount');
        this.hintText = document.getElementById('hintText');
        this.themeToggle = document.getElementById('themeToggle');
        this.completionOverlay = document.getElementById('completionOverlay');
        this.restartBtn = document.getElementById('restartBtn');
        this.contactForm = document.getElementById('contactForm');
        
        this.init();
    }

    /**
     * Initialize the game
     */
    async init() {
        try {
            console.log('🎮 Initializing Portfolio Game...');
            
            // Setup event listeners
            this.setupEventListeners();
            
            // Load initial data
            await this.loadAllData();
            
            // Set initial state
            this.updateUI();
            
            console.log('✅ Game initialized successfully');
        } catch (error) {
            console.error('❌ Failed to initialize game:', error);
            this.showError('Failed to initialize game. Please refresh the page.');
        }
    }

    /**
     * Setup all event listeners
     */
    setupEventListeners() {
        // Level navigation
        this.levelButtons.forEach(btn => {
            btn.addEventListener('click', (e) => this.handleLevelClick(e));
        });

        // Next/Previous level buttons
        for (let i = 1; i <= 6; i++) {
            const nextBtn = document.getElementById(`nextLevel${i}`);
            const prevBtn = document.getElementById(`prevLevel${i}`);
            
            if (nextBtn) {
                nextBtn.addEventListener('click', () => this.goToNextLevel(i));
            }
            if (prevBtn) {
                prevBtn.addEventListener('click', () => this.goToPreviousLevel(i));
            }
        }

        // Theme toggle
        if (this.themeToggle) {
            this.themeToggle.addEventListener('click', () => this.toggleTheme());
        }

        // Contact form
        if (this.contactForm) {
            this.contactForm.addEventListener('submit', (e) => this.handleContactSubmit(e));
        }

        // Skill filters
        const filterBtns = document.querySelectorAll('.filter-btn');
        filterBtns.forEach(btn => {
            btn.addEventListener('click', (e) => this.handleFilterClick(e));
        });

        // Completion button
        const completionBtn = document.getElementById('completionBtn');
        if (completionBtn) {
            completionBtn.addEventListener('click', () => this.showCompletion());
        }

        // Restart button
        if (this.restartBtn) {
            this.restartBtn.addEventListener('click', () => this.restartGame());
        }
    }

    /**
     * Load all data from API
     */
    async loadAllData() {
        try {
            console.log('📥 Loading data from API...');
            
            // Load profile
            const profileResponse = await this.api.getPrimaryProfile();
            if (profileResponse.success) {
                const profile = profileResponse.data;
                this.gameState.setUserProfile(profile);
                await this.renderProfile(profile);
            }

            // Load skills
            const skillsResponse = await this.api.getSkills();
            if (skillsResponse.success) {
                await this.renderSkills(skillsResponse.data);
            }

            // Load experience
            const experienceResponse = await this.api.getExperiences();
            if (experienceResponse.success) {
                await this.renderExperience(experienceResponse.data);
            }

            // Load projects
            const projectsResponse = await this.api.getProjects();
            if (projectsResponse.success) {
                await this.renderProjects(projectsResponse.data);
            }

            // Load achievements
            const achievementsResponse = await this.api.getAchievements();
            if (achievementsResponse.success) {
                await this.renderAchievements(achievementsResponse.data);
            }

            // Load contact info
            const contactResponse = await this.api.getContactInfo();
            if (contactResponse.success) {
                await this.renderContactInfo(contactResponse.data);
            }
        } catch (error) {
            console.error('Error loading data:', error);
            this.showError('Failed to load portfolio data. Some content may be unavailable.');
        }
    }

    /**
     * Handle level button click
     */
    async handleLevelClick(e) {
        const btn = e.currentTarget;
        const level = parseInt(btn.dataset.level);

        if (!this.gameState.isLevelUnlocked(level)) {
            await this.animations.shake(btn, 300);
            this.showNotification('🔒 This level is locked! Complete previous levels to unlock.', 'warning');
            return;
        }

        await this.navigateToLevel(level);
    }

    /**
     * Navigate to specific level
     */
    async navigateToLevel(level) {
        if (!this.gameState.isLevelUnlocked(level)) {
            this.showNotification('This level is locked!', 'warning');
            return;
        }

        const currentLevel = this.gameState.getCurrentLevel();
        if (currentLevel === level) return;

        await this.animations.levelTransition(currentLevel, level);
        this.gameState.setCurrentLevel(level);
        this.updateUI();
    }

    /**
     * Go to next level
     */
    async goToNextLevel(currentLevel) {
        const nextLevel = currentLevel + 1;
        
        if (nextLevel <= 6) {
            // Unlock next level
            const unlockedLevel = this.gameState.unlockNextLevel();
            
            if (unlockedLevel) {
                await this.animations.unlockAnimation(
                    document.querySelector(`.level-button[data-level="${unlockedLevel}"]`)
                );
                this.showNotification(`🔓 Level ${unlockedLevel} unlocked!`, 'success');
            }

            await this.navigateToLevel(nextLevel);
        } else {
            this.showNotification('🎉 You\'ve reached the final level!', 'info');
        }
    }

    /**
     * Go to previous level
     */
    async goToPreviousLevel(currentLevel) {
        const previousLevel = currentLevel - 1;
        
        if (previousLevel >= 1) {
            await this.navigateToLevel(previousLevel);
        }
    }

    /**
     * Update UI based on game state
     */
    updateUI() {
        const currentLevel = this.gameState.getCurrentLevel();
        const unlockedLevels = this.gameState.getUnlockedLevels();

        // Update level indicator
        if (this.levelIndicator) {
            this.levelIndicator.textContent = `Level ${currentLevel} of 6`;
        }

        // Update unlocked count
        if (this.unlockedCount) {
            this.unlockedCount.textContent = unlockedLevels.length;
        }

        // Update hint
        if (this.hintText) {
            this.hintText.textContent = this.gameState.getHint(currentLevel);
        }

        // Update level buttons
        this.levelButtons.forEach(btn => {
            const level = parseInt(btn.dataset.level);
            
            if (level === currentLevel) {
                btn.classList.add('active');
            } else {
                btn.classList.remove('active');
            }

            if (unlockedLevels.includes(level)) {
                btn.classList.remove('locked');
            } else {
                btn.classList.add('locked');
            }
        });

        // Update content visibility
        this.levelContents.forEach(content => {
            if (parseInt(content.dataset.level) === currentLevel) {
                content.classList.add('active');
            } else {
                content.classList.remove('active');
            }
        });
    }

    /**
     * Render profile data
     */
    async renderProfile(profile) {
        const container = document.getElementById('profileSection');
        if (!container) return;

        const html = `
            <div class="profile-card">
                <div class="profile-image"><img src="${profile.profileImageUrl || '/images/Image.jpeg'}" alt="${profile.fullName || 'Profile'}" style="object-fit: cover; object-position: top center; transform: none;"></div>
                <div class="profile-info">
                    <h3>${profile.fullName || 'Unknown'}</h3>
                    <p class="role">${profile.role || 'Developer'}</p>
                    <p class="location">📍 ${profile.location || 'Not specified'}</p>
                    <p class="profile-bio">${profile.bio || 'Passionate developer building amazing things.'}</p>
                    <div class="profile-links">
                        ${profile.linkedinUrl ? `<a href="${profile.linkedinUrl}" target="_blank" class="profile-link">LinkedIn</a>` : ''}
                        ${profile.githubUrl ? `<a href="${profile.githubUrl}" target="_blank" class="profile-link">GitHub</a>` : ''}
                        ${profile.emailAddress ? `<a href="https://mail.google.com/mail/?view=cm&fs=1&to=${encodeURIComponent(profile.emailAddress)}" target="_blank" rel="noopener noreferrer" class="profile-link">Email</a>` : ''}
                    </div>
                </div>
            </div>
            <div class="profile-card">
                <div class="profile-image">📋</div>
                <div class="profile-info">
                    <h3>About Me</h3>
                    <p class="profile-bio">${profile.summary || profile.bio || 'Skilled developer with expertise in building scalable applications.'}</p>
                    ${profile.resumeUrl ? `<a href="${profile.resumeUrl}" download="Mrudula-Kotkar-Resume.pdf" class="btn btn-primary"><i class="fas fa-download"></i> Download Resume</a>` : ''}
                </div>
            </div>
        `;

        container.innerHTML = html;
        await this.animations.staggerElements(container.querySelectorAll('.profile-card'), 600, 150);
    }

    /**
     * Render skills data
     */
    async renderSkills(skills) {
        const container = document.getElementById('skillsSection');
        if (!container) return;

        // Store skills for filtering
        this.allSkills = skills;

        const html = skills.map(skill => `
            <div class="skill-card" data-category="${skill.category || 'OTHER'}">
                <div class="skill-icon">🛠️</div>
                <div class="skill-name">${skill.skillName || 'Unknown'}</div>
                <div class="skill-category">${skill.category || 'General'}</div>
                <div class="skill-proficiency">
                    <div class="proficiency-bar">
                        <div class="proficiency-fill" style="width: ${this.getProficiencyPercent(skill.proficiencyLevel)}%"></div>
                    </div>
                    <p class="proficiency-level">${skill.proficiencyLevel || 'Intermediate'}</p>
                </div>
                <p style="font-size: 0.875rem; color: var(--text-secondary);">
                    ${skill.yearsOfExperience || 0}+ years
                </p>
            </div>
        `).join('');

        container.innerHTML = html;
        
        // Animate skill cards
        await this.animations.staggerElements(container.querySelectorAll('.skill-card'), 600, 100);
    }

    /**
     * Handle skill filter
     */
    handleFilterClick(e) {
        const filter = e.currentTarget.dataset.filter;
        this.selectedFilter = filter;

        // Update active filter button
        document.querySelectorAll('.filter-btn').forEach(btn => {
            btn.classList.remove('active');
        });
        e.currentTarget.classList.add('active');

        // Filter and animate skills
        const skillCards = document.querySelectorAll('.skill-card');
        let visibleCount = 0;

        skillCards.forEach(card => {
            const category = card.dataset.category;
            if (filter === 'all' || category === filter) {
                card.style.display = 'block';
                visibleCount++;
            } else {
                card.style.display = 'none';
            }
        });

        // Animate visible cards
        const visibleCards = Array.from(skillCards).filter(card => card.style.display !== 'none');
        this.animations.staggerElements(visibleCards, 400, 50);
    }

    /**
     * Get proficiency percentage
     */
    getProficiencyPercent(level) {
        const levels = {
            'BEGINNER': 25,
            'INTERMEDIATE': 50,
            'ADVANCED': 75,
            'EXPERT': 100
        };
        return levels[level] || 50;
    }

    /**
     * Render experience data
     */
    async renderExperience(experiences) {
        const container = document.getElementById('experienceSection');
        if (!container) return;

        // Sort by start date (newest first)
        const sorted = [...experiences].sort((a, b) => 
            new Date(b.startDate) - new Date(a.startDate)
        );

        const html = sorted.map(exp => `
            <div class="timeline-item">
                <div class="timeline-marker">
                    <div class="timeline-dot"></div>
                    <div class="timeline-line"></div>
                </div>
                <div class="timeline-content">
                    <h3>${exp.companyName || 'Unknown Company'}</h3>
                    <p class="timeline-position">${exp.position || 'Position'}</p>
                    <p class="timeline-period">
                        ${this.formatDate(exp.startDate)} - ${exp.isCurrentJob ? 'Present' : this.formatDate(exp.endDate)}
                    </p>
                    <p class="timeline-description">${exp.description || exp.position || 'No description available.'}</p>
                    ${exp.isCurrentJob ? '<span class="badge-current">Current Job</span>' : ''}
                </div>
            </div>
        `).join('');

        container.innerHTML = html;
        await this.animations.staggerElements(container.querySelectorAll('.timeline-item'), 600, 150);
    }

    /**
     * Render projects data
     */
    async renderProjects(projects) {
        const container = document.getElementById('projectsSection');
        if (!container) return;

        const html = projects.map(project => {
            // Parse technologies - could be string (comma-separated) or array
            const techs = typeof project.technologies === 'string' 
                ? project.technologies.split(',').map(t => t.trim())
                : (project.technologies || []);

            return `
            <div class="project-card">
                <div class="project-image">🚀</div>
                <div class="project-content">
                    <h3 class="project-title">${project.projectName || 'Unknown Project'}</h3>
                    <p class="project-description">${project.description || 'No description available.'}</p>
                    <div class="project-technologies">
                        ${techs.slice(0, 4).map(tech => 
                            `<span class="tech-badge">${tech}</span>`
                        ).join('')}
                    </div>
                </div>
            </div>
        `;
        }).join('');

        container.innerHTML = html;
        await this.animations.staggerElements(container.querySelectorAll('.project-card'), 600, 150);
    }

    /**
     * Render achievements data
     */
    async renderAchievements(achievements) {
        const container = document.getElementById('achievementsSection');
        if (!container) return;

        const html = achievements.map(achievement => `
            <div class="achievement-card">
                <div class="achievement-icon">🏆</div>
                <h3 class="achievement-title">${achievement.title || 'Achievement'}</h3>
                <p class="achievement-issuer">${achievement.issuer || 'Issuer'}</p>
                <p class="achievement-date">${this.formatDate(achievement.issueDate)}</p>
                <span class="achievement-type">${achievement.type || 'Achievement'}</span>
            </div>
        `).join('');

        container.innerHTML = html;
        await this.animations.staggerElements(container.querySelectorAll('.achievement-card'), 600, 100);
    }

    /**
     * Render contact info
     */
    async renderContactInfo(contactData) {
        const container = document.getElementById('contactInfo');
        if (!container) return;

        const profile = this.gameState.getUserProfile();

        const html = `
            <div class="contact-card">
                <div class="contact-icon">📧</div>
                <div class="contact-details">
                    <h3>Email</h3>
                    <p><a href="https://mail.google.com/mail/?view=cm&fs=1&to=${encodeURIComponent(profile?.emailAddress || 'mrudulakotkar@gmail.com')}" target="_blank" rel="noopener noreferrer" style="color: var(--text-accent); text-decoration: none;">${profile?.emailAddress || 'mrudulakotkar@gmail.com'}</a></p>
                </div>
            </div>
            <div class="contact-card">
                <div class="contact-icon">📱</div>
                <div class="contact-details">
                    <h3>Location</h3>
                    <p>${profile?.location || 'Not specified'}</p>
                </div>
            </div>
            <div class="contact-card">
                <div class="contact-icon">🔗</div>
                <div class="contact-details">
                    <h3>Connect</h3>
                    <p>
                        ${profile?.linkedinUrl ? `<a href="${profile.linkedinUrl}" target="_blank" style="color: var(--text-accent); text-decoration: none;">LinkedIn</a> | ` : ''}
                        ${profile?.githubUrl ? `<a href="${profile.githubUrl}" target="_blank" style="color: var(--text-accent); text-decoration: none;">GitHub</a>` : ''}
                    </p>
                </div>
            </div>
        `;

        container.innerHTML = html;
        await this.animations.staggerElements(container.querySelectorAll('.contact-card'), 600, 150);
    }

    /**
     * Handle contact form submission
     */
    async handleContactSubmit(e) {
        e.preventDefault();

        try {
            const formData = {
                name: document.getElementById('name').value,
                email: document.getElementById('email').value,
                subject: document.getElementById('subject').value,
                message: document.getElementById('message').value
            };

            const statusEl = document.getElementById('formStatus');
            statusEl.textContent = 'Sending...';
            statusEl.className = 'form-status';

            const response = await this.api.submitContactForm(formData);

            if (response.success) {
                this.contactForm.reset();
                statusEl.textContent = '✅ Message sent successfully!';
                statusEl.className = 'form-status success';
                
                setTimeout(() => {
                    statusEl.textContent = '';
                }, 3000);
            }
        } catch (error) {
            const statusEl = document.getElementById('formStatus');
            statusEl.textContent = '❌ Failed to send message. Please try again.';
            statusEl.className = 'form-status error';
        }
    }

    /**
     * Show completion overlay
     */
    showCompletion() {
        if (this.completionOverlay) {
            this.completionOverlay.classList.add('active');
            this.animations.scale(
                this.completionOverlay.querySelector('.completion-card'),
                0.9,
                1,
                500
            );
        }
    }

    /**
     * Restart game
     */
    restartGame() {
        this.gameState.resetGame();
        this.updateUI();
        
        if (this.completionOverlay) {
            this.completionOverlay.classList.remove('active');
        }

        this.navigateToLevel(1);
        this.showNotification('🎮 Game restarted!', 'info');
    }

    /**
     * Toggle theme
     */
    toggleTheme() {
        document.body.classList.toggle('light-theme');
        const isLight = document.body.classList.contains('light-theme');
        localStorage.setItem('theme', isLight ? 'light' : 'dark');
        
        if (this.themeToggle) {
            this.themeToggle.innerHTML = isLight ? '<i class="fas fa-sun"></i>' : '<i class="fas fa-moon"></i>';
        }
    }

    /**
     * Show notification
     */
    showNotification(message, type = 'info') {
        // Create notification element
        const notification = document.createElement('div');
        notification.style.cssText = `
            position: fixed;
            top: 20px;
            right: 20px;
            padding: 16px 24px;
            background: ${type === 'success' ? '#48c774' : type === 'warning' ? '#ffdd57' : '#4a9eff'};
            color: ${type === 'warning' ? '#333' : 'white'};
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.5);
            font-weight: 600;
            z-index: 9999;
            animation: slideIn 0.3s ease-out;
        `;
        notification.textContent = message;
        document.body.appendChild(notification);

        // Remove after 3 seconds
        setTimeout(() => {
            notification.style.animation = 'slideLeft 0.3s ease-in';
            setTimeout(() => notification.remove(), 300);
        }, 3000);
    }

    /**
     * Show error
     */
    showError(message) {
        this.showNotification(message, 'danger');
    }

    /**
     * Format date
     */
    formatDate(dateString) {
        if (!dateString) return 'N/A';
        const date = new Date(dateString);
        return date.toLocaleDateString('en-US', { year: 'numeric', month: 'short' });
    }
}

// Initialize game when DOM is ready
document.addEventListener('DOMContentLoaded', () => {
    // Load saved theme preference
    const savedTheme = localStorage.getItem('theme');
    if (savedTheme === 'light') {
        document.body.classList.add('light-theme');
    }

    // Start the game
    window.game = new PortfolioGame();
});
