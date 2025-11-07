package com.example.demo.dto;


import lombok.*;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDTO {
    private Integer id;
    private String name;
    private String email;
    
    private StudentDetailsDTO studentDetails;
    private Set<Integer> courseIds;
}
