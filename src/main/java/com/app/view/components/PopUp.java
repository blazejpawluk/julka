package com.app.view.components;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;

public class PopUp {
	private Alert popUp;

	private final ButtonType confirmButton = new ButtonType("Rozumiem", ButtonData.OK_DONE);
	private final ButtonType cancelButton = new ButtonType("Anuluj", ButtonData.CANCEL_CLOSE);

	public PopUp(AlertType type, String title, String header, String content) {
		popUp = new Alert(type);
		popUp.setTitle(title);
		popUp.setHeaderText(header);
		popUp.setContentText(content);

		if(type.equals(AlertType.CONFIRMATION)) {
			popUp.getButtonTypes().setAll(confirmButton, cancelButton);
		}

		DialogPane dialogPane = popUp.getDialogPane();
		dialogPane.getStyleClass().add("pop-up");
		dialogPane.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
		dialogPane.setGraphic(null);

		popUp.showAndWait();
	}

	public boolean getResult() {
		return popUp.getResult().equals(confirmButton);
	}
}