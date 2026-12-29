package com.example.session09.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(columnDefinition = "varchar(50) not null check (char_length(name) between 5 and 50)")
    private String name;
    @Column(columnDefinition = "varchar(100)")
    private String description;
}
