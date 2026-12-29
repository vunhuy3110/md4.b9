package com.example.session09.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "employees")
public class Employee {
    //    fullName, email, phone, salary, department_id (FK).
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName ;
    private String email;
    private String phone;
    private double salary;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    private String avatarUrl ;
}
