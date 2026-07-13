package com.ibm.training.ems.job.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Job entity — owned by the Model Engineer on Team Job.
 *
 * TODO (Lab): Add a `remote` (Boolean) field indicating if the job is remote-friendly.
 */
@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "title is required")
    private String title;

    private String description;

    private Double minSalary;

    private Double maxSalary;

    private Long departmentId;

    private Boolean remote; // Indicates if the job is remote-friendly
}
