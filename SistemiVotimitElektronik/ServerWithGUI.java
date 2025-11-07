package SistemiVotimitElektronik;


import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;

public class ServerWithGUI extends Application {

    private ObservableMap<String, IntegerProperty> voteResults;
    private final String[] parties = {"A", "B", "C", "D"};

    @Override
    public void start(Stage primaryStage) {
        voteResults = FXCollections.observableHashMap();

        VBox vbox = new VBox(10);
        vbox.setStyle("-fx-padding: 20");

        // Initialize vote counts and labels with proper binding
        for (String party : parties) {
            IntegerProperty votes = new SimpleIntegerProperty(0);
            voteResults.put(party, votes);

            Label label = new Label();
            label.textProperty().bind(Bindings.createStringBinding(
                () -> "Partia " + party + ": " + votes.get() + " vota",
                votes
            ));
            vbox.getChildren().add(label);
        }

        Scene scene = new Scene(vbox, 300, 200);
        primaryStage.setTitle("Rezultatet e Votimit (Server GUI)");
        primaryStage.setScene(scene);
        primaryStage.show();

        new Thread(this::runServer).start();
    }

    private void runServer() {
        int port = 8031;  // Match client port
        ConcurrentHashMap<String, String> userVotes = new ConcurrentHashMap<>();

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveri po pret votues ne portin " + port + "...");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Klient i ri u lidh: " + socket);

                new Thread(() -> {
                    try (ObjectInputStream input = new ObjectInputStream(socket.getInputStream())) {
                        // Only read one vote per client connection as your client sends only one object per connection
                        Object obj = input.readObject();
                        if (obj instanceof Votuesi) {
                            Votuesi votuesi = (Votuesi) obj;
                            String username = votuesi.getUsername();
                            String party = votuesi.getPartia();

                            // You can track user votes if needed
                            userVotes.put(username, party);

                            // Update votes on JavaFX Application thread
                            Platform.runLater(() -> {
                                IntegerProperty count = voteResults.get(party);
                                if (count != null) {
                                    count.set(count.get() + 1);
                                }
                            });

                            System.out.println("U pranua vota nga " + username + " per partine " + party);
                        }
                    } catch (Exception e) {
                        System.err.println("Gabim me klientin: " + e.getMessage());
                    }
                }).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
