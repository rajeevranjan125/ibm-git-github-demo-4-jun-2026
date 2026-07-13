package com.ibm.training.ems.department.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Department entity — owned by the Model Engineer on Team Department.
 *
 * TODO (Lab): Add a `costCenterCode` (String) field.
 * Todo: Completed
 */
@Entity
@Table(name = "departments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "name is required")
    private String name;

    private String location;

    private Integer headCount;
    
    @NotBlank(message = "costCenterCode is required")
    private String costCenterCode;
}
