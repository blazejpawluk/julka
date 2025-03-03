package com.app.view.controllers;

import java.io.IOException;

import org.springframework.stereotype.Controller;

import com.app.model.PackageValidity;
import com.app.service.PackageValidityService;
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
public class PackagingScene {
	private PackageValidityService packageValidityService;

	@FXML
	private ComboBox<String> packageValidityComboBox;

	@FXML
	private TextField nameField;

	@FXML
	private Button deleteButton;

	@FXML
	private Label errorLabel;

	private PackageValidity chosenPackageValidity;

	public PackagingScene(PackageValidityService packageValidityService) {
		this.packageValidityService = packageValidityService;
	}

	@FXML
	public void initialize() {
		ObservableList<String> packageValidityValues = FXCollections.observableArrayList(packageValidityService.findAllNames());
		packageValidityValues.add("dodaj");
		packageValidityComboBox.setItems(packageValidityValues);
		packageValidityComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(packageValidityValues.contains(newValue)) {
				nameField.setEditable(true);
				if(newValue.equals("dodaj")) {
					chosenPackageValidity = null;
					nameField.setText("");
					deleteButton.setVisible(false);
				} else {
					chosenPackageValidity = packageValidityService.findPackageValidityByName(newValue);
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
				if(chosenPackageValidity == null) {
					chosenPackageValidity = new PackageValidity();
					chosenPackageValidity.setName(nameField.getText());
					packageValidityService.savePackageValidity(chosenPackageValidity);
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Zapisano nową poprawność opakowania: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.PACKAGING);
				} else {
					packageValidityService.deletePackageValidity(chosenPackageValidity);
					packageValidityService.updatePackageValidity(chosenPackageValidity, nameField.getText());
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Edytowano poprawność opakowania: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.PACKAGING);
				}
			} catch(IOException e) {
				e.printStackTrace();
			} catch(Exception e) {
				errorMsg += "Poprawność opakowania o takiej nazwie znajduje się już w bazie.";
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
			packageValidityService.deletePackageValidity(chosenPackageValidity);
			new PopUp(AlertType.INFORMATION, "Sukces", "Usunięto", "Usunięto poprawność opakowania: " + nameField.getText());
			SceneManager.getInstance().setScene(SceneType.PACKAGING);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}