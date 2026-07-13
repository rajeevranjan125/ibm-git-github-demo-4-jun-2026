package com.ibm.training.ems.employee.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Employee entity — owned by the Model Engineer on Team Employee.
 *
 * TODO (Lab): Add a `phoneNumber` (String) field with an @Pattern validation for a 10-digit number.
 */
@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "firstName is required")
    private String firstName;

    @NotBlank(message = "lastName is required")
    private String lastName;

    @NotBlank(message = "email is required")
    private String email;

    private String designation;

    private Double salary;

    private Long departmentId;

    // Aakash's Code
    @NotBlank(message="Phone Number is required")
    @Pattern(regexp = "[0-9]{10}$", message="Phone number must be exactly 10 digits")
    private String phoneNumber;
}
