package com.resumeiq.config;

import com.resumeiq.entity.JobRole;
import com.resumeiq.entity.RoleKeyword;
import com.resumeiq.enums.KeywordType;
import com.resumeiq.repository.JobRoleRepository;
import com.resumeiq.repository.RoleKeywordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final JobRoleRepository jobRoleRepository;
    private final RoleKeywordRepository roleKeywordRepository;

    @Override
    public void run(String... args) {
        if (jobRoleRepository.count() == 0) {
            log.info("Seeding default job roles...");
            seedJobRoles();
        } else {
            log.info("Job roles already exist, skipping seeding.");
        }
    }

    private void seedJobRoles() {
        // 1. Full Stack Developer
        JobRole fullStack = createRole("Full Stack Developer", "full-stack-developer", 
            "Proficient in both frontend and backend technologies.", "Software Development", "layout");
        seedKeywords(fullStack, Arrays.asList(
            keyword("Java", "Programming Language", 5),
            keyword("Spring Boot", "Framework", 5),
            keyword("React", "Frontend", 4),
            keyword("MongoDB", "Database", 3),
            keyword("Docker", "DevOps", 3),
            keyword("REST API", "Architecture", 4)
        ));

        // 2. Backend Developer
        JobRole backend = createRole("Backend Developer", "backend-developer", 
            "Specialized in server-side logic and database management.", "Software Development", "server");
        seedKeywords(backend, Arrays.asList(
            keyword("Java", "Programming Language", 5),
            keyword("Spring Boot", "Framework", 5),
            keyword("PostgreSQL", "Database", 4),
            keyword("Microservices", "Architecture", 4),
            keyword("JUnit", "Testing", 3),
            keyword("Redis", "Caching", 2)
        ));

        // 3. Frontend Developer
        JobRole frontend = createRole("Frontend Developer", "frontend-developer", 
            "Expert in building responsive and interactive user interfaces.", "Software Development", "code");
        seedKeywords(frontend, Arrays.asList(
            keyword("JavaScript", "Programming Language", 5),
            keyword("React", "Framework", 5),
            keyword("TypeScript", "Language", 4),
            keyword("CSS3", "Styling", 4),
            keyword("Redux", "State Management", 3),
            keyword("Next.js", "Framework", 3)
        ));

        // 4. DevOps Engineer
        JobRole devops = createRole("DevOps Engineer", "devops-engineer", 
            "Focused on automation, CI/CD, and infrastructure management.", "DevOps", "settings");
        seedKeywords(devops, Arrays.asList(
            keyword("Kubernetes", "Orchestration", 5),
            keyword("Docker", "Containerization", 5),
            keyword("Jenkins", "CI/CD", 4),
            keyword("AWS", "Cloud", 4),
            keyword("Terraform", "IaC", 4),
            keyword("Python", "Scripting", 3)
        ));

        log.info("Seeding completed successfully.");
    }

    private JobRole createRole(String name, String slug, String desc, String category, String icon) {
        JobRole role = JobRole.builder()
            .name(name)
            .slug(slug)
            .description(desc)
            .category(category)
            .iconName(icon)
            .experienceLevel("All")
            .minExperienceYears(0)
            .maxExperienceYears(15)
            .isActive(true)
            .build();
        return jobRoleRepository.save(role);
    }

    private void seedKeywords(JobRole role, List<RoleKeyword> keywords) {
        for (RoleKeyword k : keywords) {
            k.setJobRole(role);
        }
        List<RoleKeyword> savedKeywords = roleKeywordRepository.saveAll(keywords);
        role.setKeywords(savedKeywords);
        jobRoleRepository.save(role);
    }

    private RoleKeyword keyword(String word, String category, int weight) {
        return RoleKeyword.builder()
            .keyword(word)
            .category(category)
            .weight(weight)
            .type(KeywordType.REQUIRED)
            .build();
    }
}
