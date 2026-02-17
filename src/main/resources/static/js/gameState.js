/**
 * Game State Management
 * Handles game progression, level unlocking, and persistent state
 */

class GameState {
    constructor() {
        this.currentLevel = 1;
        this.unlockedLevels = [1];
        this.userProfile = null;
        this.totalLevels = 6;
        this.storageKey = 'portfolioGameState';
        
        // Initialize from localStorage
        this.loadState();
    }

    /**
     * Get current level
     */
    getCurrentLevel() {
        return this.currentLevel;
    }

    /**
     * Set current level
     */
    setCurrentLevel(level) {
        if (level >= 1 && level <= this.totalLevels) {
            this.currentLevel = level;
            this.saveState();
            return true;
        }
        return false;
    }

    /**
     * Check if level is unlocked
     */
    isLevelUnlocked(level) {
        return this.unlockedLevels.includes(level);
    }

    /**
     * Unlock next level
     */
    unlockNextLevel() {
        const nextLevel = this.currentLevel + 1;
        if (nextLevel <= this.totalLevels && !this.unlockedLevels.includes(nextLevel)) {
            this.unlockedLevels.push(nextLevel);
            this.unlockedLevels.sort((a, b) => a - b);
            this.saveState();
            return nextLevel;
        }
        return null;
    }

    /**
     * Get all unlocked levels
     */
    getUnlockedLevels() {
        return [...this.unlockedLevels];
    }

    /**
     * Get progress percentage
     */
    getProgress() {
        return (this.unlockedLevels.length / this.totalLevels) * 100;
    }

    /**
     * Check if game is complete
     */
    isGameComplete() {
        return this.unlockedLevels.length === this.totalLevels;
    }

    /**
     * Set user profile
     */
    setUserProfile(profile) {
        this.userProfile = profile;
        this.saveState();
    }

    /**
     * Get user profile
     */
    getUserProfile() {
        return this.userProfile;
    }

    /**
     * Save state to localStorage
     */
    saveState() {
        const state = {
            currentLevel: this.currentLevel,
            unlockedLevels: this.unlockedLevels,
            userProfile: this.userProfile,
            timestamp: new Date().toISOString()
        };
        try {
            localStorage.setItem(this.storageKey, JSON.stringify(state));
        } catch (e) {
            console.warn('Failed to save game state:', e);
        }
    }

    /**
     * Load state from localStorage
     */
    loadState() {
        try {
            const savedState = localStorage.getItem(this.storageKey);
            if (savedState) {
                const state = JSON.parse(savedState);
                this.currentLevel = state.currentLevel || 1;
                this.unlockedLevels = state.unlockedLevels || [1];
                this.userProfile = state.userProfile || null;
            }
        } catch (e) {
            console.warn('Failed to load game state:', e);
            // Reset to defaults if load fails
            this.currentLevel = 1;
            this.unlockedLevels = [1];
            this.userProfile = null;
        }
    }

    /**
     * Reset game to initial state
     */
    resetGame() {
        this.currentLevel = 1;
        this.unlockedLevels = [1];
        this.userProfile = null;
        this.saveState();
    }

    /**
     * Get level info
     */
    getLevelInfo(level) {
        const levelInfo = {
            1: {
                title: 'Meet Me',
                icon: '👤',
                description: 'Who am I? Let\'s start here.'
            },
            2: {
                title: 'My Toolbox',
                icon: '🛠️',
                description: 'The skills and technologies I\'ve mastered.'
            },
            3: {
                title: 'Work History',
                icon: '💼',
                description: 'My professional journey and growth.'
            },
            4: {
                title: 'What I\'ve Built',
                icon: '🚀',
                description: 'A showcase of my most proud projects.'
            },
            5: {
                title: 'Recognition',
                icon: '🏆',
                description: 'Certifications, awards, and recognitions.'
            },
            6: {
                title: 'Get In Touch',
                icon: '💬',
                description: 'Let\'s connect! Send me a message.'
            }
        };

        return levelInfo[level] || null;
    }

    /**
     * Get hint for current level
     */
    getHint(level) {
        const hints = {
            1: 'Complete this level to unlock the next!',
            2: 'Explore all the skills and technologies I\'ve learned.',
            3: 'Review my work experience and professional growth.',
            4: 'Check out the projects I\'ve built and contributed to.',
            5: 'See the achievements and recognitions I\'ve earned.',
            6: 'Complete all levels and reach this final stage to connect!'
        };

        return hints[level] || 'Complete this level to unlock the next!';
    }
}

// Create global game state instance
const gameState = new GameState();
