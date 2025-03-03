package com.app.view.controllers;

import java.io.IOException;

import org.springframework.stereotype.Controller;

import com.app.model.Taste;
import com.app.service.TasteService;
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
public class TasteScene {
	private TasteService tasteService;

	@FXML
	private ComboBox<String> tasteComboBox;

	@FXML
	private TextField nameField;

	@FXML
	private Button deleteButton;

	@FXML
	private Label errorLabel;

	private Taste chosenTaste;

	public TasteScene(TasteService tasteService) {
		this.tasteService = tasteService;
	}

	@FXML
	public void initialize() {
		ObservableList<String> tasteValues = FXCollections.observableArrayList(tasteService.findAllNames());
		tasteValues.add("dodaj");
		tasteComboBox.setItems(tasteValues);
		tasteComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(tasteValues.contains(newValue)) {
				nameField.setEditable(true);
				if(newValue.equals("dodaj")) {
					chosenTaste = null;
					nameField.setText("");
					deleteButton.setVisible(false);
				} else {
					chosenTaste = tasteService.findTasteByName(newValue);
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
				if(chosenTaste == null) {
					chosenTaste = new Taste();
					chosenTaste.setName(nameField.getText());
					tasteService.saveTaste(chosenTaste);
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Zapisano nowy smak: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.TASTE);
				} else {
					tasteService.deleteTaste(chosenTaste);
					tasteService.updateTaste(chosenTaste, nameField.getText());
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Edytowano smak: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.TASTE);
				}
			} catch(IOException e) {
				e.printStackTrace();
			} catch(Exception e) {
				errorMsg += "Smak o takiej nazwie znajduje się już w bazie.";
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
			tasteService.deleteTaste(chosenTaste);
			new PopUp(AlertType.INFORMATION, "Sukces", "Usunięto", "Usunięto smak: " + nameField.getText());
			SceneManager.getInstance().setScene(SceneType.TASTE);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}