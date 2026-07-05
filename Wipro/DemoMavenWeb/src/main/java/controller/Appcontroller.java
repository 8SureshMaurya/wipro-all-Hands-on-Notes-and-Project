package controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class Appcontroller {
	
@RequestMapping("/Hello")
public ModelAndView sayHello() {
	ModelAndView mv=new ModelAndView("Hello");
	return mv;
	
}
}
