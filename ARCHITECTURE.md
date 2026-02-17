# Interactive Developer Portfolio Platform - Level-Based Career Journey

## 1. System Architecture Overview

### Technology Stack
- **Backend**: Java 17, Spring Boot 3.2, Maven
- **Frontend**: HTML5, CSS3, Vanilla JavaScript
- **Database**: MySQL (H2 for development)
- **Architecture Pattern**: MVC with REST APIs
- **Deployment**: Spring Boot executable JAR + Nginx reverse proxy

### High-Level Architecture Diagram
```
┌─────────────────────────────────────────────────────────────┐
│                        Frontend (HTML/CSS/JS)                │
│  - Level-based UI (6 levels)                                 │
│  - Game-like progress state management                       │
│  - API consumption with fetch()                              │
└─────────────────────────────────────────────────────────────┘
                            ↕
┌─────────────────────────────────────────────────────────────┐
│                      REST API Layer (Spring Boot)             │
│  GET /api/profile      → Profile info (name, role, links)     │
│  GET /api/skills       → Skills array (Java, Spring, etc.)    │
│  GET /api/experience   → Experience timeline                  │
│  GET /api/projects     → Projects array                       │
│  GET /api/achievements → Certifications & awards              │
│  GET /api/contact      → Contact information                  │
└─────────────────────────────────────────────────────────────┘
                            ↕
┌─────────────────────────────────────────────────────────────┐
│              Service Layer (Business Logic)                   │
│  - ProfileService                                             │
│  - SkillService                                               │
│  - ExperienceService                                          │
│  - ProjectService                                             │
│  - AchievementService                                         │
└─────────────────────────────────────────────────────────────┘
                            ↕
┌─────────────────────────────────────────────────────────────┐
│           Data Access Layer (Repositories)                    │
│  - ProfileRepository (JPA)                                    │
│  - SkillRepository (JPA)                                      │
│  - ExperienceRepository (JPA)                                 │
│  - ProjectRepository (JPA)                                    │
│  - AchievementRepository (JPA)                                │
└─────────────────────────────────────────────────────────────┘
                            ↕
┌─────────────────────────────────────────────────────────────┐
│                    Database (MySQL/H2)                        │
│  - profile_info                                               │
│  - skills                                                     │
│  - experience                                                 │
│  - projects                                                   │
│  - achievements                                               │
└─────────────────────────────────────────────────────────────┘
```

---

## 2. Package Structure

```
src/main/java/com/mrudula/portfolio/
├── PortfolioAppApplication.java        (Spring Boot entry point)
│
├── config/
│   └── CorsConfig.java                 (CORS setup for frontend)
│
├── controller/
│   ├── ProfileController.java
│   ├── SkillController.java
│   ├── ExperienceController.java
│   ├── ProjectController.java
│   └── AchievementController.java
│
├── service/
│   ├── ProfileService.java
│   ├── SkillService.java
│   ├── ExperienceService.java
│   ├── ProjectService.java
│   └── AchievementService.java
│
├── repository/
│   ├── ProfileRepository.java
│   ├── SkillRepository.java
│   ├── ExperienceRepository.java
│   ├── ProjectRepository.java
│   └── AchievementRepository.java
│
├── model/
│   ├── Profile.java
│   ├── Skill.java
│   ├── Experience.java
│   ├── Project.java
│   └── Achievement.java
│
├── dto/
│   ├── ProfileDTO.java
│   ├── SkillDTO.java
│   ├── ExperienceDTO.java
│   ├── ProjectDTO.java
│   └── AchievementDTO.java
│
└── exception/
    ├── GlobalExceptionHandler.java
    └── ResourceNotFoundException.java

src/main/resources/
├── static/
│   ├── css/
│   │   ├── styles.css               (Main styles)
│   │   └── animations.css           (Game animations)
│   ├── js/
│   │   ├── app.js                   (Main app logic)
│   │   ├── api.js                   (API client)
│   │   ├── gameState.js             (Level management)
│   │   └── animations.js            (UI animations)
│   └── images/
│       └── (favicon, icons, etc.)
│
├── templates/
│   └── index.html                   (Main HTML template)
│
└── application.yml                  (Configuration)
```

---

## 3. Data Models & DTOs

### Profile Model
```java
Profile {
  - id: Long (PK)
  - fullName: String ("Mrudula Kotkar")
  - role: String ("Java Backend Engineer")
  - location: String
  - bio: String
  - resumeUrl: String
  - linkedinUrl: String
  - githubUrl: String
  - emailAddress: String
  - profileImageUrl: String
}
```

