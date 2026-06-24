package com.abc.demo.HospitalApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.demo.HospitalApp.Entity.HospitalEntity;
import com.abc.demo.HospitalApp.Repository.HospitalRepository;

@Service
public class HospitalService {
	 @Autowired
	    private HospitalRepository hospitalRepository;

	    public void createHospital(HospitalEntity hospitalDetails) {
	        hospitalRepository.save(hospitalDetails);
	    }

	    public List<HospitalEntity> readAllHospitals() {
	        return hospitalRepository.findAll();
	    }

	    public HospitalEntity readParticularHospital(int id) {
	        return hospitalRepository.findById(id).orElse(null);
	    }

	    public void deleteParticularHospital(int id) {
	        hospitalRepository.deleteById(id);
	    }
}
