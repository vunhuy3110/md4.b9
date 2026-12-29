package com.example.session09.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class DepartmentDTO {
    @NotBlank
    @Size(min = 5 , max = 50)
    private String name ;

    @NotBlank
    @Size(max = 100)
    private String description;
}