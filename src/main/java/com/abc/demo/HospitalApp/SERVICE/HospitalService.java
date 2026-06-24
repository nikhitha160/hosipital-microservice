package com.abc.demo.HospitalApp.SERVICE;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.demo.HospitalApp.ENTITY.HospitalEntity;
import com.abc.demo.HospitalApp.REPOSITORY.HospitalRepository;

@Service
public class HospitalService {

    @Autowired
    private HospitalRepository hospitalRepository;

    // Create
    public void createHospital(HospitalEntity hospital) {
        hospitalRepository.save(hospital);
    }

    // Read All
    public List<HospitalEntity> readAllHospitals() {
        return hospitalRepository.findAll();
    }

    // Read By Id
    public HospitalEntity readParticularHospital(int id) {
        return hospitalRepository.findById(id).orElse(null);
    }

    // Delete
    public void deleteParticularHospital(int id) {
        hospitalRepository.deleteById(id);
    }
}