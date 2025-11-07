package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.EntityMapper.EntityMapper;
import com.example.demo.dto.StudentDTO;
import com.example.demo.dto.StudentDetailsDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Student;
import com.example.demo.entity.StudentDetails;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.ResponseMessage;
import com.example.demo.repo.CourseRepository;
import com.example.demo.repo.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public StudentService(StudentRepository studentRepo, CourseRepository courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    public StudentDTO addStudent(StudentDTO dto) {
        Student s = Student.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .build();
        return EntityMapper.toStudentDTO(studentRepo.save(s));
    }

    public StudentDTO getStudent(Integer id) {
        Student s = studentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
        return EntityMapper.toStudentDTO(s);
    }

    public StudentDTO updateStudent(Integer id, StudentDTO dto) {
        Student s = studentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        return EntityMapper.toStudentDTO(studentRepo.save(s));
    }

    public StudentDTO assignDetails(Integer id, StudentDetailsDTO detailsDTO) {
        Student s = studentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));

        StudentDetails details = StudentDetails.builder()
                .address(detailsDTO.getAddress())
                .phoneNumber(detailsDTO.getPhoneNumber())
                .student(s)
                .build();

        s.setStudentDetails(details);
        return EntityMapper.toStudentDTO(studentRepo.save(s));
    }

    public StudentDTO enrollInCourse(Integer studentId, Integer courseId) {
        Student s = studentRepo.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + studentId));
        Course c = courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + courseId));

        s.enrollCourse(c);
        return EntityMapper.toStudentDTO(studentRepo.save(s));
    }

    public ResponseMessage deleteStudent(Integer id) {
        if (!studentRepo.existsById(id))
            throw new ResourceNotFoundException("Student not found with id " + id);
        studentRepo.deleteById(id);
        return new ResponseMessage("Student deleted successfully");
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }
}
