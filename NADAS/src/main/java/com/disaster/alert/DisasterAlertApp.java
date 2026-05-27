package com.disaster.alert;

import com.disaster.alert.db.DatabaseManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DisasterAlertApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Initialise DB on startup (creates nadas.db and tables if missing)
        // ADD THESE 3 LINES — forces WebView to use system network stack
        System.setProperty("sun.net.http.allowRestrictedHeaders", "true");
        System.setProperty("java.net.useSystemProxies", "true");
        System.setProperty("javafx.userAgentStylesheetUrl", "MODENA");

        DatabaseManager.getInstance();

        Parent root = FXMLLoader.load(getClass().getResource("/fxml/Login.fxml"));
        Scene scene = new Scene(root, 1200, 700);
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());

        primaryStage.setTitle("NADAS - Natural & Artificial Disaster Alert System");
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.show();
    }

    @Override
    public void stop() {
        DatabaseManager.getInstance().close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}