### Skill Model
```java
Skill {
  - id: Long (PK)
  - skillName: String
  - category: String (BACKEND, FRONTEND, CLOUD, DATABASE)
  - proficiencyLevel: String (BEGINNER, INTERMEDIATE, ADVANCED, EXPERT)
  - yearsOfExperience: Integer
}
```

### Experience Model
```java
Experience {
  - id: Long (PK)
  - companyName: String
  - position: String
  - startDate: LocalDate
  - endDate: LocalDate (null if current)
  - description: String
  - isCurrentJob: Boolean
  - technologies: List<String> (JSON field or relationship)
}
```

### Project Model
```java
Project {
  - id: Long (PK)
  - projectName: String
  - description: String
  - technologies: List<String>
  - startDate: LocalDate
  - endDate: LocalDate (null if ongoing)
  - githubUrl: String
  - demoUrl: String (optional)
  - imageUrl: String
  - keyAchievements: String
}
```

### Achievement Model
```java
Achievement {
  - id: Long (PK)
  - title: String
  - issuer: String
  - issueDate: LocalDate
  - credentialUrl: String (optional)
  - description: String
  - type: String (CERTIFICATION, AWARD, BADGE)
}
```

---

## 4. REST API Endpoints

### Profile Endpoints
```
GET  /api/profile              → Get all profile info
GET  /api/profile/{id}         → Get profile by ID
POST /api/profile              → Create profile (admin only)
PUT  /api/profile/{id}         → Update profile (admin only)
DELETE /api/profile/{id}       → Delete profile (admin only)
```

### Skills Endpoints
```
GET  /api/skills               → Get all skills
GET  /api/skills/{id}          → Get skill by ID
POST /api/skills               → Create skill (admin only)
PUT  /api/skills/{id}          → Update skill (admin only)
DELETE /api/skills/{id}        → Delete skill (admin only)
```

### Experience Endpoints
```
GET  /api/experience           → Get all experiences
GET  /api/experience/{id}      → Get experience by ID
POST /api/experience           → Create experience (admin only)
PUT  /api/experience/{id}      → Update experience (admin only)
DELETE /api/experience/{id}    → Delete experience (admin only)
```

### Projects Endpoints
```
GET  /api/projects             → Get all projects
GET  /api/projects/{id}        → Get project by ID
POST /api/projects             → Create project (admin only)
PUT  /api/projects/{id}        → Update project (admin only)
DELETE /api/projects/{id}      → Delete project (admin only)
```

### Achievements Endpoints
```
GET  /api/achievements         → Get all achievements
GET  /api/achievements/{id}    → Get achievement by ID
POST /api/achievements         → Create achievement (admin only)
PUT  /api/achievements/{id}    → Update achievement (admin only)
DELETE /api/achievements/{id}  → Delete achievement (admin only)
```

### Contact Endpoints
```
GET  /api/contact              → Get contact form
POST /api/contact              → Submit contact form
```

---

## 5. Frontend Structure (Game Levels)

### Level Flow
```
┌─────────────────────────────────────────────────────────┐
│  Level 0: Landing Screen                                 │
│  ├─ Title: "Mrudula's Developer Journey"                │
│  ├─ Subtitle: "An interactive portfolio experience"     │
│  └─ Button: "Start Journey" → Go to Level 1             │
└─────────────────────────────────────────────────────────┘
                         ↓
┌─────────────────────────────────────────────────────────┐
│  Level 1: Profile Section                                │
│  ├─ Profile picture, name, role                         │
│  ├─ Location, bio                                        │
│  ├─ Resume download button                              │
│  ├─ Social links (LinkedIn, GitHub)                     │
│  └─ Progress: 1/6 | Button: "Next Level"               │
└─────────────────────────────────────────────────────────┘
                         ↓
┌─────────────────────────────────────────────────────────┐
│  Level 2: Skills World                                   │
│  ├─ Skill cards in categories (Backend, Frontend, etc.) │
│  ├─ Proficiency levels (Beginner → Expert)             │
│  ├─ Years of experience                                 │
│  └─ Progress: 2/6 | Buttons: "Previous" / "Next Level" │
└─────────────────────────────────────────────────────────┘
                         ↓
┌─────────────────────────────────────────────────────────┐
│  Level 3: Experience Timeline                            │
│  ├─ Vertical timeline of jobs                            │
│  ├─ Company, position, duration                         │
│  ├─ Technologies used, description                      │
│  └─ Progress: 3/6 | Buttons: "Previous" / "Next Level" │
└─────────────────────────────────────────────────────────┘
                         ↓
┌─────────────────────────────────────────────────────────┐
│  Level 4: Projects Arena                                 │
│  ├─ Project cards with images                            │
│  ├─ Project description, tech stack                     │
│  ├─ GitHub/Demo links                                    │
│  └─ Progress: 4/6 | Buttons: "Previous" / "Next Level" │
└─────────────────────────────────────────────────────────┘
                         ↓
┌─────────────────────────────────────────────────────────┐
│  Level 5: Achievements & Certifications                  │
│  ├─ Achievement cards                                    │
│  ├─ Issuer, issue date, type                            │
│  ├─ Credential links                                     │
│  └─ Progress: 5/6 | Buttons: "Previous" / "Next Level" │
└─────────────────────────────────────────────────────────┘
                         ↓
┌─────────────────────────────────────────────────────────┐
│  Level 6: Contact Screen                                 │
│  ├─ "Let's Connect" heading                              │
│  ├─ Contact form (Name, Email, Message)                │
│  ├─ Email, phone, social links                          │
│  └─ Progress: 6/6 | Button: "Back to Start"           │
└─────────────────────────────────────────────────────────┘
```

