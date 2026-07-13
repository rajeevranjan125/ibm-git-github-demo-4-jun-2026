package com.ibm.training.ems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * IBM Training — Employee Management System (EMS) API.
 *
 * This is the STARTER project for the Git & GitHub hands-on lab.
 * Four teams each own one feature package:
 *   - employee
 *   - department
 *   - project
 *   - job
 *
 * Within each package, four members each own one layer:
 *   - model      (entity / data shape)
 *   - repository (data access)
 *   - service    (business logic)
 *   - controller (REST endpoints)
 *
 * The goal of this project is NOT to build a complete application —
 * it exists so your team has real files to branch, commit, push, and
 * open pull requests against. Look for "TODO (Lab)" comments in your
 * assigned file; each one is a small, safe change that gives you
 * something real to commit.
 */
@SpringBootApplication
public class EmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmsApplication.class, args);
    }
}