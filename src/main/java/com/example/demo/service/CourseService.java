package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.EntityMapper.EntityMapper;
import com.example.demo.dto.CourseDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Professor;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.ResponseMessage;
import com.example.demo.repo.CourseRepository;
import com.example.demo.repo.ProfessorRepository;

@Service
public class CourseService {

    private final CourseRepository courseRepo;
    private final ProfessorRepository professorRepo;

    public CourseService(CourseRepository courseRepo, ProfessorRepository professorRepo) {
        this.courseRepo = courseRepo;
        this.professorRepo = professorRepo;
    }

    public CourseDTO addCourse(CourseDTO dto) {
        Course c = Course.builder()
                .name(dto.getName())
                .build();
        return EntityMapper.toCourseDTO(courseRepo.save(c));
    }

    public CourseDTO getCourse(Integer id) {
        Course c = courseRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + id));
        return EntityMapper.toCourseDTO(c);
    }

    public CourseDTO updateCourse(Integer id, CourseDTO dto) {
        Course c = courseRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + id));
        c.setName(dto.getName());
        return EntityMapper.toCourseDTO(courseRepo.save(c));
    }

    public ResponseMessage deleteCourse(Integer id) {
        if (!courseRepo.existsById(id))
            throw new ResourceNotFoundException("Course not found with id " + id);
        courseRepo.deleteById(id);
        return new ResponseMessage("Course deleted successfully");
    }

    public CourseDTO assignProfessor(Integer courseId, Integer professorId) {
        Course c = courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + courseId));
        Professor p = professorRepo.findById(professorId)
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found with id " + professorId));
        c.setProfessor(p);
        return EntityMapper.toCourseDTO(courseRepo.save(c));
    }

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }
}

