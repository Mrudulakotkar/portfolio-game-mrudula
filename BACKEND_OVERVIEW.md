# Backend Architecture Overview

## 🏗️ Complete Backend Structure

```
HTTP Request
    ↓
┌─────────────────────────────────────────────┐
│   REST Controller (@RestController)          │
│                                              │
│  - ProfileController                         │
│  - SkillController                           │
│  - ExperienceController                      │
│  - ProjectController                         │
│  - AchievementController                     │
│  - ContactController                         │
│                                              │
│  Responsibilities:                           │
│  ├─ Handle HTTP requests                     │
│  ├─ Validate input                           │
│  ├─ Call services                            │
│  └─ Return JSON responses                    │
└──────────────┬──────────────────────────────┘
               │ calls
               ↓
┌─────────────────────────────────────────────┐
│   Service Layer (@Service)                   │
│                                              │
│  - ProfileService                            │
│  - SkillService                              │
│  - ExperienceService                         │
│  - ProjectService                            │
│  - AchievementService                        │
│                                              │
│  Responsibilities:                           │
│  ├─ Business logic                           │
│  ├─ Data validation                          │
│  ├─ Call repositories                        │
│  ├─ Convert Entity ↔ DTO                     │
│  └─ Handle errors                            │
└──────────────┬──────────────────────────────┘
               │ uses
               ↓
┌─────────────────────────────────────────────┐
│   Repository Layer (@Repository)             │
│                                              │
│  - ProfileRepository extends JpaRepository   │
│  - SkillRepository extends JpaRepository     │
│  - ExperienceRepository extends JpaRepository│
│  - ProjectRepository extends JpaRepository   │
│  - AchievementRepository extends JpaRepository
│                                              │
│  Responsibilities:                           │
│  ├─ Database queries                         │
│  ├─ CRUD operations                          │
│  ├─ Custom query methods                     │
│  └─ Return entities                          │
└──────────────┬──────────────────────────────┘
               │ queries
               ↓
┌─────────────────────────────────────────────┐
│   JPA Entity Models (@Entity)                │
│                                              │
│  - Profile                                   │
│  - Skill                                     │
│  - Experience                                │
│  - Project                                   │
│  - Achievement                               │
│                                              │
│  Responsibilities:                           │
│  ├─ Map to database tables                   │
│  ├─ Define relationships                     │
│  ├─ Specify field constraints                │
│  └─ Hold business data                       │
└──────────────┬──────────────────────────────┘
               │ mapped to
               ↓
┌─────────────────────────────────────────────┐
│   Database (H2 / MySQL)                      │
│                                              │
│  Tables:                                     │
│  ├─ profile_info                             │
│  ├─ skills                                   │
│  ├─ experience                               │
│  ├─ projects                                 │
│  └─ achievements                             │
└─────────────────────────────────────────────┘

    ↑                                    ↓
    └──── Exception ←── GlobalExceptionHandler
          Handling        (@ControllerAdvice)
```

---

## 📊 Data Flow Example

### GET /api/profile

```
1. HTTP Request
   GET http://localhost:8080/api/profile
        ↓
2. ProfileController.getAllProfiles()
   - Receives request
        ↓
3. Calls profileService.getAllProfiles()
        ↓
4. ProfileService.getAllProfiles()
   - Calls profileRepository.findAll()
        ↓
5. ProfileRepository.findAll()
   - Executes: SELECT * FROM profile_info
        ↓
6. Database returns Profile entities
        ↓
7. ProfileService converts Profile → ProfileDTO
        ↓
8. Controller wraps DTOs in response:
   {
     "success": true,
     "data": [ProfileDTO],
     "message": "..."
   }
        ↓
9. HTTP Response 200 OK
   JSON body with profile data
        ↓
10. Frontend receives and displays on Level 1
```

---

## 🔄 Request/Response Cycle

### Creating a Skill

```
POST /api/skills
Header: Content-Type: application/json
Body: {
  "skillName": "Docker",
  "category": "TOOLS",
  "proficiencyLevel": "ADVANCED",
  "yearsOfExperience": 2
}

        ↓

SkillController.createSkill(SkillDTO)
        ↓
SkillService.createSkill(SkillDTO)
  - Validate input
  - Convert SkillDTO → Skill entity
        ↓
skillRepository.save(skill)
        ↓
Database INSERT into skills table
        ↓
Hibernate returns saved Skill with ID=7
        ↓
SkillService converts Skill → SkillDTO
        ↓
SkillController wraps in response:
{
  "success": true,
  "data": {
    "id": 7,
    "skillName": "Docker",
    "category": "TOOLS",
    "proficiencyLevel": "ADVANCED",
    "yearsOfExperience": 2,
    "description": null
  },
  "message": "Skill created successfully"
}
        ↓
HTTP 201 CREATED
```

