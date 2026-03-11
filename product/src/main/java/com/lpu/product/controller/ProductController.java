package com.lpu.product.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.product.entity.Product;
import com.lpu.product.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductRepository repo;
	
	@PostMapping("/add")
	public Product addingProduct(@RequestBody Product product) {
		return repo.save(product);
	}
	
	@GetMapping("getProduct/{id}")
	public Product getProduct(@PathVariable int id) {
		return repo.findById(id).get();
	}
}
