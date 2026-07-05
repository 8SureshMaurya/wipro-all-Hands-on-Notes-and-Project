package com.wipro.Resource_Blocker.controller;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.wipro.Resource_Blocker.model.Forgotpassword;
import com.wipro.Resource_Blocker.model.User;
import com.wipro.Resource_Blocker.service.UserService;

@Controller

public class LoginController 
{
    @Autowired

    private UserService userservice;

    @GetMapping("/")

    public String home() 

    {

        return "home";
    }
    @GetMapping("/login1")

    public String admin() 

    {
        return "redirect:/admin/";

    }

    @PostMapping("/login1")

    public String checkRole(@ModelAttribute User user,Model m,HttpSession s)

    {
        User checkUser = userservice.checkUser(user.getUsername(),user.getPassword());

        s.setAttribute("checkuser", checkUser);

        if(checkUser!=null)

        {
            return "redirect:/admin/";
        }

        String msg = "Invalid Credential";

        m.addAttribute("msg",msg);
        return "home";
    }
    @GetMapping("/forgotpassword")

    public String update()
    {
        return "forgotpassword";

    }
    @PostMapping("/forgotpassword")

    public String updatepassword(Forgotpassword forgotPass,HttpSession session,Model model )

    {
        User user = (User) session.getAttribute("checkuser");

        if(user.getPassword().equals(forgotPass.getPassword())) 

        {
            user.setPassword(forgotPass.getConfirmpassword());

            userservice.saveUser(user);

            model.addAttribute("error", "Password Updated Successfully ");

            return "home";
        } 
        else 
        {
            model.addAttribute("error", "Please Enter Valid Current Password");

            userservice.saveUser(user);

            return "forgotpassword";
        }
   }

    @GetMapping("logout")

    public String logout(HttpServletRequest  request) 

    {
        HttpSession session=request.getSession();

        session.invalidate();

        return "home";
    }

}
