package com.wipro.eshop.product.service;

import com.wipro.eshop.product.dot.Product;

import java.util.List;

public interface ProductService {
	Product saveProduct(Product product);
	List<Product>getAllProduct();

}
