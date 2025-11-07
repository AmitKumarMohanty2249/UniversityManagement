package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.CourseDTO;
import com.example.demo.exception.ResponseMessage;
import com.example.demo.service.CourseService;
import com.example.demo.service.ProfessorService;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;
    private final ProfessorService professorService;

    
    public CourseController(CourseService courseService, ProfessorService professorService) {
        this.courseService = courseService;
        this.professorService = professorService;
    }

    
    @GetMapping("/add")
    public String addCourseForm(Model model) {
        model.addAttribute("course", new CourseDTO());
        model.addAttribute("professors", professorService.getAllProfessors());
        return "add_course"; 
    }

   
    @GetMapping("/edit/{id}")
    public String editCourseForm(@PathVariable Integer id, Model model) {
        model.addAttribute("course", courseService.getCourse(id));
        model.addAttribute("professors", professorService.getAllProfessors());
        return "edit_course"; 
    }

    
    @PostMapping
    @ResponseBody
    public ResponseEntity<CourseDTO> addCourse(@RequestBody CourseDTO dto) {
        return ResponseEntity.ok(courseService.addCourse(dto));
    }

    
    @PostMapping("/update")
    public String updateCourse(@ModelAttribute("course") CourseDTO dto) {
        courseService.updateCourse(dto.getId(), dto);
        return "redirect:/dashboard";
    }

   
    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<CourseDTO> getCourse(@PathVariable Integer id) {
        return ResponseEntity.ok(courseService.getCourse(id));
    }

    
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Integer id) {
        courseService.deleteCourse(id);
        return "redirect:/dashboard";
    }

    
    @PostMapping("/{courseId}/assign-professor/{professorId}")
    @ResponseBody
    public ResponseEntity<CourseDTO> assignProfessor(@PathVariable Integer courseId, @PathVariable Integer professorId) {
        return ResponseEntity.ok(courseService.assignProfessor(courseId, professorId));
    }
}
