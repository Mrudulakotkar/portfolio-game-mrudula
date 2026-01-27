# Visual Reference Guide - Portfolio Game Architecture

## Frontend User Journey (Game Levels)

```
                    START
                      ↓
        ┌─────────────────────────┐
        │  Level 0: Landing       │
        │  "Start Journey" Button  │
        └────────────┬────────────┘
                     │ (click)
        ┌────────────▼────────────┐
        │  Level 1: Profile       │◄─── Fetches /api/profile
        │  Name, Role, Location   │     Shows: pic, bio, resume
        │  Progress: 1/6          │     Link: LinkedIn, GitHub
        └────────────┬────────────┘
                     │ (Next Level)
        ┌────────────▼────────────┐
        │  Level 2: Skills        │◄─── Fetches /api/skills
        │  Java, Spring, MySQL    │     Shows: Skill cards
        │  Progress: 2/6          │     Proficiency levels
        └────────────┬────────────┘
                     │ (Next Level)
        ┌────────────▼────────────┐
        │  Level 3: Experience    │◄─── Fetches /api/experience
        │  LearnQoch, Engineuspark│     Shows: Timeline
        │  Progress: 3/6          │     Duration, Tech stack
        └────────────┬────────────┘
                     │ (Next Level)
        ┌────────────▼────────────┐
        │  Level 4: Projects      │◄─── Fetches /api/projects
        │  IoT EV, Blockchain RTO │     Shows: Project cards
        │  Progress: 4/6          │     GitHub, Demo links
        └────────────┬────────────┘
                     │ (Next Level)
        ┌────────────▼────────────┐
        │  Level 5: Achievements  │◄─── Fetches /api/achievements
        │  Certifications, Awards │     Shows: Achievement cards
        │  Progress: 5/6          │     Issuer, Date, Link
        └────────────┬────────────┘
                     │ (Next Level)
        ┌────────────▼────────────┐
        │  Level 6: Contact       │◄─── POST /api/contact
        │  "Let's Connect"        │     Shows: Contact form
        │  Progress: 6/6          │     Email, Phone, Social
        └────────────┬────────────┘
                     │
                    END
```

---

## Backend REST API Hierarchy

```
                    ┌──────────────┐
                    │   Frontend   │
                    └──────┬───────┘
                           │ (HTTP Requests)
                           ▼
                    ┌──────────────┐
        ┌──────────►│ Controllers  │◄──────────┐
        │           └──────┬───────┘           │
        │                  │                   │
        ▼                  ▼                   ▼
    ┌────────┐      ┌──────────┐      ┌────────────┐
    │Profile │      │  Skills  │      │ Experience │
    │API     │      │  API     │      │  API       │
    └────┬───┘      └────┬─────┘      └────┬───────┘
         │               │                  │
         │               │                  │
    ┌────▼────┐      ┌────▼─────┐      ┌────▼───────┐
    │Profile  │      │  Skill   │      │ Experience │
    │Service  │      │ Service  │      │  Service   │
    └────┬────┘      └────┬─────┘      └────┬───────┘
         │               │                  │
         │               │                  │
    ┌────▼──────────┐ ┌────▼──────────┐ ┌────▼──────────┐
    │   Profile     │ │     Skill     │ │   Experience  │
    │ Repository    │ │  Repository   │ │  Repository   │
    │  (JPA)        │ │   (JPA)       │ │   (JPA)       │
    └────┬──────────┘ └────┬──────────┘ └────┬──────────┘
         │                │                  │
         └────────┬───────┴──────────┬───────┘
                  │                  │
                  ▼                  ▼
           ┌─────────────────────────┐
           │   MySQL Database        │
           │ (Production) / H2 (Dev) │
           └─────────────────────────┘

Similar pattern for:
  - Projects API
  - Achievements API
  - Contact API
```

---

## Data Flow: Level Navigation

```
User clicks "Next Level" button
        │
        ▼
JavaScript app.js receives click
        │
        ▼
Update gameState.currentLevel++
        │
        ▼
Fetch data from /api/{section}
        │
        ▼
Backend Controller receives request
        │
        ▼
Service layer processes request
        │
        ▼
Repository queries database
        │
        ▼
Return data to Controller
        │
        ▼
Controller returns JSON (DTO)
        │
        ▼
Frontend receives response
        │
        ▼
Cache data in gameState
        │
        ▼
Render new level with animation
        │
        ▼
User sees new content
```

---

## Package Dependency Flow (Clean Architecture)