---

## 🎯 API Response Codes

| Code | Meaning | When Used |
|------|---------|-----------|
| 200 | OK | GET, PUT successful |
| 201 | CREATED | POST successful |
| 400 | Bad Request | Invalid input |
| 404 | Not Found | Resource not found |
| 500 | Server Error | Unexpected error |

---

## 🛡️ Exception Handling

```
┌──────────────────────────────┐
│   Any Exception Thrown        │
└────────────┬─────────────────┘
             │
             ↓
┌──────────────────────────────────────────┐
│   GlobalExceptionHandler                  │
│   @ControllerAdvice                       │
└─────┬────────────────┬────────────────────┘
      │                │
      ↓                ↓
ResourceNotFoundException  IllegalArgumentException
  → 404 Response          → 400 Response

All handled centrally!
```

---

## 💾 Entity Relationships

```
Profile (1)
  ├─ 1 to N Skills
  ├─ 1 to N Experience
  ├─ 1 to N Projects
  └─ 1 to N Achievements

(Currently one Profile, but structure allows multiple)
```

---

## 📦 Dependencies Used

From pom.xml:
- **spring-boot-starter-web** - REST API support
- **spring-boot-starter-data-jpa** - ORM/database
- **mysql-connector-java** - MySQL driver
- **h2** - H2 database (development)
- **lombok** - Code generation
- **spring-boot-starter-test** - Testing

---

## 🔌 API Integration Points

### For Frontend to Call

1. **On Level 1 Load**
   ```javascript
   fetch('/api/profile/primary')
   ```

2. **On Level 2 Load**
   ```javascript
   fetch('/api/skills')
   ```

3. **On Level 3 Load**
   ```javascript
   fetch('/api/experience')
   ```

4. **On Level 4 Load**
   ```javascript
   fetch('/api/projects')
   ```

5. **On Level 5 Load**
   ```javascript
   fetch('/api/achievements')
   ```

6. **On Level 6 Submit**
   ```javascript
   fetch('/api/contact', {
     method: 'POST',
     body: JSON.stringify(formData)
   })
   ```

---

## ✨ Code Quality

### Naming Conventions
- Controllers: `{Entity}Controller`
- Services: `{Entity}Service`
- Repositories: `{Entity}Repository`
- DTOs: `{Entity}DTO`
- Exceptions: `{Type}Exception`

### Annotations Used
```
@SpringBootApplication    - Application entry point
@RestController           - REST endpoint
@Service                  - Business logic
@Repository               - Data access
@Configuration            - Configuration class
@Entity, @Table           - Database mapping
@Id, @GeneratedValue      - Primary key
@Column                   - Column definition
@Autowired                - Dependency injection
@GetMapping, @PostMapping - HTTP methods
@PathVariable, @RequestBody - Request binding
@ControllerAdvice         - Global exception handler
@Data                     - Lombok: getters/setters/equals/toString
@NoArgsConstructor        - Lombok: no-arg constructor
@AllArgsConstructor       - Lombok: all-arg constructor
```

### Best Practices Followed
✅ Single Responsibility Principle
✅ Dependency Injection
✅ DTO Pattern
✅ Service Abstraction
✅ Global Exception Handling
✅ Consistent Response Format
✅ Proper HTTP Methods
✅ Meaningful Error Messages
✅ Code Comments
✅ Clean Code Structure

---

## 🚀 Ready for Frontend

All backend APIs are ready. Frontend will:
1. Call `/api/profile` when level 1 loads
2. Call `/api/skills` when level 2 loads
3. Call `/api/experience` when level 3 loads
4. Call `/api/projects` when level 4 loads
5. Call `/api/achievements` when level 5 loads
6. Call `/api/contact` when level 6 form submitted

Data will flow seamlessly from backend to frontend!

---

**Backend Status**: ✅ COMPLETE
**29 Java Classes**: Ready
**35+ API Endpoints**: Ready
**Sample Data**: Initialized
**Error Handling**: Centralized
**Response Format**: Consistent

Ready for Phase 3: Frontend!
