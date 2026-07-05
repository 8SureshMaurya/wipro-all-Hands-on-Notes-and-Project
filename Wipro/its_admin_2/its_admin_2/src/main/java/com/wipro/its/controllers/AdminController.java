package com.wipro.its.controllers;

import com.wipro.its.entities.Applicant;
import com.wipro.its.entities.Interview;
import com.wipro.its.services.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    public boolean validateUserSession(HttpSession session){
        Object raw = session.getAttribute("loggedIn");
        return (raw == null || raw.equals(false));
    }

    @GetMapping("/share/{candidateId}")
    public String searchCandidate(HttpSession session,@PathVariable("candidateId") Long candidateId,RedirectAttributes redirectAttributes) {
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        adminService.shareCandidateProfileToHr(candidateId);
        redirectAttributes.addFlashAttribute("error",true);
        redirectAttributes.addFlashAttribute("message", "Candidate profile shared");
        return "redirect:/admin/search-candidates";
    }

    @GetMapping("/all-interviews")
    public String allInterviews(HttpSession session,Model model) {
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        model.addAttribute("interviews", adminService.getAllInterviews());
        return "allInterviews";
    }

    @GetMapping("/interview-publish/{interviewId}")
    public String interviewOutcome(HttpSession session,Model model, @PathVariable("interviewId") Long interviewId) {
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        model.addAttribute("interviewId", interviewId);
        return "interviewResultSubmit";
    }

    @GetMapping("/interview-result-publish/{interviewId}")
    public String publishInterview(HttpSession session,@PathVariable("interviewId") Long interviewId,RedirectAttributes redirectAttributes) {
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        adminService.publishInterviewResult(interviewId);
        redirectAttributes.addFlashAttribute("error",true);
        redirectAttributes.addFlashAttribute("message", "Interview published");
        return "redirect:/admin/all-interviews";
    }

    @GetMapping("/schedule-interview")
    public String scheduleInterview(HttpSession session,Model model) {

        if(validateUserSession(session)){
            return "redirect:/logout";
        }

        model.addAttribute("candidates", adminService.getAllCandidates());
        model.addAttribute("panels", adminService.getAllPanels());

        return "scheduleInterview";
    }


    @GetMapping("")
    public String index(HttpSession session) {
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        return "homepage";
    }

    @GetMapping("/add-candidate")
    public String addCandidate(HttpSession session) {
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        return "addCandidate";
    }

    @GetMapping("/search-candidates")
    public String searchCandidate(HttpSession session,Model model) {
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        model.addAttribute("allCandidates", adminService.getAllCandidates());
        return "searchCandidates";
    }

    @PostMapping("/add-candidate")
    public String addCandidateSubmit(HttpSession session, RedirectAttributes attributes, @ModelAttribute("Candidate") Applicant candidate){
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        boolean resetResult = adminService.addNewCandidate(candidate);
        attributes.addFlashAttribute("error", true);
        if(resetResult)
            attributes.addFlashAttribute("message", "Candidate successfully added");
        else
            attributes.addFlashAttribute("message", "Candidate already present");
        return "redirect:/admin/add-candidate";
    }



    @PostMapping("/search-candidates")
    public String searchCandidateSubmit(HttpSession session, RedirectAttributes attributes, @ModelAttribute("Candidate") Applicant candidate){
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        List<Applicant> candidates = adminService.searchCandidatesProfile(candidate);
            attributes.addFlashAttribute("candidates", candidates);
            attributes.addFlashAttribute("showSearchResult", true);
        return "redirect:/admin/search-candidates";
    }


    @PostMapping("/schedule-interview")
    public String scheduleInterviewSubmit(HttpSession session, RedirectAttributes attributes, @ModelAttribute("Interview") Interview interview){
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        String msg = adminService.createNewInterview(interview);
        attributes.addFlashAttribute("message", msg);
        attributes.addFlashAttribute("error", true);
        return "redirect:/admin/schedule-interview";
    }



    @PostMapping("/interview-publish/{interviewId}")
    public String interviewOutcomeSubmit(HttpSession session, RedirectAttributes attributes, @ModelAttribute("Interview") Interview interview){
        if(validateUserSession(session)){
            return "redirect:/logout";
        }
        adminService.finalAdminRemark(interview);
        attributes.addFlashAttribute("message", "Successfully interview result added.");
        attributes.addFlashAttribute("error", true);
        return "redirect:/admin/all-interviews";
    }






}
