package com.wipro.its.services;

import com.wipro.its.entities.AdminCredentials;
import com.wipro.its.entities.InterviewPanel;
import com.wipro.its.repositories.AdminCredentialsDao;
import com.wipro.its.repositories.InterviewPanelDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class FakeDataAdder {
    @Autowired
    private AdminCredentialsDao adminCredentialsRepository;
    @Autowired
    private InterviewPanelDao interviewPanelDao;

    @EventListener
    public void appReady(ApplicationReadyEvent event) {

        if(!interviewPanelDao.existsByNoOfPeople(3L)){

            interviewPanelDao.save(new InterviewPanel(null,"Tech Panel 1", 5L));
            interviewPanelDao.save(new InterviewPanel(null,"Tech Panel 2", 3L ));

            interviewPanelDao.save(new InterviewPanel(null,"HR Panel 2", 6L ));
            interviewPanelDao.save(new InterviewPanel(null,"HR Panel 3", 9L ));

        }

        if(!adminCredentialsRepository.existsByUsernameIgnoreCase("admin")){
            adminCredentialsRepository.save(new AdminCredentials(null, "admin", "John Doe", "Admin@1234"));
        }

    }
}
