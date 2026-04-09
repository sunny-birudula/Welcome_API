package com.example.RestApi3.Entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity// classname
@Data//@setter+@GEtter+@Equals+@hashcode
@NoArgsConstructor
@AllArgsConstructor
public class Laptop {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer Lid;
    private String Lname;
    private String Lprocesssor;
    private Double Lprice;
}
