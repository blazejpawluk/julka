package com.app.view.controllers;

import org.springframework.stereotype.Controller;

import com.app.storage.MassesStorage;
import com.app.storage.SceneStorage;
import com.app.validators.MassValidator;
import com.app.view.SceneManager;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

@Controller
public class MassScene {
	@FXML
	private VBox fieldContainer;

	@FXML
	private Label errorLabel;

	private VBox[] fields = new VBox[10];

	@FXML
	public void initialize() {
		for(int i = 0; i < 10; i++) {
			Label fieldLabel = new Label("Pomiar " + (i+1));
			fieldLabel.getStyleClass().add("field-label");

			TextField textField = new TextField();
			textField.setMinWidth(300);
			textField.setMaxWidth(300);
			textField.setPrefHeight(30);

			fields[i] = new VBox(fieldLabel, textField);
			fields[i].getStyleClass().add("labelled-field");
			fields[i].setMinWidth(300);
			fields[i].setMaxWidth(300);

			if (MassesStorage.values[i] != null) {
				textField.setText(MassesStorage.values[i].toString());
			}
		}

		fieldContainer.getChildren().addAll(fields);

		errorLabel.setVisible(false);

		Platform.runLater(() -> {
			SceneStorage.massScene = errorLabel.getScene();
		});
	}

	@FXML
	public void handleReturn() {
		errorLabel.setVisible(false);
		SceneManager.getInstance().getStage().setScene(SceneStorage.reportScene);
	}

	@FXML
	public void handleSave() {
		errorLabel.setVisible(false);
		String errorMsg = "";
		for(int i = 0; i < 10; i++) {
			try {MassesStorage.values[i] = MassValidator.format((TextField) fields[i].getChildren().get(1));} 
			catch(IllegalArgumentException e) {errorMsg += "Pole pomiar " + Integer.toString(i+1) + e.getMessage();}
		}

		if(errorMsg.equals("")) {
			SceneManager.getInstance().getStage().setScene(SceneStorage.reportScene);
		} else {
			errorLabel.setText(errorMsg.trim());
			errorLabel.setVisible(true);
		}
	}
}