package SistemiVotimitElektronikGUI;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ServerGUI extends Application {
	// i rujm me ni map string and integer resultatet e votimeve 

	 private final Map<String, IntegerProperty> voteResults = new ConcurrentHashMap<>();
	    private final String[] parties = {"A", "B", "C", "D"};

	    // i rujm kush ka votu (numri personal edhe partia)
	    private final ConcurrentHashMap<String, String> userVotes = new ConcurrentHashMap<>();

	    @Override
	    public void start(Stage primaryStage) {
	        VBox vbox = new VBox(10);
	        vbox.setStyle("-fx-padding: 20");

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
	        primaryStage.setTitle("Rezultatet e Votimit (Server)");
	        primaryStage.setScene(scene);
	        primaryStage.show();

	        new Thread(this::runServer).start();
	    }

	    private void runServer() {
	        try (ServerSocket serverSocket = new ServerSocket(8027)) {
	            System.out.println("Serveri u startua në portin 8026...");

	            while (true) {
	                Socket socket = serverSocket.accept();

	                new Thread(() -> {
	                    try (
	                        ObjectInputStream input = new ObjectInputStream(socket.getInputStream());
	                        ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())
	                    ) {
	                        Object obj = input.readObject();
	                        if (obj instanceof Votuesi) {
	                            Votuesi votuesi = (Votuesi) obj;
	                            String numriPersonal = votuesi.getNumriPersonal();
	                            String party = votuesi.getPartia();

	                            if (userVotes.containsKey(numriPersonal)) {
	                                String message = "Ky numër personal ka votuar më parë!";
	                                output.writeObject(message);
	                                System.out.println("Numri personal " + numriPersonal + " ka votuar më parë.");
	                                return;
	                            }

	                            userVotes.put(numriPersonal, party);
	                            Platform.runLater(() -> {
	                                if (voteResults.containsKey(party)) {
	                                    voteResults.get(party).set(voteResults.get(party).get() + 1);
	                                }
	                            });

	                            String successMessage = "Vota u pranua me sukses!";
	                            output.writeObject(successMessage);
	                            System.out.println("Vota pranuar nga " + votuesi.getEmri() + " për partinë " + party);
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