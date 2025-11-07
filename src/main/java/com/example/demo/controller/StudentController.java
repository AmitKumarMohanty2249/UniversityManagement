package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.StudentDTO;
import com.example.demo.dto.StudentDetailsDTO;
import com.example.demo.exception.ResponseMessage;
import com.example.demo.service.CourseService;
import com.example.demo.service.StudentService;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @PostMapping
    @ResponseBody
    public ResponseEntity<StudentDTO> addStudent(@RequestBody StudentDTO dto) {
        return ResponseEntity.ok(studentService.addStudent(dto));
    }

    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<StudentDTO> getStudent(@PathVariable Integer id) {
        return ResponseEntity.ok(studentService.getStudent(id));
    }

    @GetMapping("/edit/{id}")
    public String editStudentForm(@PathVariable Integer id, Model model) {
        model.addAttribute("student", studentService.getStudent(id));
        return "edit_student";
    }

    @PutMapping("/{id}")
    @ResponseBody
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable Integer id, @RequestBody StudentDTO dto) {
        return ResponseEntity.ok(studentService.updateStudent(id, dto));
    }

    @PostMapping("/{id}/details")
    @ResponseBody
    public ResponseEntity<StudentDTO> assignDetails(@PathVariable Integer id, @RequestBody StudentDetailsDTO detailsDTO) {
        return ResponseEntity.ok(studentService.assignDetails(id, detailsDTO));
    }

    @PostMapping("/{studentId}/enroll/{courseId}")
    @ResponseBody
    public ResponseEntity<StudentDTO> enrollInCourse(@PathVariable Integer studentId, @PathVariable Integer courseId) {
        return ResponseEntity.ok(studentService.enrollInCourse(studentId, courseId));
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<ResponseMessage> deleteStudent(@PathVariable Integer id) {
        return ResponseEntity.ok(studentService.deleteStudent(id));
    }

    @GetMapping("/assign/{id}")
    public String assignCourseForm(@PathVariable Integer id, Model model) {
        model.addAttribute("studentId", id);
        model.addAttribute("courses", courseService.getAllCourses()); 
        return "assign_course";
    }

    @PostMapping("/assign")
    public String assignCourse(@RequestParam Integer studentId, @RequestParam Integer courseId) {
        studentService.enrollInCourse(studentId, courseId);
        return "redirect:/dashboard";
    }
}
