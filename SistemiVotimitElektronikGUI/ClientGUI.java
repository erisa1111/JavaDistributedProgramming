package SistemiVotimitElektronikGUI;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientGUI extends Application {
    @Override
    public void start(Stage primaryStage) {
        Label titleLabel = new Label("Jeni duke votuar për zgjedhjet e vitit 2025");

        TextField emriField = new TextField();
        emriField.setPromptText("Emri");

        TextField mbiemriField = new TextField();
        mbiemriField.setPromptText("Mbiemri");

        TextField personalField = new TextField();
        personalField.setPromptText("Numri Personal");
        
        
        // drop down per qytete
        ComboBox<String> qytetiCombo = new ComboBox<>();
        qytetiCombo.setPromptText("Zgjedhni qytetin");
        qytetiCombo.getItems().addAll(
            "Prishtinë", "Prizren", "Pejë", "Ferizaj", "Gjakovë", "Gjilan", "Mitrovicë",
            "Vushtrri", "Suharekë", "Podujevë", "Fushë Kosovë", "Drenas", "Deçan", "Istog",
            "Rahovec", "Malishevë", "Kamenicë", "Viti", "Skenderaj", "Lipjan", "Obiliq",
            "Dragash", "Klinë", "Kaçanik", "Shtime", "Shtërpcë", "Novobërdë", "Han i Elezit",
            "Mamusha", "Graçanicë", "Ranillug", "Kllokot", "Partesh", "Leposaviq", "Zveçan",
            "Zubin Potok", "Mitrovica e Veriut"
        );
        // drop down per partite
        ComboBox<String> partyCombo = new ComboBox<>();
        partyCombo.setPromptText("Zgjedhni partinë");
        partyCombo.getItems().addAll("A", "B", "C", "D");

        Button voteBtn = new Button("Dërgo votën");
        // i merr vlerat qe i nevojiten kur kikohet butoni per me dergu voten
        voteBtn.setOnAction(e -> {
            String emri = emriField.getText();
            String mbiemri = mbiemriField.getText();
            String numriPersonal = personalField.getText();
            String qyteti = qytetiCombo.getValue();
            String partia = partyCombo.getValue();
            // nese njana prej fields jet pa u mbush athere duhet me jep ni warning per userin
            if (emri.isEmpty() || mbiemri.isEmpty() || numriPersonal.isEmpty() || qyteti == null || partia == null) {
                showAlert("Gabim", "Ju lutem plotësoni të gjitha fushat.");
                return;
            }
            // e inicializojme nje socket per me u lidh me serverin 
            // me ni port te caktum
            try (
                Socket socket = new Socket("10.11.109.97", 8027);
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream())
            ) {
            	// e krijojm objektin votuesi qe i mer emrin mbiemrin nr personal qytetin dhe partine 
            	// qka i ka jep si inpute ne fields
                Votuesi votuesi = new Votuesi(emri, mbiemri, numriPersonal, qyteti, partia);
                // ja dergon serverit si objekt
                out.writeObject(votuesi);
                
                //pergjigja nga serveri qe thot se u dergu vota me sukses
                Object response = in.readObject();
                
                if (response instanceof String) {
                	// kthehet ne string pergjigja nga serveri dhe 
                	// i jepet ni mesazh klientit qe u dergu vota
                    String message = (String) response;
                    showInfo("Rezultat", message);

                    // i fhijme te gjitha inputet qe i ka jep useri 
                    emriField.clear();
                    mbiemriField.clear();
                    personalField.clear();
                    //qetu nuk e di pse spo bon me u ba apet set Zgjidhni qytetin ose Zgjedhni partine
                    qytetiCombo.getSelectionModel().clearSelection();
                    //qytetiCombo.setValue(null);
                    qytetiCombo.setPromptText("Zgjedhni qytetin");

                    partyCombo.getSelectionModel().clearSelection();
                    //partyCombo.setValue(null);
                    partyCombo.setPromptText("Zgjedhni partinë");
                }
            } catch (Exception ex) {
                showAlert("Gabim", "Dështoi dërgimi i votës: " + ex.getMessage());
            }
        });

        VBox layout = new VBox(10, titleLabel, emriField, mbiemriField, personalField, qytetiCombo, partyCombo, voteBtn);
        layout.setPadding(new Insets(20));
        primaryStage.setScene(new Scene(layout, 350, 400));
        primaryStage.setTitle("Voto 2025");
        primaryStage.show();
    }

    // dy metoda qe nevojiten per me e informu userin ose si warning nese diqka shkon keq
    
    // perdoret te info kur dergohet vota
    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
   // perdoret te catch
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    
    //startohet
    public static void main(String[] args) {
        launch(args);
    }
}
