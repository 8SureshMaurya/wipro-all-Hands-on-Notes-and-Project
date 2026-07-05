package com.wipro.its.repositories;

import com.wipro.its.entities.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicantDao extends JpaRepository<Applicant, Long> {
    List<Applicant> findByResultLikeIgnoreCase(String result);
    List<Applicant> findBySkillsContainsIgnoreCaseAndExperienceAndQualificationLikeIgnoreCase(String skills, Long experience, String qualification);
    boolean existsByEmailIgnoreCase(String email);
}
