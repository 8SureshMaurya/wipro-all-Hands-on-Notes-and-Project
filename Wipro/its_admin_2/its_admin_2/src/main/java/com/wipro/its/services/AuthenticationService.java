package com.wipro.its.services;

import com.wipro.its.entities.AdminCredentials;
import com.wipro.its.repositories.AdminCredentialsDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationService {

    @Autowired
    private AdminCredentialsDao adminCredentialsRepository;


    public boolean login(String username, String password){
        return adminCredentialsRepository.existsByUsernameIgnoreCaseAndPassword(username, password);
    }

    public boolean resetPassword(String username, String oldPassword, String newPassword) {
        Optional<AdminCredentials> adminDetailsOptional = adminCredentialsRepository.findByUsernameIgnoreCaseAndPassword(username, oldPassword);
        if(adminDetailsOptional.isEmpty()) return false;
        AdminCredentials adminDetails = adminDetailsOptional.get();
        adminDetails.setPassword(newPassword);
        adminCredentialsRepository.save(adminDetails);
        return true;
    }
}
