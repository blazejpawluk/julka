package com.app.view.controllers;

import java.io.IOException;

import org.springframework.stereotype.Controller;

import com.app.App;
import com.app.model.User;
import com.app.service.UserService;
import com.app.storage.SceneStorage;
import com.app.view.SceneManager;
import com.app.view.SceneType;
import com.app.view.components.PopUp;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

@Controller
public class AccountScene {
	private UserService userService;

	@FXML
	private TextField loginField;

	@FXML
	private TextField nameField;

	@FXML
	private TextField surnameField;

	@FXML
	private Button saveChangesButton;

	@FXML
	private Label errorLabel;

	private User user;

	public AccountScene (UserService userService) {
		this.userService = userService;
	}

	@FXML
	public void initialize() {
		SceneStorage.accountScene = null;

		if(App.userType.equals("T")) {
			loginField.setEditable(false);
			nameField.setEditable(false);
			surnameField.setEditable(false);
			saveChangesButton.setVisible(false);
		}

		loginField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
		});

		nameField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
		});

		surnameField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
		});

		user = userService.findById(App.userId);
		loginField.setText(user.getLogin());
		nameField.setText(user.getName());
		surnameField.setText(user.getSurname());

		errorLabel.setVisible(false);

		Platform.runLater(() -> {
			SceneStorage.accountScene = errorLabel.getScene();
		});
	}

	@FXML
	public void handlePasswordChange() {
		try {
			SceneManager.getInstance().setScene(SceneType.CHANGE_PASSWORD);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void handleSaveChanges() {
		try {
			String errorMsg = "";

			if(loginField.getText() == null || loginField.getText().equals("")) {
				errorMsg += "Pole login nie może być puste";
			}
			if(nameField.getText() == null || nameField.getText().equals("")) {
				errorMsg += "Pole imię nie może być puste";
			}
			if(surnameField.getText() == null || surnameField.getText().equals("")) {
				errorMsg += "Pole nazwisko nie może być puste";
			}

			if(errorMsg.equals("")) {
				userService.updateUser(App.userId, loginField.getText(), nameField.getText(), surnameField.getText());
				new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Zapisano zmiany na koncie");
			} else {
				errorLabel.setVisible(true);
				errorLabel.setText(errorMsg);
			}
		} catch(Exception e) {
			errorLabel.setVisible(true);
			errorLabel.setText("Istnieje już użytkownik o takim loginie");
		}
	}
}