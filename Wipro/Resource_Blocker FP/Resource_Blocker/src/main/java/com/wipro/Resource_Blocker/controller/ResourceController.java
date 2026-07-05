package com.wipro.Resource_Blocker.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.wipro.Resource_Blocker.model.Reservation;
import com.wipro.Resource_Blocker.model.Resource;
import com.wipro.Resource_Blocker.service.ReservationService;
import com.wipro.Resource_Blocker.service.ResourceService;

@Controller
@RequestMapping("/admin")
public class ResourceController 
{
	@Autowired
	ResourceService resService;
	
	@Autowired
	ReservationService reservationService; 
	
	@GetMapping("/")
	public String admin(Model m,HttpServletRequest request,HttpSession s) 
	{
		if(s.getAttribute("checkuser")==null)
			return "expired";
		List<Resource> lists=resService.getAllResources();
		m.addAttribute("resource", lists);
		m.addAttribute("msg", request.getParameter("msg2"));
		return "admin";
	}
	
	@GetMapping("/insert")
	public String insert(HttpSession s) 
	{
		if(s.getAttribute("checkuser")==null)
			return "expired";
		return "insert";
	}
	
	@PostMapping("/addresource")
	public String saveResource(@ModelAttribute("res") Resource res,HttpSession s) 
	{
		if(s.getAttribute("checkuser")==null)
			return "expired";
		resService.saveResource(res);
		return "redirect:/admin/";
	
	}
	
	@GetMapping("/editResource")	
	public String editResource(@RequestParam Integer rid,Model m ,HttpSession s) {
		if(s.getAttribute("checkuser")==null)
			return "expired";
		Resource r=resService.getById(rid);
		m.addAttribute("r", r);
		return "insert";
	}
	
	@GetMapping("/deleteResource")
	public String deleteResource(@RequestParam Integer rid,HttpServletRequest re,HttpSession s) 
	{
		if(s.getAttribute("checkuser")==null)
			return "expired";
		Reservation res=reservationService.findByres(rid);
		if(res!=null) 
		{
			String msg="You cannot delete this resource because user  have booked this resource";
			re.setAttribute("msg2", msg);
			return "redirect:/admin/";
		}

		resService.deleteresource(rid);
		return "redirect:/admin/";
	}
	
	@GetMapping("/reservation")
	public String reservation(Model m,HttpSession s) 
	{
		if(s.getAttribute("checkuser")==null)
			return "expired";
		List<Reservation> reservationlist=reservationService.getAllReservations();
		m.addAttribute("reservationlist", reservationlist);
		return "reservation";
		
	}
	
	@GetMapping("/approve")
	public String choiceapp(@RequestParam Integer resid) 
	{
		Reservation res=reservationService.getById(resid);
		res.setStatus("approved");
		reservationService.save(res);
		return "redirect:./reservation";
	}
	
	@GetMapping("/reject")
	public String choicerej(@RequestParam Integer resid) 
	{
		Reservation res=reservationService.getById(resid);
		res.setStatus("rejected");
		reservationService.save(res);
		return "redirect:./reservation";
	}
}
