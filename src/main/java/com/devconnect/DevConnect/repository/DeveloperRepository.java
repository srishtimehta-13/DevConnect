
package com.devconnect.DevConnect.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.devconnect.DevConnect.model.Developer;

@Repository
public interface DeveloperRepository
        extends JpaRepository<Developer, Long> {

    // Find developer using exact email
    Optional<Developer> findByEmail(String email);

    // Find developers whose email contains the given text
    List<Developer> findByEmailContaining(String domainName);

    // Find developer using phone number
    Optional<Developer> findByPhoneNumber(String phoneNumber);

    // Find developers having a particular skill (case-insensitive)
    @Query("SELECT DISTINCT d FROM Developer d JOIN d.skills s " +
           "WHERE LOWER(s.name) = LOWER(:skillName)")
    List<Developer> findDevelopersBySkill(
            @Param("skillName") String skill
    );

    // Find a developer matching either email or phone number
    Optional<Developer> findByEmailOrPhoneNumber(
            String email,
            String phoneNumber
    );

    // Check whether email or phone number already exists
    boolean existsByEmailOrPhoneNumber(
            String email,
            String phoneNumber
    );
}
