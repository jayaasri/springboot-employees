package com.jayaa.employees.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 100)
    @Column(name = "name", length = 100)
    private String name;

    @Email(message = "Invalid email format")
    @Size(max = 150)
    @Column(name = "email", length = 150)
    private String email;

    @Size(max = 100)
    @Column(name = "department", length = 100)
    private String department;

    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be positive")
    @Digits(integer = 8, fraction = 2)
    @Column(name = "salary", precision = 10, scale = 2)
    private BigDecimal salary;
}
