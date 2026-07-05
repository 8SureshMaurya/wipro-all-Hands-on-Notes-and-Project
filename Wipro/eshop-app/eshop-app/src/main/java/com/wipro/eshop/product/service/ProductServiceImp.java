package com.wipro.eshop.product.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.eshop.product.dot.Product;
import com.wipro.eshop.product.repository.ProductRepository;

import java.util.List;

import javax.transaction.Transactional;
@Transactional
@Service
public class ProductServiceImp implements ProductService {
	@Autowired
	private ProductRepository productRepository;
	
	
	public Product saveProduct(Product product) {
		return productRepository.save(product);
	}
	
	public List<Product> getAllProduct() {
		
		return productRepository.findAll();
	}

}
