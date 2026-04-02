package com.doctor.rest;

import com.doctor.entity.District;
import com.doctor.repo.DistrictRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DistrictService {
    @Autowired
    private DistrictRepository districtRepository;

    public List<District> getDistrictsByStateId(int stateId) {
        return districtRepository.findByStateId(stateId);
    }
}


