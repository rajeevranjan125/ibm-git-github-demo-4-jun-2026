package com.ibm.training.ems.project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * Project entity — owned by the Model Engineer on Team Project.
 *
 * TODO (Lab): Add a `status` (String) field — e.g. PLANNED, ACTIVE, COMPLETED.
 */
@Entity
@Table(name = "projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "name is required")
    private String name;

    private LocalDate startDate;

    private LocalDate endDate;

    private Double budget;

    private Long departmentId;

    @NotBlank(message = "status is required")
    private String status;
}
