import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.*;

public class LoginPage {

    public static void show(Stage stage) {

        TextField email = new TextField();
        email.setPromptText("Email");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Button loginBtn = new Button("Login");
        Label msg = new Label();

        loginBtn.setOnAction(e -> {
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM users WHERE email=? AND password=?");

                ps.setString(1, email.getText());
                ps.setString(2, password.getText());

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String role = rs.getString("role");

                    if (role.equals("ADMIN")) {
                        AdminDashboard.show(stage);
                    } else {
                        StudentDashboard.show(stage, rs.getInt("id"));
                    }
                } else {
                    msg.setText("Invalid Credentials");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox root = new VBox(10, email, password, loginBtn, msg);
        root.setStyle("-fx-padding: 20");

        stage.setScene(new Scene(root, 300, 250));
        stage.setTitle("Smart Event Management System");
        stage.show();
    }
}