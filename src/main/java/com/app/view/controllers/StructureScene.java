package com.app.view.controllers;

import java.io.IOException;

import org.springframework.stereotype.Controller;

import com.app.model.Structure;
import com.app.service.StructureService;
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
public class StructureScene {
	private StructureService structureService;

	@FXML
	private ComboBox<String> structureComboBox;

	@FXML
	private TextField nameField;

	@FXML
	private Button deleteButton;

	@FXML
	private Label errorLabel;

	private Structure chosenStructure;

	public StructureScene(StructureService structureService) {
		this.structureService = structureService;
	}

	@FXML
	public void initialize() {
		ObservableList<String> structreValues = FXCollections.observableArrayList(structureService.findAllNames());
		structreValues.add("dodaj");
		structureComboBox.setItems(structreValues);
		structureComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(structreValues.contains(newValue)) {
				nameField.setEditable(true);
				if(newValue.equals("dodaj")) {
					chosenStructure = null;
					nameField.setText("");
					deleteButton.setVisible(false);
				} else {
					chosenStructure = structureService.findStructureByName(newValue);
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
				if(chosenStructure == null) {
					chosenStructure = new Structure();
					chosenStructure.setName(nameField.getText());
					structureService.saveStructure(chosenStructure);
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Zapisano nową strukturę miękiszu: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.STRUCTURE);
				} else {
					structureService.deleteStructure(chosenStructure);
					structureService.updateStructure(chosenStructure, nameField.getText());
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Edytowano strukturę miękiszu: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.STRUCTURE);
				}
			} catch(IOException e) {
				e.printStackTrace();
			} catch(Exception e) {
				errorMsg += "Struktura miękiszu o takiej nazwie znajduje się już w bazie.";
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
			structureService.deleteStructure(chosenStructure);
			new PopUp(AlertType.INFORMATION, "Sukces", "Usunięto", "Usunięto strukturę miękiszu: " + nameField.getText());
			SceneManager.getInstance().setScene(SceneType.STRUCTURE);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}