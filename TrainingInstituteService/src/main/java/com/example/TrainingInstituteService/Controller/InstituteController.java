package com.example.TrainingInstituteService.Controller;

import com.example.TrainingInstituteService.Entity.Institute;
import com.example.TrainingInstituteService.Service.InstituteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class InstituteController {

@Autowired
    InstituteService instituteService;
@PostMapping("/save")
public String saveInstitute(@RequestBody Institute institute){
    String s = instituteService.saveInstitute(institute);
    return s;
}
@PutMapping("/updating/{id}")
public String updateInstitute(@PathVariable Integer InstituteId ,@RequestBody Institute institute){
    ResponseEntity<Institute> instituteResponseEntity = instituteService.updateInsititute(InstituteId, institute);
    if(instituteResponseEntity.getStatusCode().is2xxSuccessful()){
        return instituteService.saveInstitute(institute);
    }
    return instituteService.saveInstitute(institute);
}

}
