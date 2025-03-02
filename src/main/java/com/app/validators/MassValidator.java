package com.app.validators;

import javafx.scene.control.TextField;

public class MassValidator {
	public static Integer format(TextField textField) {
		String input = textField.getText().trim();
		if(input == null || input.equals("")) {
			throw new IllegalArgumentException(" jest puste. ");
		} else {
			try {
				return Integer.parseInt(textField.getText().trim());
			} catch(NumberFormatException e) {
				throw new IllegalArgumentException(" musi być liczbą. ");
			}
		}
	}	
}