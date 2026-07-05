package com.wipro.its.repositories;

import com.wipro.its.entities.InterviewPanel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InterviewPanelDao extends JpaRepository<InterviewPanel, Long> {
    boolean existsByNoOfPeople(Long noOfPeople);
}
