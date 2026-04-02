package com.doctor.rest;

import com.doctor.entity.State;
import com.doctor.repo.StateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StateService {
    @Autowired
    private StateRepository stateRepository;

    public List<State> getStatesByCountryId(int countryId) {
        return stateRepository.findByCountryId(countryId);
    }
}

