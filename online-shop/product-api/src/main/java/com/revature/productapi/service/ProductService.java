package com.revature.productapi.service;

import com.revature.productapi.ProductApiApplication;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.revature.productapi.model.Product;
import com.revature.productapi.repository.ProductRepository;

@Service
public class ProductService {

	private final ProductApiApplication productApiApplication;
	private final ProductRepository productRepository;

	// Constructor injection
	public ProductService(ProductRepository productRepository, ProductApiApplication productApiApplication) {
		super();
		this.productRepository = productRepository;
		this.productApiApplication = productApiApplication;
	}

	// ReadAll operation
	public List<Product> findAll() {
		return productRepository.findAll();
	}

	// ReadById Operation
	public Product findById(long id) {
		return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
	}

	// insert/create product
	public Product save(Product product) {
		return productRepository.save(product);
	}

	// update product (Full update)
	public Product updateProduct(Long id, Product productDetails) {

		Product product = findById(id);

		product.setName(productDetails.getName());
		product.setPrice(productDetails.getPrice());

		return productRepository.save(product);
	}
	
	//delete by id
	public void deleteById(long id) {
		productRepository.deleteById(id);
	}
}
