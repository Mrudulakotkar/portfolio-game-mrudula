package com.mrudula.portfolio;

import com.mrudula.portfolio.model.*;
import com.mrudula.portfolio.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;

/**
 * Sample Data Initializer.
 * Initializes the database with sample portfolio data on application startup.
 * This is useful for development and testing.
 */
@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeData(
            ProfileRepository profileRepository,
            SkillRepository skillRepository,
            ExperienceRepository experienceRepository,
            ProjectRepository projectRepository,
            AchievementRepository achievementRepository) {

        return args -> {
            // Initialize profile data
            if (profileRepository.count() == 0) {
                Profile profile = new Profile();
                profile.setFullName("Mrudula Kotkar");
                profile.setRole("Java Backend Engineer");
                profile.setLocation("Pune, India");
                profile.setBio("Passionate about building scalable backend systems with Java and Spring Boot. 3+ years of experience in REST API development and microservices architecture.");
                profile.setResumeUrl("/Mrudula_Kotkar_Java Developer.pdf");
                profile.setLinkedinUrl("https://linkedin.com/in/mrudula-kotkar");
                profile.setGithubUrl("https://github.com/Mrudulakotkar");
                profile.setEmailAddress("mrudulakotkar@gmail.com");
                profile.setProfileImageUrl("/images/Image.jpeg");
                profile.setSummary("Full-stack backend engineer with expertise in Spring Boot, microservices, and cloud deployment on AWS.");
                profileRepository.save(profile);
            }

            // Initialize skills data
            if (skillRepository.count() == 0) {
                Skill java = new Skill(null, "Java", "BACKEND", "EXPERT", 3, "Core Java with 3+ years of experience");
                Skill springBoot = new Skill(null, "Spring Boot", "BACKEND", "ADVANCED", 3, "Spring Boot 2 and 3 with REST APIs");
                Skill mysql = new Skill(null, "MySQL", "DATABASE", "ADVANCED", 2, "Database design and optimization");
                Skill microservices = new Skill(null, "Microservices", "BACKEND", "ADVANCED", 2, "Microservices architecture patterns");
                Skill aws = new Skill(null, "AWS EC2", "CLOUD", "INTERMEDIATE", 2, "AWS EC2 and deployment");
                Skill restApi = new Skill(null, "REST APIs", "BACKEND", "EXPERT", 3, "Design and implementation of RESTful APIs");
                Skill html = new Skill(null, "HTML", "FRONTEND", "ADVANCED", 3, "Semantic HTML5 markup and structure");
                Skill css = new Skill(null, "CSS", "FRONTEND", "ADVANCED", 3, "CSS3 styling, animations, and responsive design");

                skillRepository.save(java);
                skillRepository.save(springBoot);
                skillRepository.save(mysql);
                skillRepository.save(microservices);
                skillRepository.save(aws);
                skillRepository.save(restApi);
                skillRepository.save(html);
                skillRepository.save(css);
            }

            // Initialize experience data
            if (experienceRepository.count() == 0) {
                Experience learnQoch = new Experience();
                learnQoch.setCompanyName("LearnQoch");
                learnQoch.setPosition("Associate Backend Engineer");
                learnQoch.setStartDate(LocalDate.of(2023, 8, 1));
                learnQoch.setEndDate(null);
                learnQoch.setIsCurrentJob(true);
                learnQoch.setDescription("Developing RESTful APIs and microservices using Spring Boot. Responsible for database design and optimization. Collaborating with frontend team on API contracts.");
                learnQoch.setTechnologies("Java, Spring Boot, MySQL, REST APIs, Microservices, AWS EC2");
                learnQoch.setLocation("Pune");

                Experience engineuspark = new Experience();
                engineuspark.setCompanyName("Engineuspark");
                engineuspark.setPosition("Java Intern");
                engineuspark.setStartDate(LocalDate.of(2021, 6, 1));
                engineuspark.setEndDate(LocalDate.of(2022, 5, 31));
                engineuspark.setIsCurrentJob(false);
                engineuspark.setDescription("Developed backend services for IoT projects. Worked on REST API development and database integration.");
                engineuspark.setTechnologies("Java, Spring, MySQL, REST APIs");
                engineuspark.setLocation("Pune");

                experienceRepository.save(learnQoch);
                experienceRepository.save(engineuspark);
            }

            // Initialize projects data
            if (projectRepository.count() == 0) {
                Project iotProject = new Project();
                iotProject.setProjectName("IoT EV Wireless Charging System");
                iotProject.setDescription("A complete backend system for managing electric vehicle wireless charging stations. Developed REST APIs for station management, user authentication, and payment processing.");
                iotProject.setTechnologies("Java, Spring Boot, MySQL, REST APIs, AWS EC2, Nginx");
                iotProject.setStartDate(LocalDate.of(2022, 1, 1));
                iotProject.setEndDate(null);
                iotProject.setGithubUrl("https://github.com/Mrudulakotkar/iot-ev-charging");
                iotProject.setDemoUrl("https://example.com/iot-demo");
                iotProject.setImageUrl("https://via.placeholder.com/300x200");
                iotProject.setKeyAchievements("Built scalable REST APIs; Implemented database indexing for 10k+ concurrent users; Deployed on AWS EC2");
                iotProject.setPriority(1);

                Project blockchainProject = new Project();
                blockchainProject.setProjectName("Blockchain-based RTO Fine Collection System");
                blockchainProject.setDescription("A decentralized system for managing RTO traffic fines using blockchain. Developed the backend API for fine management, verification, and status tracking.");
                blockchainProject.setTechnologies("Java, Spring Boot, Blockchain, REST APIs, MySQL");
                blockchainProject.setStartDate(LocalDate.of(2021, 6, 1));
                blockchainProject.setEndDate(LocalDate.of(2022, 3, 31));
                blockchainProject.setGithubUrl("https://github.com/Mrudulakotkar/blockchain-rto-system");
                blockchainProject.setDemoUrl("https://example.com/blockchain-demo");
                blockchainProject.setImageUrl("https://via.placeholder.com/300x200");
                blockchainProject.setKeyAchievements("Integrated blockchain APIs; Built REST endpoints for fine tracking; 99.5% uptime in testing");
                blockchainProject.setPriority(2);

                projectRepository.save(iotProject);
                projectRepository.save(blockchainProject);
            }

            // Initialize achievements data
            if (achievementRepository.count() == 0) {
                Achievement cybersecCert = new Achievement();
                cybersecCert.setTitle("Cybersecurity Fundamentals Certified");
                cybersecCert.setIssuer("Cybersecurity Institute");
                cybersecCert.setIssueDate(LocalDate.of(2023, 6, 20));
                cybersecCert.setCredentialUrl("https://example.com/cert/cybersecurity");
                cybersecCert.setDescription("Comprehensive cybersecurity principles, threat detection, and defense strategies");
                cybersecCert.setType("CERTIFICATION");
                cybersecCert.setPriority(1);

                Achievement springCert = new Achievement();
                springCert.setTitle("Spring Boot Certified Developer");
                springCert.setIssuer("Spring Academy");
                springCert.setIssueDate(LocalDate.of(2022, 3, 20));
                springCert.setCredentialUrl("https://example.com/cert/spring");
                springCert.setDescription("Advanced Spring Boot and microservices development");
                springCert.setType("CERTIFICATION");
                springCert.setPriority(2);

                Achievement devAward = new Achievement();
                devAward.setTitle("Developer of the Month");
                devAward.setIssuer("LearnQoch");
                devAward.setIssueDate(LocalDate.of(2023, 6, 1));
                devAward.setCredentialUrl(null);
                devAward.setDescription("Recognized for outstanding performance in API development and code quality");
                devAward.setType("AWARD");
                devAward.setPriority(3);

                achievementRepository.save(cybersecCert);
                achievementRepository.save(springCert);
                achievementRepository.save(devAward);
            }

            // Always ensure profile image/email are set for any existing profiles
            if (profileRepository.count() > 0) {
                profileRepository.findAll().forEach(p -> {
                    if (p.getEmailAddress() == null || p.getEmailAddress().contains("@example.com")) {
                        p.setEmailAddress("mrudulakotkar@gmail.com");
                    }
                    if (p.getProfileImageUrl() == null || p.getProfileImageUrl().contains("placeholder") || !p.getProfileImageUrl().startsWith("/images/") || "/images/profile.jpg".equals(p.getProfileImageUrl())) {
                        p.setProfileImageUrl("/images/Image.jpeg");
                    }
                    profileRepository.save(p);
                });
            }
        };
    }
}