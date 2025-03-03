package com.app.view.controllers;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;

import com.app.model.User;
import com.app.service.UserService;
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
public class UserScene {
	private UserService userService;

	@FXML
	private ComboBox<String> userComboBox;

	@FXML
	private TextField nameField;

	@FXML
	private TextField surnameField;

	@FXML
	private TextField loginField;

	@FXML
	private ComboBox<String> typeComboBox;

	@FXML
	private Button saveButton;

	@FXML
	private Button deleteButton;

	@FXML
	private Label errorLabel;

	private User chosenUser;

	public UserScene(UserService userService) {
		this.userService = userService;
	}

	@FXML
	public void initialize() {
		Map<String, User> users = new HashMap<>();
		ObservableList<User> userList = FXCollections.observableArrayList(userService.findAll());
		ObservableList<String> userValues = FXCollections.observableArrayList();

		for(User user : userList) {
			userValues.add(user.getName() + " " + user.getSurname());
			users.put(user.getName() + " " + user.getSurname(), user);
		}

		userValues.add("dodaj");
		userComboBox.setItems(userValues);
		userComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(userValues.contains(newValue)) {
				if(newValue.equals("dodaj")) {
					nameField.setEditable(true);
					surnameField.setEditable(true);
					loginField.setEditable(true);
					typeComboBox.setDisable(false);

					chosenUser = null;

					nameField.setText("");
					surnameField.setText("");
					loginField.setText("");
					
					saveButton.setVisible(true);
					deleteButton.setVisible(false);
				} else {
					chosenUser = users.get(newValue);

					if(chosenUser.getType().equals("T")) {
						nameField.setEditable(true);
						surnameField.setEditable(true);
						loginField.setEditable(true);
						typeComboBox.setDisable(false);
						saveButton.setVisible(true);
						deleteButton.setVisible(true);
					} else {
						nameField.setEditable(false);
						surnameField.setEditable(false);
						loginField.setEditable(false);
						typeComboBox.setDisable(true);
						saveButton.setVisible(false);
						deleteButton.setVisible(false);
					}

					nameField.setText(chosenUser.getName());
					surnameField.setText(chosenUser.getSurname());
					loginField.setText(chosenUser.getLogin());
					typeComboBox.setValue(chosenUser.getType().equals("A") ? "Admin" : "Technolog");
				}
			}

			errorLabel.setVisible(false);
		});

		nameField.setEditable(false);
		nameField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
		});

		surnameField.setEditable(false);
		surnameField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
		});

		loginField.setEditable(false);
		loginField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
		});

		typeComboBox.setItems(FXCollections.observableArrayList("Technolog",  "Admin"));
		typeComboBox.setEditable(false);
		typeComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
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
				if(chosenUser == null) {
					chosenUser = new User();
					chosenUser.setName(nameField.getText());
					chosenUser.setSurname(surnameField.getText());
					chosenUser.setLogin(loginField.getText());
					chosenUser.setPassword("password");
					chosenUser.setType(typeComboBox.getValue().equals("Admin") ? "A" : "T");
					userService.saveUser(chosenUser);
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Zapisano nowego pracownika: " + nameField.getText() + " " + surnameField.getText() + "\n nowe hasło: password, zmień je po zalogowaniu na nowe konto z zakładce konto.");
					SceneManager.getInstance().setScene(SceneType.USERS);
				} else {
					userService.updateUserData(chosenUser, nameField.getText(), surnameField.getText(), loginField.getText(), "" + typeComboBox.getValue().charAt(0));
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Edytowano pracownika: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.USERS);
				}
			} catch(IOException e) {
				e.printStackTrace();
			} catch(Exception e) {
				errorMsg += "Pracownik o takim loginie znajduje się już w bazie.";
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
			userService.deleteUser(chosenUser);
			new PopUp(AlertType.INFORMATION, "Sukces", "Usunięto", "Usunięto pracownika: " + nameField.getText());
			SceneManager.getInstance().setScene(SceneType.USERS);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}