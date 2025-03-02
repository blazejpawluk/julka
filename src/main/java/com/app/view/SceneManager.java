package com.app.view;

import java.io.IOException;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

@Controller
public class SceneManager {
	private Stage stage;
	private static SceneManager sceneManager;
	private final ApplicationContext context;

	public SceneManager(ApplicationContext context) {
		this.context = context;
		sceneManager = this;
	}

	public static SceneManager getInstance() {
		return sceneManager;
	}
	
	public void initialize(Stage stage) {
		this.stage = stage;
	}
	
	public void setScene(SceneType sceneType) throws IOException {
		try {
			FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(sceneType.fxmlFile));
			loader.setControllerFactory(context::getBean);

			Scene scene = new Scene(loader.load());
			stage.setScene(scene);
			stage.setMinHeight(sceneType.minHeight);
			stage.setMinWidth(sceneType.minWidth);
			stage.setHeight(sceneType.minHeight);
			stage.setWidth(sceneType.minWidth);
			stage.setTitle(sceneType.stageName);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	public Stage getStage() {
		return stage;
	}
}