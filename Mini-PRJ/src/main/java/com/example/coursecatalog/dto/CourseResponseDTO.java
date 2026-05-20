package com.example.coursecatalog.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponseDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
}
