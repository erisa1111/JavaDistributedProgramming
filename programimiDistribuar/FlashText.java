package programimiDistribuar;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class FlashText extends Application {
    private String text = ""; // Variable to hold the text to display

    @Override // Override the start method in the Application class
    public void start(Stage primaryStage) {
        StackPane pane = new StackPane(); // Create a pane
        Label lblText = new Label("Programming is fun"); // Create a label with initial text
        pane.getChildren().add(lblText); // Add the label to the pane

        // Create a new thread to change the label text
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    while (true) {
                        // Alternate the text between empty and "Welcome"
                        if (lblText.getText().trim().length() == 0)
                            text = "Welcome"; // Set text to "Welcome" if empty
                        else
                            text = ""; // Set text to empty if it has content

                        // Update the text on the JavaFX Application thread
//                        Platform.runLater(new Runnable() {
//                            @Override
//                            public void run() {
//                                lblText.setText(text); // Update the label text
//                            }
//                        });
                        Platform.runLater(() -> lblText.setText(text));

                        // Sleep for 200 milliseconds to create flashing effect
                        Thread.sleep(200);
                    }
                } catch (InterruptedException ex) {
                    // Handle interruption exception
                }
            }
        }).start();

        // Set up the stage
        Scene scene = new Scene(pane, 300, 200); // Create a scene with a pane
        primaryStage.setTitle("Flash Text Example"); // Set the stage title
        primaryStage.setScene(scene); // Set the scene
        primaryStage.show(); // Show the stage
    }

    public static void main(String[] args) {
        launch(args); // Launch the JavaFX application
    }
}
