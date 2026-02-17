/**
 * Animations Module
 * Handles all animation utilities and effects
 */

class AnimationUtils {
    /**
     * Level transition animation
     */
    static levelTransition(fromLevel, toLevel) {
        return new Promise((resolve) => {
            const currentContent = document.querySelector(`.level-content[data-level="${fromLevel}"]`);
            const nextContent = document.querySelector(`.level-content[data-level="${toLevel}"]`);

            if (currentContent && nextContent) {
                // Hide current level
                currentContent.classList.remove('active');
                
                // Show next level with animation
                nextContent.classList.add('active');
                
                // Trigger animation by accessing offsetHeight to reflow
                void nextContent.offsetHeight;
                
                // Scroll to top of content
                const contentArea = document.querySelector('.content-area');
                if (contentArea) {
                    contentArea.scrollTop = 0;
                }
                
                // Resolve after animation completes
                setTimeout(() => resolve(), 500);
            } else {
                resolve();
            }
        });
    }

    /**
     * Content reveal animation
     */
    static revealContent(element, delay = 0) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            setTimeout(() => {
                element.style.opacity = '0';
                element.style.transform = 'translateY(20px)';
                
                // Trigger reflow
                void element.offsetHeight;
                
                element.style.transition = 'all 0.6s cubic-bezier(0.4, 0, 0.2, 1)';
                element.style.opacity = '1';
                element.style.transform = 'translateY(0)';
                
                setTimeout(() => resolve(), 600);
            }, delay);
        });
    }

    /**
     * Card flip animation
     */
    static flipCard(element, duration = 600) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            element.style.transition = `transform ${duration}ms cubic-bezier(0.68, -0.55, 0.265, 1.55)`;
            element.style.transform = 'rotateY(360deg)';
            
            setTimeout(() => {
                element.style.transition = '';
                element.style.transform = '';
                resolve();
            }, duration);
        });
    }

    /**
     * Fade in animation
     */
    static fadeIn(element, duration = 600) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            element.style.opacity = '0';
            element.style.transition = `opacity ${duration}ms ease-in-out`;
            
            // Trigger reflow
            void element.offsetHeight;
            
            element.style.opacity = '1';
            
            setTimeout(() => {
                element.style.transition = '';
                resolve();
            }, duration);
        });
    }

    /**
     * Scale animation
     */
    static scale(element, fromScale = 0.9, toScale = 1, duration = 600) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            element.style.transform = `scale(${fromScale})`;
            element.style.transition = `transform ${duration}ms cubic-bezier(0.4, 0, 0.2, 1)`;
            
            // Trigger reflow
            void element.offsetHeight;
            
            element.style.transform = `scale(${toScale})`;
            
            setTimeout(() => {
                element.style.transition = '';
                resolve();
            }, duration);
        });
    }

    /**
     * Slide in animation
     */
    static slideIn(element, direction = 'up', duration = 600) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            const transform = {
                'up': 'translateY(30px)',
                'down': 'translateY(-30px)',
                'left': 'translateX(30px)',
                'right': 'translateX(-30px)'
            }[direction] || 'translateY(30px)';

            element.style.opacity = '0';
            element.style.transform = transform;
            element.style.transition = `all ${duration}ms cubic-bezier(0.4, 0, 0.2, 1)`;
            
            // Trigger reflow
            void element.offsetHeight;
            
            element.style.opacity = '1';
            element.style.transform = 'translate(0, 0)';
            
            setTimeout(() => {
                element.style.transition = '';
                resolve();
            }, duration);
        });
    }

    /**
     * Shake animation
     */
    static shake(element, duration = 400) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            const originalTransform = element.style.transform;
            const distance = 5;
            const steps = 4;
            const stepDuration = duration / (steps * 2);

            let step = 0;
            const shake = () => {
                if (step < steps * 2) {
                    const offset = step % 2 === 0 ? distance : -distance;
                    element.style.transform = `translateX(${offset}px)`;
                    step++;
                    setTimeout(shake, stepDuration);
                } else {
                    element.style.transform = originalTransform;
                    resolve();
                }
            };

            shake();
        });
    }

    /**
     * Bounce animation
     */
    static bounce(element, duration = 600) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            element.style.transition = `transform ${duration}ms cubic-bezier(0.68, -0.55, 0.265, 1.55)`;
            element.style.transform = 'scale(1.1)';
            
            setTimeout(() => {
                element.style.transform = 'scale(1)';
                setTimeout(() => {
                    element.style.transition = '';
                    resolve();
                }, duration);
            }, 50);
        });
    }

    /**
     * Pulse animation
     */
    static pulse(element, duration = 1000, count = 3) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            let pulses = 0;
            const pulse = () => {
                if (pulses < count) {
                    element.style.transition = `opacity ${duration / 2}ms ease-in-out`;
                    element.style.opacity = '0.5';
                    
                    setTimeout(() => {
                        element.style.opacity = '1';
                        pulses++;
                        setTimeout(pulse, duration / 2);
                    }, duration / 2);
                } else {
                    element.style.transition = '';
                    resolve();
                }
            };

            pulse();
        });
    }

    /**
     * Stagger animation for multiple elements
     */
    static staggerElements(elements, duration = 600, delay = 100) {
        return Promise.all(
            Array.from(elements).map((el, index) => 
                this.slideIn(el, 'up', duration)
                    .then(() => new Promise(resolve => 
                        setTimeout(resolve, delay)
                    ))
            )
        );
    }

    /**
     * Lock animation (visual feedback when level is locked)
     */
    static lockAnimation(element, duration = 400) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            element.style.transition = `all ${duration}ms ease-in-out`;
            element.style.opacity = '0.5';
            element.style.cursor = 'not-allowed';
            
            setTimeout(() => {
                element.style.transition = '';
                resolve();
            }, duration);
        });
    }

    /**
     * Unlock animation (visual feedback when level is unlocked)
     */
    static unlockAnimation(element, duration = 600) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            element.style.transition = `all ${duration}ms cubic-bezier(0.68, -0.55, 0.265, 1.55)`;
            element.style.opacity = '1';
            element.style.cursor = 'pointer';
            element.style.transform = 'scale(1.05)';
            
            setTimeout(() => {
                element.style.transform = 'scale(1)';
                element.style.transition = '';
                resolve();
            }, duration);
        });
    }

    /**
     * Success animation
     */
    static success(element, duration = 800) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            // Add checkmark animation
            element.style.transition = `all ${duration}ms ease-in-out`;
            element.style.transform = 'scale(1.1)';
            element.style.color = '#48c774'; // success color
            
            setTimeout(() => {
                element.style.transform = 'scale(1)';
                setTimeout(() => {
                    element.style.transition = '';
                    element.style.color = '';
                    resolve();
                }, duration);
            }, 50);
        });
    }

    /**
     * Error animation
     */
    static error(element, duration = 400) {
        return this.shake(element, duration);
    }

    /**
     * Loading spinner animation (CSS-based)
     */
    static setupLoadingSpinner() {
        const style = document.createElement('style');
        style.textContent = `
            @keyframes spin {
                from { transform: rotate(0deg); }
                to { transform: rotate(360deg); }
            }
            
            .fa-spinner {
                animation: spin 1.5s linear infinite;
            }
        `;
        document.head.appendChild(style);
    }

    /**
     * Delay utility
     */
    static delay(ms = 1000) {
        return new Promise(resolve => setTimeout(resolve, ms));
    }

    /**
     * Animate progress bar fill
     */
    static animateProgressBar(element, fromPercent = 0, toPercent = 100, duration = 1000) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            element.style.transition = `width ${duration}ms ease-in-out`;
            element.style.width = `${toPercent}%`;
            
            setTimeout(() => {
                element.style.transition = '';
                resolve();
            }, duration);
        });
    }

    /**
     * Glitch effect animation
     */
    static glitch(element, duration = 300) {
        return new Promise((resolve) => {
            if (!element) {
                resolve();
                return;
            }

            const steps = 6;
            const offsets = [-2, 2, -2, 2, -1, 0];
            let step = 0;

            const glitchStep = () => {
                if (step < steps) {
                    element.style.transform = `translateX(${offsets[step]}px)`;
                    step++;
                    setTimeout(glitchStep, duration / steps);
                } else {
                    element.style.transform = '';
                    resolve();
                }
            };

            glitchStep();
        });
    }
}

// Setup loading spinner styles on page load
window.addEventListener('DOMContentLoaded', () => {
    AnimationUtils.setupLoadingSpinner();
});
