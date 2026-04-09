package com.example.RestEmp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Emp {
    @Id
    private Integer empId;
    private String empName;
    private String empJob;
    private Double empSalary;
    @JoinColumn
    private Integer deptId;

}
