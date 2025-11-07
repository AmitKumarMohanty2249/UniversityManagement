package com.example.demo.repo;


import com.example.demo.entity.*;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final ProfessorRepository professorRepository;
    private final CourseRepository courseRepository;

    public DataLoader(StudentRepository studentRepository,
                      ProfessorRepository professorRepository,
                      CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.professorRepository = professorRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (studentRepository.count() == 0) {
            studentRepository.save(new Student(null, "Amit Kumar", "amit@example.com", null, null));
            studentRepository.save(new Student(null, "Priya Sharma", "priya@example.com", null, null));
        }

        if (professorRepository.count() == 0) {
            professorRepository.save(new Professor(null, "Dr. Verma", "verma@example.com", null));
            professorRepository.save(new Professor(null, "Dr. Sahu", "sahu@example.com", null));
        }

        if (courseRepository.count() == 0) {
            courseRepository.save(new Course(null, "Spring Boot Basics", null, null));
            courseRepository.save(new Course(null, "Database Management", null, null));
        }

        System.out.println(" Sample data loaded successfully!");
    }
}
