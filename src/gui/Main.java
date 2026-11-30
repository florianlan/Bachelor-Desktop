package gui;

import control.Server;
import data.Writer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("sample.fxml"));
        primaryStage.setTitle("Moose Desktop");
        Scene scene = new Scene(root, 600, 400);

        //left alt to show symbol and activate taps
        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ALT) {
                Controller.getInstance().keyAltPressed();
                event.consume();
            }
        });
        scene.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
            if (event.getCode() == KeyCode.ALT) {
                Controller.getInstance().keyAltReleased();
                event.consume();
            }
        });
        //losing focus is handled like releasing alt
        primaryStage.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) Controller.getInstance().keyAltReleased();
        });

        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.setFullScreen(true);
        primaryStage.setFullScreenExitKeyCombination(new KeyCodeCombination(KeyCode.C, KeyCombination.CONTROL_DOWN));
        primaryStage.show();
    }


    public static void main(String[] args) {
        try {
            Writer.getInstance().prepareCSV();
        } catch (IOException e) {
            e.printStackTrace();
        }

        Server.get().start();
        launch(args);

    }

    @Override
    public void stop() throws Exception {
        super.stop();
        Writer.getInstance().close();

    }
}
