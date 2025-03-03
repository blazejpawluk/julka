package com.app.view.controllers;

import java.io.IOException;

import org.springframework.stereotype.Controller;

import com.app.model.Appearance;
import com.app.service.AppearanceService;
import com.app.view.SceneManager;
import com.app.view.SceneType;
import com.app.view.components.PopUp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

@Controller
public class AppearanceScene {
	private AppearanceService appearanceService;

	@FXML
	private ComboBox<String> appearanceComboBox;

	@FXML
	private TextField nameField;

	@FXML
	private Button deleteButton;

	@FXML
	private Label errorLabel;

	private Appearance chosenAppearance;

	public AppearanceScene(AppearanceService appearanceService) {
		this.appearanceService = appearanceService;
	}

	@FXML
	public void initialize() {
		ObservableList<String> appearanceValues = FXCollections.observableArrayList(appearanceService.findAllNames());
		appearanceValues.add("dodaj");
		appearanceComboBox.setItems(appearanceValues);
		appearanceComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(appearanceValues.contains(newValue)) {
				nameField.setEditable(true);
				if(newValue.equals("dodaj")) {
					chosenAppearance = null;
					nameField.setText("");
					deleteButton.setVisible(false);
				} else {
					chosenAppearance = appearanceService.findAppearanceByName(newValue);
					nameField.setText(newValue);
					deleteButton.setVisible(true);
				}
			}

			errorLabel.setVisible(false);
		});

		nameField.setEditable(false);
		nameField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
		});

		deleteButton.setVisible(false);

		errorLabel.setVisible(false);
	}

	@FXML
	public void handleSave() {
		String errorMsg = "";

		if(nameField.getText() == null || nameField.getText().equals("")) {
			errorMsg += "Nazwa nie może być pusta.";
		} else {
			try {
				if(chosenAppearance == null) {
					chosenAppearance = new Appearance();
					chosenAppearance.setName(nameField.getText());
					appearanceService.saveAppearance(chosenAppearance);
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Zapisano nowy wygląd zewnętrzny: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.APPEARANCE);
				} else {
					appearanceService.deleteAppearance(chosenAppearance);
					appearanceService.updateAppearance(chosenAppearance, nameField.getText());
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Edytowano wygląd zewnętrzny: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.APPEARANCE);
				}
			} catch(IOException e) {
				e.printStackTrace();
			} catch(Exception e) {
				errorMsg += "Wygląd zewnętrzny o takiej nazwie znajduje się już w bazie.";
			}
		}


		if(!errorMsg.equals("")) {
			errorLabel.setText(errorMsg);
			errorLabel.setVisible(true);
		}
	}

	@FXML
	public void handleDelete() {
		try {
			appearanceService.deleteAppearance(chosenAppearance);
			new PopUp(AlertType.INFORMATION, "Sukces", "Usunięto", "Usunięto wygląd zewnętrzny: " + nameField.getText());
			SceneManager.getInstance().setScene(SceneType.APPEARANCE);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}