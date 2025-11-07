package com.example.demo.controller;

import com.example.demo.entity.*;
import com.example.demo.service.*;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;
    private final CourseService courseService;
    private final StudentService studentService;
    private final ProfessorService professorService;
    private User loggedInUser = null; 

    public AuthController(UserService userService,
                          CourseService courseService,
                          StudentService studentService,
                          ProfessorService professorService) {
        this.userService = userService;
        this.courseService = courseService;
        this.studentService = studentService;
        this.professorService = professorService;
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error, Model model) {
        model.addAttribute("error", error);
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model) {
        return userService.login(email, password)
                .map(u -> {
                    loggedInUser = u;
                    return "redirect:/dashboard";
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Invalid email or password");
                    return "login";
                });
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); 
        return "redirect:/login"; 
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String email,
                               @RequestParam String password,
                               @RequestParam(required = false, defaultValue = "STUDENT") String role,
                               Model model) {
        User user = User.builder().email(email).password(password).role(role).build();
        userService.register(user);
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        if (loggedInUser == null) {
        	model.addAttribute("students", studentService.getAllStudents());
            model.addAttribute("courses", courseService.getAllCourses());
            model.addAttribute("professors", professorService.getAllProfessors());

            return "redirect:/login";
        }
        

        model.addAttribute("currentUser", loggedInUser);
        model.addAttribute("courses", courseService.getAllCourses());
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("professors", professorService.getAllProfessors());

        return "dashboard";
    }
}
