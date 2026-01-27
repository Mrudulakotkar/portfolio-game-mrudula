# Git Commit Strategy & Best Practices

## Commit Message Format

Each commit should follow this format:

```
<type>(<scope>): <subject>

<body>

<footer>
```

### Type
- **feat**: A new feature
- **fix**: A bug fix
- **docs**: Documentation changes
- **style**: Code style changes (formatting, missing semicolons, etc.)
- **refactor**: Code refactoring without feature changes
- **test**: Adding or updating tests
- **chore**: Build process, dependencies, etc.
- **setup**: Project setup and configuration

### Scope
The scope specifies which module/component is affected:
- `backend`, `frontend`, `db`, `config`, `api`, `ui`, etc.

### Subject
- Use imperative mood ("add" not "added" or "adds")
- Don't capitalize first letter
- No period at the end
- Max 50 characters

---

## Development Commits

### Phase 1: Architecture & Setup ✅
```bash
git add .
git commit -m "setup: initialize maven spring boot 3 project structure with pom.xml and application.yml"
git commit -m "docs: add comprehensive architecture design documentation"
git commit -m "docs: add project README and getting started guide"
```

### Phase 2: Backend Models & DTOs (Upcoming)
```bash
git commit -m "feat(backend): add JPA entity models for Profile, Skill, Experience, Project, Achievement"
git commit -m "feat(backend): add DTOs for API responses"
git commit -m "feat(backend): add repositories with JPA interfaces"
```

### Phase 3: Backend Services (Upcoming)
```bash
git commit -m "feat(backend): add service layer for all portfolio sections"
git commit -m "feat(backend): add global exception handler and custom exceptions"
git commit -m "feat(backend): add CORS configuration"
```

### Phase 4: Backend Controllers (Upcoming)
```bash
git commit -m "feat(api): add profile controller with REST endpoints"
git commit -m "feat(api): add skills controller with REST endpoints"
git commit -m "feat(api): add experience controller with REST endpoints"
git commit -m "feat(api): add projects controller with REST endpoints"
git commit -m "feat(api): add achievements controller with REST endpoints"
git commit -m "feat(api): add contact controller with form submission"
```

### Phase 5: Frontend HTML & CSS (Upcoming)
```bash
git commit -m "feat(frontend): add HTML structure for all 6 game levels"
git commit -m "feat(frontend): add CSS dark theme styling and responsive design"
git commit -m "feat(frontend): add animations CSS for level transitions"
```

### Phase 6: Frontend JavaScript (Upcoming)
```bash
git commit -m "feat(frontend): add game state management (gameState.js)"
git commit -m "feat(frontend): add API client module (api.js)"
git commit -m "feat(frontend): add animation utilities (animations.js)"
git commit -m "feat(frontend): add main app logic and level navigation (app.js)"
```

### Phase 7: Integration Testing (Upcoming)
```bash
git commit -m "test: add integration tests for API endpoints"
git commit -m "test: add frontend unit tests"
```

### Phase 8: Deployment (Upcoming)
```bash
git commit -m "chore: add AWS deployment configuration"
git commit -m "chore: add Nginx reverse proxy configuration"
git commit -m "docs: add deployment guide for EC2"
```

---

## Git Workflow

### During Development
```bash
# 1. Create feature branch
git checkout -b feature/component-name

# 2. Make changes
# Edit files...

# 3. Check status
git status

# 4. Stage changes
git add .

# 5. Commit with message
git commit -m "type(scope): description"

# 6. Push to remote
git push origin feature/component-name

# 7. Create Pull Request (review before merge)
# 8. Merge to main after approval
git checkout main
git merge feature/component-name
git push origin main
```

### Useful Commands
```bash
# View commit history
git log --oneline

# View detailed commit
git show <commit-hash>

# Revert a commit
git revert <commit-hash>

# Amend last commit
git commit --amend

# Unstage changes
git restore --staged <file>

# View diff
git diff
```

---

## Best Practices

1. **Commit Early, Commit Often** - Small, atomic commits are easier to review and revert
2. **Write Clear Messages** - Future you will thank present you
3. **One Feature Per Commit** - Don't mix feature changes with bug fixes
4. **Test Before Committing** - Ensure code runs without errors
5. **Pull Before Push** - Sync with remote to avoid conflicts
6. **Review Your Changes** - `git diff` before committing
7. **Use Meaningful Branch Names**:
   - `feature/component-name`
   - `fix/bug-description`
   - `docs/update-readme`

---

## Example Flow for Phase 2

```bash
# Start feature branch
git checkout -b feature/backend-models

# Create model classes
# Edit src/main/java/com/mrudula/portfolio/model/Profile.java
# Edit src/main/java/com/mrudula/portfolio/model/Skill.java
# ... more models

# Commit models
git add src/main/java/com/mrudula/portfolio/model/
git commit -m "feat(backend): add JPA entity models for Profile, Skill, Experience, Project, Achievement"

# Create DTOs
# Edit src/main/java/com/mrudula/portfolio/dto/ProfileDTO.java
# ... more DTOs

# Commit DTOs
git add src/main/java/com/mrudula/portfolio/dto/
git commit -m "feat(backend): add DTOs for API responses"

# Create repositories
# Edit src/main/java/com/mrudula/portfolio/repository/...

git add src/main/java/com/mrudula/portfolio/repository/
git commit -m "feat(backend): add repositories with JPA interfaces"

# Push branch
git push origin feature/backend-models

# Create PR, get review, merge to main
```

---

## Remember
- Each commit should be **self-contained** and represent a logical unit of work
- Your commit history should tell the story of your development
- Clean commit history helps with debugging, reviews, and understanding code evolution
