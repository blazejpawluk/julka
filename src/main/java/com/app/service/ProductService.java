package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Product;
import com.app.repository.ProductRepository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

@Service
public class ProductService {
	@Autowired
	private ProductRepository productRepository;
	
	public ObservableList<String> findAllNames() {
		List<Product> products = productRepository.findAll();
		ObservableList<String> names = FXCollections.observableArrayList();
		for(Product product : products) {
			names.add(product.getName());
		}
		return names;
	}

	public Product findProductByName(String name) {
		return productRepository.findByName(name).orElse(null);
	}

	public Product saveProduct(Product product) {
		return productRepository.save(product);
	}

	public Product updateProduct(Product product, String newName) {
		product.setName(newName);
		return productRepository.save(product);
	}

	public void deleteProduct(Product product) {
		productRepository.delete(product);
	}
}