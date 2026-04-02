package com.doctor.rest;
import com.doctor.entity.City;
import com.doctor.repo.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityService {
    @Autowired
    private CityRepository cityRepository;

    public List<City> getCitiesByDistrictId(int districtId) {
        return cityRepository.findByDistrictId(districtId);
    }

    public List<City> getAllCities() {
        return cityRepository.findAll();
    }
}