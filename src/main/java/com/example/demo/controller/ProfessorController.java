package com.example.demo.controller;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ProfessorDTO;
import com.example.demo.exception.ResponseMessage;
import com.example.demo.service.ProfessorService;

import java.util.Set;

@RestController
@RequestMapping("/professors")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @PostMapping
    public ResponseEntity<ProfessorDTO> addProfessor(@RequestBody ProfessorDTO dto) {
        return ResponseEntity.ok(professorService.addProfessor(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorDTO> getProfessor(@PathVariable Integer id) {
        return ResponseEntity.ok(professorService.getProfessor(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ProfessorDTO> updateProfessor(@PathVariable Integer id, @RequestBody ProfessorDTO dto) {
        return ResponseEntity.ok(professorService.updateProfessor(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage> deleteProfessor(@PathVariable Integer id) {
        return ResponseEntity.ok(professorService.deleteProfessor(id));
    }

    @PostMapping("/{id}/assign-courses")
    public ResponseEntity<ProfessorDTO> assignCourses(@PathVariable Integer id, @RequestBody Set<Integer> courseIds) {
        return ResponseEntity.ok(professorService.assignCourses(id, courseIds));
    }
}
