package com.example.demo.EntityMapper;


import com.example.demo.dto.CourseDTO;
import com.example.demo.dto.ProfessorDTO;
import com.example.demo.dto.StudentDTO;
import com.example.demo.dto.StudentDetailsDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Professor;
import com.example.demo.entity.Student;
import com.example.demo.entity.StudentDetails;
import java.util.stream.Collectors;

public class EntityMapper {

    public static StudentDTO toStudentDTO(Student s) {
        if (s == null) return null;
        return StudentDTO.builder()
                .id(s.getId())
                .name(s.getName())
                .email(s.getEmail())
                .studentDetails(toStudentDetailsDTO(s.getStudentDetails()))
                .courseIds(s.getCourses() != null ?
                        s.getCourses().stream().map(Course::getId).collect(Collectors.toSet()) : null)
                .build();
    }

    public static StudentDetailsDTO toStudentDetailsDTO(StudentDetails d) {
        if (d == null) return null;
        return StudentDetailsDTO.builder()
                .address(d.getAddress())
                .phoneNumber(d.getPhoneNumber())
                .build();
    }

    public static ProfessorDTO toProfessorDTO(Professor p) {
        if (p == null) return null;
        return ProfessorDTO.builder()
                .id(p.getId())
                .name(p.getName())
                .email(p.getEmail())
                .courseIds(p.getCourses() != null ?
                        p.getCourses().stream().map(Course::getId).collect(Collectors.toSet()) : null)
                .build();
    }

    public static CourseDTO toCourseDTO(Course c) {
        if (c == null) return null;
        return CourseDTO.builder()
                .id(c.getId())
                .name(c.getName())
                .professorId(c.getProfessor() != null ? c.getProfessor().getId() : null)
                .studentIds(c.getStudents() != null ?
                        c.getStudents().stream().map(Student::getId).collect(Collectors.toSet()) : null)
                .build();
    }
}
