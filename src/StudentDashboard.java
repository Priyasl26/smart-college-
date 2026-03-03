import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.*;

public class StudentDashboard {

    public static void show(Stage stage, int userId) {

        ListView<String> list = new ListView<>();
        Button registerBtn = new Button("Register");
        Label msg = new Label();

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM events");

            while (rs.next()) {
                list.getItems().add(
                        rs.getInt("id") + " - " +
                                rs.getString("title") + " - " +
                                rs.getString("date"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        registerBtn.setOnAction(e -> {
            try {
                String selected = list.getSelectionModel().getSelectedItem();
                if (selected == null) return;

                int eventId = Integer.parseInt(selected.split(" - ")[0]);

                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO registrations(user_id,event_id) VALUES(?,?)");

                ps.setInt(1, userId);
                ps.setInt(2, eventId);
                ps.executeUpdate();

                msg.setText("Registered Successfully!");

            } catch (Exception ex) {
                msg.setText("Already Registered!");
            }
        });

        VBox root = new VBox(10, list, registerBtn, msg);
        root.setStyle("-fx-padding: 20");

        stage.setScene(new Scene(root, 500, 400));
    }
}