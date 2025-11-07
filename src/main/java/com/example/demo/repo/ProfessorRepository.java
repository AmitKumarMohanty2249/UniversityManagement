package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Professor;


public interface ProfessorRepository extends JpaRepository<Professor, Integer> {}
