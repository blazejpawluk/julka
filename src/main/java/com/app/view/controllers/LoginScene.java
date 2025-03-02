package com.app.view.controllers;

import java.io.IOException;

import org.springframework.stereotype.Controller;

import com.app.App;
import com.app.service.UserService;
import com.app.view.SceneManager;
import com.app.view.SceneType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;

@Controller
public class LoginScene {
	private UserService userService;

	@FXML
	private TextField loginField;

	@FXML
	private PasswordField hiddenPasswordField;

	@FXML
	private TextField visiblePasswordField;

	@FXML
	private CheckBox togglePasswordVisibility;

	@FXML
	private ImageView togglePasswordVisibilityImage;

	@FXML
	private Button loginButton;

	@FXML
	private Label errorLabel;

	private final Image notVisibleImage = new Image(getClass().getResource("/images/eye_closed.png").toExternalForm());
	private final Image visibleImage = new Image(getClass().getResource("/images/eye_open.png").toExternalForm());

	public LoginScene(UserService userService) {
		this.userService = userService;
	}

	@FXML
	public void initialize() {
		loginField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
			if(keyEvent.getCode().equals(KeyCode.ENTER)) {
				loginButton.fire();
			}
		});

		hiddenPasswordField.managedProperty().bind(togglePasswordVisibility.selectedProperty().not());
		hiddenPasswordField.visibleProperty().bind(togglePasswordVisibility.selectedProperty().not());
		hiddenPasswordField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
			if(keyEvent.getCode().equals(KeyCode.ENTER)) {
				loginButton.fire();
			}
		});

		visiblePasswordField.managedProperty().bind(togglePasswordVisibility.selectedProperty());
		visiblePasswordField.visibleProperty().bind(togglePasswordVisibility.selectedProperty());
		visiblePasswordField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
			if(keyEvent.getCode().equals(KeyCode.ENTER)) {
				loginButton.fire();
			}
		});
		visiblePasswordField.textProperty().bindBidirectional(hiddenPasswordField.textProperty());

		togglePasswordVisibility.setFocusTraversable(false);
		togglePasswordVisibilityImage.setImage(notVisibleImage);

		errorLabel.setVisible(false);
	}

	@FXML
	public void passwordVisibilityToggled() {
		if(togglePasswordVisibility.isSelected()) {
			togglePasswordVisibilityImage.setImage(visibleImage);
		} else {
			togglePasswordVisibilityImage.setImage(notVisibleImage);
		}
	}

	@FXML
	public void handleLogIn() {
		Long userId = userService.authenticateUser(loginField.getText(), hiddenPasswordField.getText());
		if(userId != null) {
			App.userId = userId;
			App.userType = userService.findById(userId).getType();
			try {
				SceneManager.getInstance().setScene(SceneType.REPORT);
			} catch(IOException e) {
				e.printStackTrace();
			}
		} else {
			errorLabel.setText("logowanie nieudane");
			errorLabel.setVisible(true);
		}
	}
}