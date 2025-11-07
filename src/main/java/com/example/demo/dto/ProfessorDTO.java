package com.example.demo.dto;

import lombok.*;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfessorDTO {
    private Integer id;
    private String name;
    private String email;
    private Set<Integer> courseIds;
}
