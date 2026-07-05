package com.wipro.its.repositories;

import com.wipro.its.entities.AdminCredentials;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminCredentialsDao extends JpaRepository<AdminCredentials, Long> {
    Optional<AdminCredentials> findByUsernameIgnoreCaseAndPassword(String username, String password);
    boolean existsByUsernameIgnoreCaseAndPassword(String username, String password);
    boolean existsByUsernameIgnoreCase(String username);
}
