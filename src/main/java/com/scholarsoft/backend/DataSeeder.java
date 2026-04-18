package com.scholarsoft.backend;

import com.scholarsoft.backend.model.*;
import com.scholarsoft.backend.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class DataSeeder implements CommandLineRunner {

    private final DepartmentRepository departmentRepository;
    private final StudentRepository studentRepository;
    private final ProfessorRepository professorRepository;
    private final CourseRepository courseRepository;
    private final EventRepository eventRepository;
    private final LibraryAssetRepository libraryAssetRepository;
    private final UserRepository userRepository;
    private final GradeRepository gradeRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final NotificationRepository notificationRepository;
    private final ActivityLogRepository activityLogRepository;
    private final TenantRepository tenantRepository;

    private static final UUID tenantId = UUID.fromString("00000000-0000-0000-0000-000000000001");

    public DataSeeder(DepartmentRepository departmentRepository,
                      StudentRepository studentRepository,
                      ProfessorRepository professorRepository,
                      CourseRepository courseRepository,
                      EventRepository eventRepository,
                      LibraryAssetRepository libraryAssetRepository,
                      UserRepository userRepository,
                      GradeRepository gradeRepository,
                      EnrollmentRepository enrollmentRepository,
                      NotificationRepository notificationRepository,
                      ActivityLogRepository activityLogRepository,
                      TenantRepository tenantRepository) {
        this.departmentRepository = departmentRepository;
        this.studentRepository = studentRepository;
        this.professorRepository = professorRepository;
        this.courseRepository = courseRepository;
        this.eventRepository = eventRepository;
        this.libraryAssetRepository = libraryAssetRepository;
        this.userRepository = userRepository;
        this.gradeRepository = gradeRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.notificationRepository = notificationRepository;
        this.activityLogRepository = activityLogRepository;
        this.tenantRepository = tenantRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (tenantRepository.count() > 0) {
            System.out.println("Database already seeded, skipping...");
            return;
        }

        System.out.println("Seeding database 2.0...");

        // === TENANT ===
        Tenant school = Tenant.builder()
                .name("ScholarSoft High")
                .subdomain("demo")
                .isActive(true)
                .build();
        school = tenantRepository.save(school);
        UUID tenantId = school.getId();

        // === DEPARTMENTS ===
        Department cs = Department.builder()
                .tenantId(tenantId)
                .name("Computer Science")
                .code("CS")
                .establishedYear(1985)
                .description("Cutting-edge computing education.")
                .headName("Dr. Sarah Smith")
                .headEmail("sarah.smith@scholarsoft.edu")
                .officeLocation("Science Building, Floor 3")
                .build();
        departmentRepository.save(cs);

        Department math = Department.builder()
                .tenantId(tenantId)
                .name("Mathematics")
                .code("MATH")
                .establishedYear(1970)
                .description("Pure and applied mathematics.")
                .headName("Prof. Michael Chen")
                .headEmail("michael.chen@scholarsoft.edu")
                .officeLocation("Mathematics Hall, Floor 2")
                .build();
        departmentRepository.save(math);

        // === PROFESSORS ===
        Professor profSmith = Professor.builder()
                .tenantId(tenantId)
                .employeeId("EMP001")
                .title("Dr.")
                .firstName("Sarah")
                .lastName("Smith")
                .email("sarah.smith@scholarsoft.edu")
                .position("Professor")
                .joiningDate(LocalDate.of(2018, 8, 15))
                .highestDegree("Ph.D. in Computer Science")
                .specialization("Artificial Intelligence")
                .department(cs)
                .build();
        professorRepository.save(profSmith);

        Professor profChen = Professor.builder()
                .tenantId(tenantId)
                .employeeId("EMP002")
                .title("Prof.")
                .firstName("Michael")
                .lastName("Chen")
                .email("michael.chen@scholarsoft.edu")
                .position("Associate Professor")
                .department(math)
                .build();
        professorRepository.save(profChen);

        // === STUDENTS ===
        Student s1 = Student.builder()
                .tenantId(tenantId)
                .studentId("STU001")
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@scholarsoft.edu")
                .username("johndoe")
                .status("Active")
                .department(cs)
                .build();
        studentRepository.save(s1);

        Student s2 = Student.builder()
                .tenantId(tenantId)
                .studentId("STU002")
                .firstName("Alice")
                .lastName("Johnson")
                .email("alice.j@scholarsoft.edu")
                .username("alicej")
                .status("Active")
                .department(cs)
                .build();
        studentRepository.save(s2);

        // === COURSES ===
        Course course1 = Course.builder()
                .tenantId(tenantId)
                .courseCode("CS101")
                .title("Programming Fundamentals")
                .credits(4)
                .semester("Fall 2025")
                .status("Active")
                .departmentEntity(cs)
                .professorEntity(profSmith)
                .build();
        courseRepository.save(course1);

        // === USERS ===
        userRepository.save(User.builder()
                .tenantId(tenantId)
                .email("admin@scholarsoft.edu")
                .username("admin")
                .passwordHash("$2a$10$dummyhash1")
                .role(User.UserRole.ADMIN)
                .firstName("System")
                .lastName("Admin")
                .isActive(true)
                .build());

        // === GRADES ===
        gradeRepository.save(Grade.builder()
                .tenantId(tenantId)
                .studentId(s1.getId())
                .courseCode("CS101")
                .courseName("Programming Fundamentals")
                .grade("A")
                .gradePoints(4.0)
                .build());

        // === ACTIVITY LOGS ===
        activityLogRepository.save(ActivityLog.builder()
                .tenantId(tenantId)
                .title("System Seeded")
                .description("ScholarSoft 2.0 database successfully initialized.")
                .activityType("SYSTEM")
                .userName("System")
                .userRole("SYSTEM")
                .build());

        System.out.println("Database 2.0 seeded successfully!");
    }
}
