package com.wipro.eshop.product.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.wipro.eshop.product.dot.Product;
import com.wipro.eshop.product.service.ProductService;

@Controller
public class ProductController {
	@Autowired
	private ProductService productService;
	
	@RequestMapping(value="/",method = RequestMethod.GET)
	public String showIndexPage() {
		return "Index";
	}
	@RequestMapping(value="/showregister")
	public String showReqisterProduct(@ModelAttribute("Product") Product product) {
		return"register-product";	
	}
	@RequestMapping(value="/addproduct",method=RequestMethod.POST)
	public String addProductPage(@ModelAttribute("product1")Product product,
			Model model,
			BindingResult result) {
		if(result.hasErrors())
			return "index";
		Product product1 = productService.saveProduct(product);
		model.addAttribute("product1",product);
		System.out.println(product.getProductName());
		return "success";
	}
}
