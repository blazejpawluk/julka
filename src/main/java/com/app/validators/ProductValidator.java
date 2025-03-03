package com.app.validators;

import com.app.model.Product;
import com.app.service.ProductService;

import javafx.scene.control.ComboBox;

public class ProductValidator {
	public static String format(ComboBox<String> comboBox, ProductService productService) throws IllegalArgumentException {
		String name = comboBox.getValue();
		if(name == null || name.equals("")) {
			throw new IllegalArgumentException("Pole zmiana nie może być puste. ");
		}
		Product product = productService.findProductByName(name);
		if(product == null) {
			throw new IllegalArgumentException("Taki produkt nie istnieje. ");
		}
		return product.getName();
	} 	
}