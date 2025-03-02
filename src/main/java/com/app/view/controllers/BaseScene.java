package com.app.view.controllers;

import java.io.IOException;

import org.springframework.stereotype.Controller;

import com.app.view.SceneManager;
import com.app.view.SceneType;

import javafx.fxml.FXML;

@Controller
public class BaseScene {
	@FXML
	public void handleProduct() {
		try {
			SceneManager.getInstance().setScene(SceneType.PRODUCTS);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void handleAppearance() {
		try {
			SceneManager.getInstance().setScene(SceneType.APPEARANCE);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void handleStructure() {
		try {
			SceneManager.getInstance().setScene(SceneType.STRUCTURE);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void handleTaste() {
		try {
			SceneManager.getInstance().setScene(SceneType.TASTE);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void handleSmell() {
		try {
			SceneManager.getInstance().setScene(SceneType.SMELL);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void handlePackaging() {
		try {
			SceneManager.getInstance().setScene(SceneType.PACKAGING);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void handleUsers() {
		try {
			SceneManager.getInstance().setScene(SceneType.USERS);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}