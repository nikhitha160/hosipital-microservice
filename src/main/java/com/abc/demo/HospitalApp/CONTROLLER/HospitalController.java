package com.abc.demo.HospitalApp.CONTROLLER;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abc.demo.HospitalApp.ENTITY.HospitalEntity;
import com.abc.demo.HospitalApp.SERVICE.HospitalService;

@RestController
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    // Create
    @PostMapping("/create")
    public String createHospital(
            @RequestBody HospitalEntity hospital) {

        hospitalService.createHospital(hospital);
        return "Hospital inserted successfully";
    }

    // Read All
    @GetMapping("/all")
    public List<HospitalEntity> readAllHospitals() {
        return hospitalService.readAllHospitals();
    }

    // Read By Id
    @GetMapping("/{id}")
    public HospitalEntity readParticularHospital(
            @PathVariable int id) {

        return hospitalService.readParticularHospital(id);
    }

    // Delete
    @DeleteMapping("/delete/{id}")
    public String deleteParticularHospital(
            @PathVariable int id) {

        hospitalService.deleteParticularHospital(id);
        return "Hospital deleted successfully";
    }
}