package sportmanagementapp;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LoginPage {

    private BorderPane root =
            new BorderPane();

    public LoginPage(Stage stage) {

        // ================= LEFT IMAGE SECTION =================

    	Image image =
    	        new Image(
    	                getClass()
    	                .getResourceAsStream(
    	                        "/sportmanagementapp/images/sports.jpg"
    	                )
    	        );
        ImageView imageView =
                new ImageView(image);

        imageView.setFitWidth(650);
        imageView.setFitHeight(700);

        // ================= RIGHT LOGIN SECTION =================

        VBox loginBox =
                new VBox(20);

        loginBox.setAlignment(Pos.CENTER);

        loginBox.setPadding(
                new Insets(40)
        );

        loginBox.setStyle(

                "-fx-background-color: white;"
        );

        Label uniName =
                new Label(
                        "IQRA UNIVERSITY SPORTS WEEK"
                );

        uniName.setStyle(

                "-fx-font-size: 28px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #008B8B;"
        );

        Label title =
                new Label(
                        "SPORTS MANAGEMENT LOGIN"
                );

        title.setStyle(

                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        TextField usernameField =
                new TextField();

        usernameField.setPromptText(
                "Enter Username"
        );

        PasswordField passwordField =
                new PasswordField();

        passwordField.setPromptText(
                "Enter Password"
        );

        ComboBox<String> roleBox =
                new ComboBox<>();

        roleBox.getItems().addAll(
                "Admin",
                "Student"
        );

        roleBox.setPromptText(
                "Select Role"
        );

        Button loginBtn =
                new Button("LOGIN");

        loginBtn.setPrefWidth(250);

        loginBtn.setStyle(

                "-fx-background-color: #20B2AA;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;"
        );

        Label message =
                new Label();

        // ================= LOGIN ACTION =================

        loginBtn.setOnAction(e -> {

            String username =
                    usernameField.getText();

            String password =
                    passwordField.getText();

            String role =
                    roleBox.getValue();

            // ADMIN LOGIN

            if(role != null &&
               role.equals("Admin") &&

               username.equals("admin") &&
               password.equals("admin123")) {

                Dashboard dashboard =
                        new Dashboard(stage, true);

                Scene scene =
                        new Scene(
                                dashboard.getView(),
                                1400,
                                800
                        );

                scene.getStylesheets().add(

                        getClass()
                        .getResource("style.css")
                        .toExternalForm()
                );

                stage.setScene(scene);
            }

            // STUDENT LOGIN

            else if(role != null &&
                    role.equals("Student"))
            {

                Dashboard dashboard =
                        new Dashboard(stage, false);

                Scene scene =
                        new Scene(
                                dashboard.getView(),
                                1400,
                                800
                        );

                scene.getStylesheets().add(

                        getClass()
                        .getResource("style.css")
                        .toExternalForm()
                );

                stage.setScene(scene);
            }

            else {

                message.setText(
                        "Invalid Login Credentials!"
                );
            }
        });

        loginBox.getChildren().addAll(

                uniName,
                title,
                usernameField,
                passwordField,
                roleBox,
                loginBtn,
                message
        );

        // ================= ROOT =================

        root.setLeft(imageView);

        root.setCenter(loginBox);
    }

    public Parent getView() {

        return root;
    }
}