package com.example.session09.model.dto;

import com.example.session09.model.entity.Department;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class EmployeeCreateDTO {
    @NotBlank
    private String fullName ;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Pattern(regexp = "^0[35789][0-9]{8}$",message = "Số điện thoại không hợp lệ")
    private String phone;

    @NotNull
    @Min(5000000)
    private double salary;

    @NotNull
    private long departmentId;
}
