package com.doctor.repo;

import com.doctor.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
    Optional<Doctor> findByUserUsername(String username);

    @Query(value = "SELECT d.first_name, d.last_name FROM doctors d WHERE d.user_id = :userId", nativeQuery = true)
    String[] findFirstNameAndLastNameByUserId(@Param("userId") Long userId);

    @Query("SELECT d FROM Doctor d " +
            "WHERE (:name IS NULL OR LOWER(d.firstName) LIKE LOWER(CONCAT('%', :name, '%')) " +
            "OR LOWER(d.lastName) LIKE LOWER(CONCAT('%', :name, '%'))) " +
            "AND (:speciality IS NULL OR LOWER(d.speciality) LIKE LOWER(CONCAT('%', :speciality, '%')))")
    List<Doctor> findByNameOrSpeciality(@Param("name") String name,
                                        @Param("speciality") String speciality);
}
