import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.*;

public class AdminDashboard {

    public static void show(Stage stage) {

        TextField title = new TextField();
        title.setPromptText("Event Title");

        TextField date = new TextField();
        date.setPromptText("Date");

        TextField venue = new TextField();
        venue.setPromptText("Venue");

        Button addBtn = new Button("Add Event");
        Label msg = new Label();

        addBtn.setOnAction(e -> {
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO events(title,date,venue) VALUES(?,?,?)");

                ps.setString(1, title.getText());
                ps.setString(2, date.getText());
                ps.setString(3, venue.getText());

                ps.executeUpdate();
                msg.setText("Event Added Successfully!");

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox root = new VBox(10, title, date, venue, addBtn, msg);
        root.setStyle("-fx-padding: 20");

        stage.setScene(new Scene(root, 400, 300));
    }
}