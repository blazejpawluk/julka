package com.app.validators;

import javafx.scene.control.ComboBox;

public class ShiftValidator {
	public static String format(ComboBox<String> comboBox) throws IllegalArgumentException {
		String result = comboBox.getValue();
		if(result == null || result.equals("")) {
			throw new IllegalArgumentException("nie może być puste. ");
		}
		return comboBox.getValue();
	}	
}