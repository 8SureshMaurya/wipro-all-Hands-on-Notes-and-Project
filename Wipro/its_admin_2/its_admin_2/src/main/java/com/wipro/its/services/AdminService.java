package com.wipro.its.services;

import com.wipro.its.entities.Applicant;
import com.wipro.its.entities.Interview;
import com.wipro.its.entities.InterviewPanel;
import com.wipro.its.repositories.ApplicantDao;
import com.wipro.its.repositories.InterviewDao;
import com.wipro.its.repositories.InterviewPanelDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
    @Autowired
    private ApplicantDao applicantRepository;
    @Autowired
    private InterviewPanelDao interviewPanelDao;
    @Autowired
    private InterviewDao interviewDao;

    public void finalAdminRemark(Interview r){
        Optional<Interview> interviewOptional = interviewDao.findById(r.getId());
        if( interviewOptional.isEmpty()) return;
        Interview interview = interviewOptional.get();
        interview.setRemark(r.getResult() + " : "+r.getRemark());
        Applicant candidate = interview.getCandidate();
        candidate.setResult(r.getResult());

        interviewDao.save(interview);
        applicantRepository.save(candidate);
    }

    public boolean addNewCandidate(Applicant candidate){
        if(applicantRepository.existsByEmailIgnoreCase(candidate.getEmail())) return false;

        candidate.setId(null);
        candidate.setRating(0);

        candidate.setPublished(false);
        candidate.setResult("NOT_ATTENDED");
        applicantRepository.save(candidate);

        return true;
    }



    public List<Applicant> searchCandidatesProfile(Applicant query) {
        return applicantRepository.findBySkillsContainsIgnoreCaseAndExperienceAndQualificationLikeIgnoreCase(query.getSkills(), query.getExperience(), query.getQualification());
    }

    public void shareCandidateProfileToHr(Long candidateId) {
        Optional<Applicant> candidateOptional = applicantRepository.findById(candidateId);
        if(candidateOptional.isEmpty()) return;
        Applicant candidate = candidateOptional.get();
        candidate.setPublished(true);
        applicantRepository.save(candidate);
    }

    @Transactional
    public String createNewInterview(Interview interview){

        Optional<Applicant> candidateOptional = applicantRepository.findById(interview.getCandidate().getId());

        Optional<InterviewPanel> techPanelOptional = interviewPanelDao.findById(interview.getPanel().getId());

        if(candidateOptional.isEmpty() || techPanelOptional.isEmpty()) return "details not matched";
        Applicant candidate = candidateOptional.get();

        InterviewPanel interviewPanel = techPanelOptional.get();
        interview.setId(null);
        interview.setPanel(interviewPanel);
        interview.setCandidate(candidate);

        if(interview.getPanelType().equalsIgnoreCase("HR") &&
                interviewDao.existsByCandidate_IdAndPanelTypeIgnoreCaseAllIgnoreCase(candidate.getId(), "TECH") &&
                (!interviewDao.existsByCandidate_IdAndPanelTypeIgnoreCaseAndResultIgnoreCase(candidate.getId(), "TECH", "PASS"))
        ){
            return "Tech interview not cleared";
        }
        interviewDao.save(interview);
        return "Interview scheduled Successfully added";
    }



    public void publishInterviewResult(Long interviewId){
        Optional<Interview> interviewOptional = interviewDao.findById(interviewId);

        if( interviewOptional.isEmpty()) return;

        Interview interview = interviewOptional.get();
        interview.setPublished(true);
        interviewDao.save(interview);
    }

    public List<Applicant> getAllCandidates(){
        return applicantRepository.findAll();
    }
    public List<Interview> getAllInterviews(){
        return interviewDao.findAll();
    }
    public List<InterviewPanel> getAllPanels(){
        return interviewPanelDao.findAll();
    }


}
