package com.doctor.repo;

import com.doctor.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query(value = "SELECT d.first_name, d.last_name FROM patients d WHERE d.user_id = :userId", nativeQuery = true)
    String[] findFirstNameAndLastNameByUserId(@Param("userId") Long userId);

    Optional<Object> findByUserId(Long userId);
    Optional<Patient> findById(Long patientId);
    Optional<Object> findByUserUsername(String username);
}