```
┌─────────────────────────────────────┐
│         HTTP Request (REST)          │
└────────────────┬────────────────────┘
                 │
                 ▼
┌─────────────────────────────────────┐
│        Controller Layer              │
│  (HTTP endpoint handling)            │
│  - Receives request                  │
│  - Validates input                   │
│  - Calls service                     │
│  - Returns response (DTO)            │
└────────────────┬────────────────────┘
                 │
                 ▼ (depends on)
┌─────────────────────────────────────┐
│        Service Layer                 │
│  (Business logic)                    │
│  - Implements domain logic           │
│  - Uses repositories                 │
│  - Returns domain objects            │
└────────────────┬────────────────────┘
                 │
                 ▼ (depends on)
┌─────────────────────────────────────┐
│      Repository Layer (DAO)          │
│  (Data access)                       │
│  - JPA interfaces                    │
│  - Query database                    │
│  - Returns entities                  │
└────────────────┬────────────────────┘
                 │
                 ▼ (depends on)
┌─────────────────────────────────────┐
│         Model Layer (JPA)            │
│  (Domain entities)                   │
│  - Mapped to database tables         │
│  - Contains business data            │
└────────────────┬────────────────────┘
                 │
                 ▼
┌─────────────────────────────────────┐
│          Database (MySQL)            │
│  - Persistent data storage           │
└─────────────────────────────────────┘

Note: Controller → DTO (data transfer)
      Model → Entity (database mapping)
```

---

## Folder Structure Detail

```
src/main/java/com/mrudula/portfolio/
│
├── PortfolioAppApplication.java    [Main Entry Point]
│
├── controller/
│   ├── ProfileController.java      [GET /api/profile]
│   ├── SkillController.java        [GET /api/skills]
│   ├── ExperienceController.java   [GET /api/experience]
│   ├── ProjectController.java      [GET /api/projects]
│   └── AchievementController.java  [GET /api/achievements]
│
├── service/
│   ├── ProfileService.java         [Business logic]
│   ├── SkillService.java
│   ├── ExperienceService.java
│   ├── ProjectService.java
│   └── AchievementService.java
│
├── repository/
│   ├── ProfileRepository.java      [Data access]
│   ├── SkillRepository.java        [Extends JpaRepository<T, ID>]
│   ├── ExperienceRepository.java
│   ├── ProjectRepository.java
│   └── AchievementRepository.java
│
├── model/
│   ├── Profile.java                [@Entity]
│   ├── Skill.java                  [JPA models]
│   ├── Experience.java
│   ├── Project.java
│   └── Achievement.java
│
├── dto/
│   ├── ProfileDTO.java             [API Response DTOs]
│   ├── SkillDTO.java
│   ├── ExperienceDTO.java
│   ├── ProjectDTO.java
│   └── AchievementDTO.java
│
├── exception/
│   ├── GlobalExceptionHandler.java [@ControllerAdvice]
│   ├── ResourceNotFoundException.java
│   └── ValidationException.java
│
└── config/
    └── CorsConfig.java             [CORS setup]

src/main/resources/
│
├── static/
│   ├── css/
│   │   ├── styles.css              [Main styles, dark theme]
│   │   └── animations.css          [Level transitions]
│   │
│   ├── js/
│   │   ├── gameState.js            [App state management]
│   │   ├── api.js                  [API client]
│   │   ├── animations.js           [Animation utilities]
│   │   └── app.js                  [Main app logic]
│   │
│   └── images/
│       └── (favicon, icons, etc.)
│
├── templates/
│   └── index.html                  [Main HTML template]
│
└── application.yml                 [Config file]
```

---

## Technology Integration Points

```
┌──────────────────────────────────────────────────────┐
│                   Frontend (Browser)                  │
│                   ├─ HTML5 Structure                  │
│                   ├─ CSS3 (Dark Theme, Animations)   │
│                   └─ Vanilla JS (No frameworks)      │
└──────────────┬───────────────────────────────────────┘
               │
          HTTP/HTTPS
      (Fetch API, JSON)
               │
┌──────────────▼───────────────────────────────────────┐
│              Spring Boot (Backend)                    │
│  ├─ Spring Web (REST controllers)                     │
│  ├─ Spring Data JPA (ORM, Repositories)              │
│  └─ Spring Boot Config (application.yml)            │
└──────────────┬───────────────────────────────────────┘
               │
          JDBC Protocol
               │
┌──────────────▼───────────────────────────────────────┐
│         Database (MySQL / H2)                         │
│  ├─ profile_info table                                │
│  ├─ skills table                                      │
│  ├─ experience table                                  │
│  ├─ projects table                                    │
│  └─ achievements table                                │
└───────────────────────────────────────────────────────┘
```

---

## Deployment Architecture

```
┌─────────────────────────────────────────────────┐
│              Internet Users                      │
│                (0.0.0.0:443)                    │
└────────────────────┬────────────────────────────┘
                     │ HTTPS
                     │
┌────────────────────▼────────────────────────────┐
│            Nginx Reverse Proxy                   │
│  (AWS EC2, port 443, SSL Certificate)           │
│  Routes requests to Spring Boot                 │
└────────────────────┬────────────────────────────┘
                     │ HTTP (internal)
                     │ :8080
┌────────────────────▼────────────────────────────┐
│       Spring Boot Application                    │
│  - PortfolioAppApplication.jar                  │
│  - Embedded Tomcat                              │
│  - REST API endpoints                           │
└────────────────────┬────────────────────────────┘
                     │ JDBC
                     │
┌────────────────────▼────────────────────────────┐
│           MySQL Database                         │
│  (AWS RDS or local MySQL on EC2)                │
│  - All portfolio data                            │
└─────────────────────────────────────────────────┘
```

---

This visual reference will help you understand the architecture while reviewing!
