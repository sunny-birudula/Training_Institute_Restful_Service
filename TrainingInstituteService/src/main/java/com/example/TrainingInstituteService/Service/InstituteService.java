package com.example.TrainingInstituteService.Service;

import com.example.TrainingInstituteService.Entity.Institute;
import com.example.TrainingInstituteService.Repository.InstituteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InstituteService {
    @Autowired
    private InstituteRepo instituteRepo;

    public String saveInstitute(Institute institute) {
        Institute save = instituteRepo.save(institute);
        if (save != null) {
            return "save success";
        } else {
            return "save fail";
        }
    }

    public Institute getInstitute(Integer id) {
        Optional<Institute> byId = instituteRepo.findById(id);
        if (byId.isPresent()) {
            return byId.get();
        } else {
            return null;
        }
    }

    public ResponseEntity<Institute> updateInsititute(Integer instituteId, Institute institute) {
        Optional<Institute> byId = instituteRepo.findById(instituteId);
        if (byId.isPresent()) {
            Institute institute1 = byId.get();
           institute1.setInstituteName(institute.getInstituteName());
           institute1.setInstituteAddress(institute.getInstituteAddress());
           institute1.setInstituteEmail(institute.getInstituteEmail());
           institute1.setInstitutePhone(institute.getInstitutePhone());
           instituteRepo.save(institute1);
        }
        return ResponseEntity.ok(instituteRepo.save(institute));


    }
}
