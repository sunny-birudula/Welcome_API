package com.example.MvcApplication.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String firstName;
    private String lastName;

    private String email;
    private String phone;

    private String gender;        // Male, Female, Other
    private String department;    // IT, HR, Finance...

    private String designation;   // Developer, Manager, Tester...

    private Double salary;

    private String address;


    private LocalDate dateOfJoining;
    private LocalDate dateOfBirth;
}
