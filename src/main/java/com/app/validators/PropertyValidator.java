package com.app.validators;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class PropertyValidator {
	public static String format (ComboBox<String> comboBox, TextField textField) throws IllegalArgumentException {
		String comboBoxInput = comboBox.getValue();
		if(comboBoxInput == null || comboBoxInput.equals("")) {
			throw new IllegalArgumentException(" nie może być puste. ");
		}
		if(comboBoxInput.startsWith("inn")) {
			String textFieldInput = textField.getText();
			if(textFieldInput == null || textFieldInput.equals("")) {
				throw new IllegalArgumentException(" nie może być puste. ");
			}
			return textFieldInput;
		}
		return comboBoxInput;
	}	
}