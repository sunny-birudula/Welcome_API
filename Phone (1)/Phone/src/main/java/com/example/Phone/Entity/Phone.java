package com.example.Phone.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Phone {
    @Id
    private Integer pid;
    private String PhoneBrand;
    private Double PhonePrice;

}
