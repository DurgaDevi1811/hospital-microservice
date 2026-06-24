package com.abc.demo.HospitalApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abc.demo.HospitalApp.Entity.HospitalEntity;
import com.abc.demo.HospitalApp.Service.HospitalService;

@RestController
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    // Create a Doctor
    @PostMapping("/create")
    public String createHospital(@RequestBody HospitalEntity hospitalDetails) {
        hospitalService.createHospital(hospitalDetails);
        return "Hospital details inserted successfully!";
    }

    // Read all Doctors
    @GetMapping("/all")
    public List<HospitalEntity> readAllHospitals() {
        return hospitalService.readAllHospitals();
    }

    // Read particular Doctor by ID
    @GetMapping("/{id}")
    public HospitalEntity readParticularHospital(@PathVariable int id) {
        return hospitalService.readParticularHospital(id);
    }

    // Delete Doctor by ID
    @DeleteMapping("/delete/{id}")
    public String deleteParticularHospital(@PathVariable int id) {
        hospitalService.deleteParticularHospital(id);
        return "Hospital deleted successfully!";
    }
}