---

## 6. Frontend State Management (Vanilla JS)

### GameState Object
```javascript
const gameState = {
  currentLevel: 0,          // 0-6
  unlockedLevels: [0],      // Which levels are unlocked
  profileData: {},          // Cached profile data
  skillsData: [],           // Cached skills data
  experienceData: [],       // Cached experience data
  projectsData: [],         // Cached projects data
  achievementsData: [],     // Cached achievements data
  isLoading: false,
  currentTheme: 'dark'
};
```

### Frontend API Client
```javascript
// api.js - Centralized API calls
const API = {
  getProfile: async () => fetch('/api/profile'),
  getSkills: async () => fetch('/api/skills'),
  getExperience: async () => fetch('/api/experience'),
  getProjects: async () => fetch('/api/projects'),
  getAchievements: async () => fetch('/api/achievements'),
  submitContact: async (data) => fetch('/api/contact', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data)
  })
};
```

---

## 7. Key Features

### 1. Level-Based Navigation
- Users click "Next Level" to progress
- No traditional scrolling
- Smooth transitions between levels
- Progress bar shows current level

### 2. Game-Like Animations
- Level unlock animations
- Fade-in effects for content
- Loading spinners for API calls
- Hover effects on interactive elements

### 3. Dark Theme UI
- Professional dark color scheme
- Minimalist, clean design
- Responsive layout (Mobile, Tablet, Desktop)
- High contrast for accessibility

### 4. Data Persistence
- Frontend caches API data in gameState
- No redundant API calls
- Smooth experience navigation

### 5. Exception Handling
- Global exception handler in Spring Boot
- User-friendly error messages
- API returns standard error format

---

## 8. Development Phases

### Phase 1: Backend Setup ✓
- [x] Maven project structure
- [x] Spring Boot configuration
- [ ] Models and DTOs
- [ ] Controllers and Services
- [ ] Repositories
- [ ] Exception handling
- [ ] CORS configuration

### Phase 2: Frontend Setup
- [ ] HTML layout (all 6 levels)
- [ ] CSS styling (dark theme)
- [ ] JavaScript state management
- [ ] API client

### Phase 3: Integration
- [ ] API ↔ Frontend data binding
- [ ] Level animations
- [ ] Form submission

### Phase 4: Deployment
- [ ] AWS EC2 setup
- [ ] Nginx configuration
- [ ] SSL certificate
- [ ] Production database

---

## 9. Error Handling Strategy

### Standard API Response Format
```json
{
  "success": true,
  "data": {},
  "message": "Success"
}
```

```json
{
  "success": false,
  "error": "RESOURCE_NOT_FOUND",
  "message": "Profile not found",
  "statusCode": 404
}
```

---

## 10. Security Considerations

1. **CORS Setup**: Allow frontend origin only
2. **Input Validation**: All input validated in DTOs
3. **Rate Limiting**: Optional for contact form
4. **SSL/TLS**: Required for production
5. **Environment Variables**: Sensitive data in .env or application-prod.yml

---

## Next Steps

1. ✅ **Architecture Design** (Current - Review & Approve)
2. ⏭️ **Backend Implementation** (Models, DTOs, Controllers, Services)
3. ⏭️ **Frontend Layout** (HTML + CSS for all levels)
4. ⏭️ **Animations & Interactions** (JavaScript + API integration)
5. ⏭️ **Deployment** (AWS EC2 + Nginx)

---

**Please review this architecture and confirm before proceeding to Step 2: Backend Implementation.**

Do you have any changes, suggestions, or approvals for this architecture?
