# Mrudula's Developer Portfolio Game

An interactive, level-based developer portfolio website built with **Java Spring Boot 3** and **Vanilla JavaScript**. Users experience a unique "developer journey" through 6 progressive levels, unlocking information in a game-like progression system.

## 📋 Tech Stack

- **Backend**: Java 17, Spring Boot 3, Maven
- **Frontend**: HTML5, CSS3, Vanilla JavaScript
- **Database**: MySQL (H2 for development)
- **Architecture**: MVC with REST APIs
- **Deployment**: AWS EC2 + Nginx + SSL

## 🎮 Features

- ✅ Level-based navigation (6 progressive levels)
- ✅ No traditional scrolling - click "Next Level" to progress
- ✅ Game-like animations and transitions
- ✅ Dark theme, modern UI design
- ✅ REST APIs for all portfolio sections
- ✅ Responsive design (Mobile, Tablet, Desktop)
- ✅ Production-ready codebase

## 📁 Project Structure

```
portfolio-app/
├── src/main/java/com/mrudula/portfolio/
│   ├── controller/          # REST API endpoints
│   ├── service/             # Business logic
│   ├── repository/          # Data access (JPA)
│   ├── model/               # Entity classes
│   ├── dto/                 # Data Transfer Objects
│   ├── exception/           # Exception handling
│   └── config/              # Configuration classes
│
├── src/main/resources/
│   ├── static/
│   │   ├── css/             # Stylesheets
│   │   ├── js/              # Frontend scripts
│   │   └── images/          # Media assets
│   ├── templates/           # HTML templates
│   └── application.yml      # Configuration
│
├── pom.xml                  # Maven dependencies
├── ARCHITECTURE.md          # Architecture documentation
└── README.md                # This file
```

## 🎯 Game Levels

1. **Level 0**: Landing Screen - "Start Journey"
2. **Level 1**: Profile Section - Name, role, location, resume
3. **Level 2**: Skills World - Java, Spring Boot, MySQL, AWS, etc.
4. **Level 3**: Experience Timeline - LearnQoch, Engineuspark
5. **Level 4**: Projects Arena - IoT EV System, Blockchain RTO System
6. **Level 5**: Achievements & Certifications
7. **Level 6**: Contact Screen - "Let's Connect"

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8.0+ (for production)

### Installation & Running

```bash
# Clone the repository
git clone <your-repo-url>
cd portfolio-app

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run

# Application will be available at http://localhost:8080
```

### Access Points
- **Frontend**: http://localhost:8080
- **API Base**: http://localhost:8080/api
- **H2 Console** (dev only): http://localhost:8080/api/h2-console

## 📡 API Documentation

### Profile API
```
GET /api/profile              - Get profile information
```

### Skills API
```
GET /api/skills               - Get all skills
```

### Experience API
```
GET /api/experience           - Get work experience timeline
```

### Projects API
```
GET /api/projects             - Get projects portfolio
```

### Achievements API
```
GET /api/achievements         - Get certifications & awards
```

### Contact API
```
POST /api/contact             - Submit contact form
```

Full API documentation available in `ARCHITECTURE.md`.

## 🎨 Frontend Structure

- **HTML**: 6-level layout structure (responsive, semantic)
- **CSS**: Dark theme, animations, responsive breakpoints
- **JavaScript**: State management, API client, level navigation

## 🔧 Configuration

Edit `src/main/resources/application.yml` to configure:
- Database connection (MySQL)
- Server port
- Logging levels
- CORS settings

### Development vs Production
```yaml
# Development (H2)
spring.datasource.url: jdbc:h2:mem:portfoliodb

# Production (MySQL)
spring.datasource.url: jdbc:mysql://localhost:3306/portfolio_db
spring.datasource.username: root
spring.datasource.password: your_password
```

## 🛡️ Security

- CORS configured for frontend origin
- Input validation on all endpoints
- Exception handling with meaningful error messages
- Environment-based configuration

## 📦 Building for Production

```bash
# Create production JAR
mvn clean package -P production

# The JAR will be in target/portfolio-app-1.0.0.jar
java -jar target/portfolio-app-1.0.0.jar
```

## 🌐 Deployment (AWS EC2)

See deployment guide in documentation.

## 📝 Development Guidelines

- Follow Java naming conventions
- Use DTOs for API responses
- Implement service layer for business logic
- Comment complex logic
- Use meaningful variable/method names

## 🤝 Contributing

This is a personal portfolio project. Fork and customize for your own use.

## 📄 License

Open source. Feel free to use and modify.

## 👨‍💻 Author

**Mrudula Kotkar**
- Role: Java Backend Engineer
- Experience: 3+ years
- Specialization: Spring Boot, Microservices, REST APIs

---

**Status**: 🚧 In Development - Follow the development roadmap in ARCHITECTURE.md
