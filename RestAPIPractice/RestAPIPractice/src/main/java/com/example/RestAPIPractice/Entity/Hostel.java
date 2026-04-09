package com.example.RestAPIPractice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.metamodel.IdentifiableType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Hostel {
@Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer Hid;
private String Hname;
private Integer stayingCount;
private Integer StartedYear;
}
