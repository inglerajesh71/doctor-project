package com.doctor.rest;

import com.doctor.entity.City;
import com.doctor.entity.Country;
import com.doctor.entity.District;
import com.doctor.entity.State;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LocationController {
//    @Autowired
//    private CountryService countryService;
    @Autowired
    private StateService stateService;

    @Autowired
    private DistrictService districtService;

    @Autowired
    private CityService cityService;

    //Fetch all countries
//    @GetMapping("/countries")
//    public List<Country> getAllCountries() {
//        return countryService.getAllCountries();
//    }

    // Fetch states by country id
    @GetMapping("/states/{countryId}")
    public List<State> getStatesByCountry(@PathVariable int countryId) {
        return stateService.getStatesByCountryId(countryId);
    }

    // Fetch districts by state id
    @GetMapping("/districts/{stateId}")
    public List<District> getDistrictsByState(@PathVariable int stateId) {
        return districtService.getDistrictsByStateId(stateId);
    }

    // Fetch cities by district id
    @GetMapping("/cities/{districtId}")
    public List<City> getCitiesByDistrict(@PathVariable int districtId) {
        return cityService.getCitiesByDistrictId(districtId);
    }
}
