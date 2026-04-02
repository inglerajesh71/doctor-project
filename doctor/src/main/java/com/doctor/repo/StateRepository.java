package com.doctor.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.doctor.entity.State;

import java.util.List;

@Repository
public interface StateRepository extends JpaRepository<State, Integer> {
    List<State> findByCountryId(int countryId);

    //State findByCityId(Long id);

    //State findByDistrictId(Long id);
}
