package com.wipro.its.controllers;

import com.wipro.its.entities.AdminCredentials;
import com.wipro.its.services.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;

@Controller
public class DefaultController {
    @Autowired
    private AuthenticationService authenticationService;
    @GetMapping({"", "/", "/login"})
    public String login(){
        return "login";
    }
    @GetMapping("/error")
    public String errorPage(){
        return "error";
    }
    @GetMapping("/change-password")
    public String resetPassword(){
        return "resetPassword";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.removeAttribute("loggedIn");
        return "redirect:/login";
    }
    @PostMapping({"", "/", "/login"})
    public String loginSubmit(HttpSession session, RedirectAttributes attributes, @ModelAttribute("AdminDetails") AdminCredentials adminDetails){

        boolean loginResult = authenticationService.login(adminDetails.getUsername(), adminDetails.getPassword());

        if(loginResult){
            session.setAttribute("loggedIn", true);
            return "redirect:/admin";
        }

        attributes.addFlashAttribute("error", true);
        attributes.addFlashAttribute("message", "Wrong username or password");

        return "redirect:/login";
    }


    @PostMapping("/change-password")
    public String resetPasswordSubmit(HttpSession session, RedirectAttributes attributes, @ModelAttribute("AdminDetails") AdminCredentials adminDetails){

        boolean resetResult = authenticationService.resetPassword(adminDetails.getUsername(), adminDetails.getName(),adminDetails.getPassword());
        attributes.addFlashAttribute("error", true);

        if(resetResult)
            attributes.addFlashAttribute("message", "successfully password changed");
        else
            attributes.addFlashAttribute("message", "Old password not matched");

        return "redirect:/change-password";
    }

}
