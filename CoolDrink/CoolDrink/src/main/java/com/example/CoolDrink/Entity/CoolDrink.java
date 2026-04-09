package com.example.CoolDrink.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class CoolDrink {

@Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer cDid;
    private String cDname;
    private Double cDprice;
}
