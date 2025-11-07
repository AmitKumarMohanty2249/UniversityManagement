package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.EntityMapper.EntityMapper;
import com.example.demo.dto.ProfessorDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Professor;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.ResponseMessage;
import com.example.demo.repo.CourseRepository;
import com.example.demo.repo.ProfessorRepository;

import java.util.Set;
import java.util.HashSet;
import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepo;
    private final CourseRepository courseRepo;

    public ProfessorService(ProfessorRepository professorRepo, CourseRepository courseRepo) {
        this.professorRepo = professorRepo;
        this.courseRepo = courseRepo;
    }

    public ProfessorDTO addProfessor(ProfessorDTO dto) {
        Professor p = Professor.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .build();
        return EntityMapper.toProfessorDTO(professorRepo.save(p));
    }

    public ProfessorDTO getProfessor(Integer id) {
        Professor p = professorRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found with id " + id));
        return EntityMapper.toProfessorDTO(p);
    }

    public ProfessorDTO updateProfessor(Integer id, ProfessorDTO dto) {
        Professor p = professorRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found with id " + id));
        p.setName(dto.getName());
        p.setEmail(dto.getEmail());
        return EntityMapper.toProfessorDTO(professorRepo.save(p));
    }

    public ResponseMessage deleteProfessor(Integer id) {
        if (!professorRepo.existsById(id))
            throw new ResourceNotFoundException("Professor not found with id " + id);
        professorRepo.deleteById(id);
        return new ResponseMessage("Professor deleted successfully");
    }

    public ProfessorDTO assignCourses(Integer professorId, Set<Integer> courseIds) {
        Professor p = professorRepo.findById(professorId)
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found with id " + professorId));

        Set<Course> courses = new HashSet<>();
        for (Integer courseId : courseIds) {
            Course c = courseRepo.findById(courseId)
                    .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + courseId));
            c.setProfessor(p);
            courses.add(c);
        }
        p.setCourses(courses);
        professorRepo.save(p);
        return EntityMapper.toProfessorDTO(p);
    }

    public List<Professor> getAllProfessors() {
        return professorRepo.findAll();
    }
    
}
