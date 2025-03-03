package com.app.view.controllers;

import org.springframework.stereotype.Controller;

import com.app.App;
import com.app.service.UserService;
import com.app.storage.SceneStorage;
import com.app.view.SceneManager;
import com.app.view.components.PopUp;

import javafx.fxml.FXML;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;

@Controller
public class ChangePasswordScene {
	private UserService userService;

	@FXML
	private PasswordField hiddenPrevPasswordField;

	@FXML
	private TextField visiblePrevPasswordField;

	@FXML
	private CheckBox togglePrevPasswordVisibility;

	@FXML
	private ImageView togglePrevPasswordVisibilityImage;

	@FXML
	private PasswordField hiddenNewPasswordField;

	@FXML
	private TextField visibleNewPasswordField;

	@FXML
	private CheckBox toggleNewPasswordVisibility;

	@FXML
	private ImageView toggleNewPasswordVisibilityImage;

	@FXML
	private Button changeButton;

	@FXML 
	private Label errorLabel;

	private final Image notVisibleImage = new Image(getClass().getResource("/images/eye_closed.png").toExternalForm());
	private final Image visibleImage = new Image(getClass().getResource("/images/eye_open.png").toExternalForm());

	public ChangePasswordScene(UserService userService) {
		this.userService = userService;
	}

	@FXML
	public void initialize() {
		hiddenPrevPasswordField.managedProperty().bind(togglePrevPasswordVisibility.selectedProperty().not());
		hiddenPrevPasswordField.visibleProperty().bind(togglePrevPasswordVisibility.selectedProperty().not());
		hiddenPrevPasswordField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
			if(keyEvent.getCode().equals(KeyCode.ENTER)) {
				changeButton.fire();
			}
		});

		visiblePrevPasswordField.managedProperty().bind(togglePrevPasswordVisibility.selectedProperty());
		visiblePrevPasswordField.visibleProperty().bind(togglePrevPasswordVisibility.selectedProperty());
		visiblePrevPasswordField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
			if(keyEvent.getCode().equals(KeyCode.ENTER)) {
				changeButton.fire();
			}
		});
		visiblePrevPasswordField.textProperty().bindBidirectional(hiddenPrevPasswordField.textProperty());

		togglePrevPasswordVisibility.setFocusTraversable(false);
		togglePrevPasswordVisibilityImage.setImage(notVisibleImage);

		hiddenNewPasswordField.managedProperty().bind(toggleNewPasswordVisibility.selectedProperty().not());
		hiddenNewPasswordField.visibleProperty().bind(toggleNewPasswordVisibility.selectedProperty().not());
		hiddenNewPasswordField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
			if(keyEvent.getCode().equals(KeyCode.ENTER)) {
				changeButton.fire();
			}
		});

		visibleNewPasswordField.managedProperty().bind(toggleNewPasswordVisibility.selectedProperty());
		visibleNewPasswordField.visibleProperty().bind(toggleNewPasswordVisibility.selectedProperty());
		visibleNewPasswordField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
			if(keyEvent.getCode().equals(KeyCode.ENTER)) {
				changeButton.fire();
			}
		});
		visibleNewPasswordField.textProperty().bindBidirectional(hiddenNewPasswordField.textProperty());

		toggleNewPasswordVisibility.setFocusTraversable(false);
		toggleNewPasswordVisibilityImage.setImage(notVisibleImage);

		errorLabel.setVisible(false);
	}

	@FXML
	public void prevPasswordVisibilityToggled() {
		if(togglePrevPasswordVisibility.isSelected()) {
			togglePrevPasswordVisibilityImage.setImage(visibleImage);
		} else {
			togglePrevPasswordVisibilityImage.setImage(notVisibleImage);
		}
	}

	@FXML
	public void newPasswordVisibilityToggled() {
		if(toggleNewPasswordVisibility.isSelected()) {
			toggleNewPasswordVisibilityImage.setImage(visibleImage);
		} else {
			toggleNewPasswordVisibilityImage.setImage(notVisibleImage);
		}
	}

	@FXML
	public void handleChange() {
		try {
			userService.changePassword(App.userId, hiddenPrevPasswordField.getText(), hiddenNewPasswordField.getText());
			new PopUp(AlertType.INFORMATION, "Sukces", "Zmieniono hasło", "Hasło zostało poprawnie zmienione");
			SceneManager.getInstance().getStage().setScene(SceneStorage.accountScene);
		} catch(IllegalArgumentException e) {
			errorLabel.setText("niepoprawne hasło");
			errorLabel.setVisible(true);
		}
	}

	@FXML
	public void handleReturn() {
		SceneManager.getInstance().getStage().setScene(SceneStorage.accountScene);
	}
}