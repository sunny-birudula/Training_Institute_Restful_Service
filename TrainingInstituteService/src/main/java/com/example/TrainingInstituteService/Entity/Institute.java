package com.example.TrainingInstituteService.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Data
public class Institute {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer instituteId;
private String instituteName;
private String instituteAddress;
private String instituteEmail;
private Integer institutePhone;
private String instituteWebsite;
}
