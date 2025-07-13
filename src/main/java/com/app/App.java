package com.app;

import java.io.IOException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationContext;

import com.app.model.Report;
import com.app.view.SceneManager;
import com.app.view.SceneType;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class App extends Application {
    private ApplicationContext context;

    public static Long userId;
    public static String userType;
    public static Report report;

    @Override
    public void init() {
        context = new SpringApplicationBuilder(DBApp.class).run();
    }

    @Override
    public void start(Stage stage) throws IOException {
        SceneManager sceneManager = context.getBean(SceneManager.class);
        sceneManager.initialize(stage);
		sceneManager.setScene(SceneType.LOGIN);

        stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/icon.png")));
        stage.show();
    }

    @Override
    public void stop() throws Exception {
        super.stop();
        SpringApplication.exit(context);
    }

    public static void main(String[] args) {
        launch(args);
    }
}