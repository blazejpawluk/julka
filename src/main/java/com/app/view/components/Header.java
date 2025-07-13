package com.app.view.components;

import java.io.IOException;

import org.springframework.stereotype.Controller;

import com.app.App;
import com.app.storage.MassesStorage;
import com.app.view.SceneManager;
import com.app.view.SceneType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

@Controller
public class Header {
	@FXML
	private Button summaryButton;
	
	@FXML
	private Button baseButton;

	@FXML
	public void initialize() {
		if(App.userType.equals("T")) {
			summaryButton.setManaged(false);
			summaryButton.setVisible(false);
			
			baseButton.setManaged(false);
			baseButton.setVisible(false);
		}
	}

	@FXML
	public void summaryClicked() {
		try {
			SceneManager.getInstance().setScene(SceneType.SUMMARY);
			App.report = null;
			for (int i = 0; i < 10; i++) MassesStorage.values[i] = null;
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void reportClicked() {
		try {
			SceneManager.getInstance().setScene(SceneType.REPORT);
			App.report = null;
			for (int i = 0; i < 10; i++) MassesStorage.values[i] = null;
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void reportListClicked() {
		try {
			SceneManager.getInstance().setScene(SceneType.REPORT_LIST);
			App.report = null;
			for (int i = 0; i < 10; i++) MassesStorage.values[i] = null;
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void baseClicked() {
		try {
			SceneManager.getInstance().setScene(SceneType.BASE);
			App.report = null;
			for (int i = 0; i < 10; i++) MassesStorage.values[i] = null;
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void accountClicked() {
		try {
			SceneManager.getInstance().setScene(SceneType.ACCOUNT);
			App.report = null;
			for (int i = 0; i < 10; i++) MassesStorage.values[i] = null;
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void logOutClicked() {
		try {
			SceneManager.getInstance().setScene(SceneType.LOGIN);
			App.report = null;
			for (int i = 0; i < 10; i++) MassesStorage.values[i] = null;
			App.userId = null;
			App.userType = null;
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}