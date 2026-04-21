package com.example.TrainingInstituteService.Repository;

import com.example.TrainingInstituteService.Entity.Institute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstituteRepo extends JpaRepository<Institute,Integer> {

}
