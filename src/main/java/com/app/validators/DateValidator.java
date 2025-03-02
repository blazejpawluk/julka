package com.app.validators;

import java.sql.Date;

import javafx.scene.control.DatePicker;

public class DateValidator {
	public static Date format(DatePicker datePicker) throws IllegalArgumentException {
		return Date.valueOf(datePicker.getValue());
	}	
}