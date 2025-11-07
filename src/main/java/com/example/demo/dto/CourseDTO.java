package com.example.demo.dto;

import lombok.*;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDTO {
    private Integer id;
    private String name;
    private Integer professorId;
    private Set<Integer> studentIds;
}
