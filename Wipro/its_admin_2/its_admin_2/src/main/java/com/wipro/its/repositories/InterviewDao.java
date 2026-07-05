package com.wipro.its.repositories;

import com.wipro.its.entities.Interview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface InterviewDao extends JpaRepository<Interview, Long> {
    boolean existsByCandidate_IdAndPanelTypeIgnoreCaseAndResultIgnoreCase(Long id, String panelType, String result);
    boolean existsByCandidate_IdAndPanelTypeIgnoreCaseAllIgnoreCase(Long id, String panelType);
    List<Interview> findByPanelTypeIgnoreCaseAndResultIgnoreCase(String panelType, String result);
}
