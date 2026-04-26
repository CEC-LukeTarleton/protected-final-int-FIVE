package com.techhelp;

import java.io.IOException;
import java.net.URL;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        // Load inital FXML file - Login Screen
        Parent root = loadFXML("login");
        // Set window size
        scene = new Scene(root, 1920, 1080);
        // Apply CSS
        applyStyle(scene);

        stage.setTitle("TechHelp Prototype v1.0");
        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        URL url = App.class.getResource(fxml + ".fxml");

        if (url == null) {
            throw new IOException("Cannot find FXML file: " + fxml + ".fxml");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(url);
        return fxmlLoader.load();
    }

    /**
     * Helper Method to apply Style.CSS
     *
     * @param scene
     */
    private void applyStyle(Scene scene) {
        URL cssUrl = App.class.getResource("style.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        } else {
            System.out.println("Warning: Style.css not fount.)");
        }
    }

        public static void main(String[] args) {
            launch();
        }
    }