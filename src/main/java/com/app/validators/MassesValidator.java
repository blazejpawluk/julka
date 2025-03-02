package com.app.validators;

import com.app.storage.MassesStorage;

public class MassesValidator {
	public static void check() throws IllegalArgumentException {
		for(int i = 0; i < 10; i++) {
			if(MassesStorage.values[i] == null) {
				throw new IllegalArgumentException("Nie wszystkie pomiary masy zostały wpisane.");
			}
		}
	}	
}