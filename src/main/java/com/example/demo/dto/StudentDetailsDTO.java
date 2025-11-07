package com.example.demo.dto;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDetailsDTO {
    private String address;
    private String phoneNumber;
}
