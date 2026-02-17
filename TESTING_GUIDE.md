# Backend Testing Guide - Phase 2

## ✅ All Backend Code Complete!

29 Java classes created with complete REST API implementation.

---

## 🚀 Quick Start

### Build and Run
```bash
# Install Maven first (if not installed)
# https://maven.apache.org/download.cgi

# Then in project directory:
mvn clean install
mvn spring-boot:run
```

### URL to Test
```
http://localhost:8080/api
```

---

## 📡 API Endpoints Summary

### 1. Profile Level
```
GET  /api/profile              Get all profiles
GET  /api/profile/1            Get profile by ID (1)
GET  /api/profile/primary      Get primary profile (shortcut)
POST /api/profile              Create new profile
PUT  /api/profile/1            Update profile
DEL  /api/profile/1            Delete profile
```

### 2. Skills Level
```
GET  /api/skills               Get all skills
GET  /api/skills/1             Get skill by ID
GET  /api/skills/category/BACKEND         Get Backend skills
GET  /api/skills/proficiency/EXPERT       Get Expert skills
POST /api/skills               Create new skill
PUT  /api/skills/1             Update skill
DEL  /api/skills/1             Delete skill
```

### 3. Experience Level
```
GET  /api/experience           Get all experiences
GET  /api/experience/1         Get experience by ID
GET  /api/experience/current   Get current jobs (IsCurrentJob=true)
POST /api/experience           Create new experience
PUT  /api/experience/1         Update experience
DEL  /api/experience/1         Delete experience
```

### 4. Projects Level
```
GET  /api/projects             Get all projects
GET  /api/projects/1           Get project by ID
POST /api/projects             Create new project
PUT  /api/projects/1           Update project
DEL  /api/projects/1           Delete project
```

### 5. Achievements Level
```
GET  /api/achievements         Get all achievements
GET  /api/achievements/1       Get achievement by ID
GET  /api/achievements/type/CERTIFICATION  Get certifications
POST /api/achievements         Create new achievement
PUT  /api/achievements/1       Update achievement
DEL  /api/achievements/1       Delete achievement
```

### 6. Contact Level
```
GET  /api/contact              Get contact info
POST /api/contact              Submit contact form
```

---

## 🧪 Sample CURL Commands

### Get All Skills
```bash
curl http://localhost:8080/api/skills
```

### Get Skills by Category
```bash
curl http://localhost:8080/api/skills/category/BACKEND
```

### Get All Experience
```bash
curl http://localhost:8080/api/experience
```

### Get Current Jobs
```bash
curl http://localhost:8080/api/experience/current
```

### Get All Projects
```bash
curl http://localhost:8080/api/projects
```

### Get All Achievements
```bash
curl http://localhost:8080/api/achievements
```

### Get Contact Info
```bash
curl http://localhost:8080/api/contact
```

### Submit Contact Form
```bash
curl -X POST http://localhost:8080/api/contact \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "message": "Great portfolio!"
  }'
```

### Create New Profile
```bash
curl -X POST http://localhost:8080/api/profile \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "New Person",
    "role": "Senior Developer",
    "location": "New York",
    "bio": "Passionate developer",
    "emailAddress": "newperson@example.com"
  }'
```

### Create New Skill
```bash
curl -X POST http://localhost:8080/api/skills \
  -H "Content-Type: application/json" \
  -d '{
    "skillName": "Docker",
    "category": "TOOLS",
    "proficiencyLevel": "ADVANCED",
    "yearsOfExperience": 2,
    "description": "Container orchestration"
  }'
```

---

## 📊 Sample Data Already Initialized

When app starts, you'll have:

### 1 Profile
- **Name**: Mrudula Kotkar
- **Role**: Java Backend Engineer
- **Location**: Pune, India

### 6 Skills
- Java (EXPERT)
- Spring Boot (ADVANCED)
- MySQL (ADVANCED)
- Microservices (ADVANCED)
- AWS EC2 (INTERMEDIATE)
- REST APIs (EXPERT)

### 2 Experience
- **Current**: LearnQoch - Associate Backend Engineer
- **Previous**: Engineuspark - Java Intern

### 2 Projects
- IoT EV Wireless Charging System
- Blockchain-based RTO Fine Collection System

### 3 Achievements
- Oracle Certified Associate Java Programmer
- Spring Boot Certified Developer
- Developer of the Month

---

## 🎯 Response Format

### Success Response (Profile)
```json
{
  "success": true,
  "data": {
    "id": 1,
    "fullName": "Mrudula Kotkar",
    "role": "Java Backend Engineer",
    "location": "Pune, India",
    "bio": "Passionate about building...",
    "resumeUrl": "https://...",
    "linkedinUrl": "https://...",
    "githubUrl": "https://...",
    "emailAddress": "mrudula.kotkar@example.com",
    "profileImageUrl": "https://...",
    "summary": "Full-stack backend engineer..."
  },
  "message": "Profile retrieved successfully"
}
```

### Success Response (Skills Array)
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "skillName": "Java",
      "category": "BACKEND",
      "proficiencyLevel": "EXPERT",
      "yearsOfExperience": 3,
      "description": "Core Java with 3+ years..."
    },
    {
      "id": 2,
      "skillName": "Spring Boot",
      "category": "BACKEND",
      "proficiencyLevel": "ADVANCED",
      "yearsOfExperience": 3,
      "description": "Spring Boot 2 and 3..."
    }
  ],
  "message": "Skills retrieved successfully"
}
```

### Error Response
```json
{
  "success": false,
  "error": "RESOURCE_NOT_FOUND",
  "message": "Skill not found with id: '999'",
  "statusCode": 404,
  "timestamp": "2026-01-27T10:30:00"
}
```

---

## 💾 Database

### Development
- **Type**: H2 (in-memory)
- **URL**: http://localhost:8080/api/h2-console
- **User**: sa
- **Password**: (empty)

### Production (when you switch)
- **Type**: MySQL
- **Edit**: application.yml
- Replace H2 config with MySQL connection

---

## 🔍 Testing Checklist

- [ ] Can connect to http://localhost:8080/api
- [ ] GET /api/profile returns 1 profile
- [ ] GET /api/skills returns 6 skills
- [ ] GET /api/experience returns 2 experiences
- [ ] GET /api/experience/current returns 1 job
- [ ] GET /api/projects returns 2 projects
- [ ] GET /api/achievements returns 3 achievements
- [ ] GET /api/contact returns contact info
- [ ] POST /api/contact with valid form works
- [ ] Error handling works (try GET /api/skills/999)

---

## 📝 Next: Phase 3 - Frontend

Frontend will call these APIs and display data dynamically:
- Fetch profile on level 1
- Fetch skills on level 2
- Fetch experience on level 3
- Fetch projects on level 4
- Fetch achievements on level 5
- Contact form on level 6

All backend ready! Just waiting for your confirmation to start frontend.

---

**Phase 2**: ✅ Backend Complete
**Phase 3**: Frontend HTML & CSS (Ready to start)
**Phase 4**: Frontend JavaScript (After 3)
**Phase 5**: Integration & Testing
**Phase 6**: Deployment

**Next Command**: "Proceed with Phase 3: Frontend HTML & CSS"
