package sportmanagementapp;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class StudentDashboard {

    private VBox root = new VBox(15);

    public StudentDashboard() {

        root.setPadding(new Insets(20));

        Label title = new Label("STUDENT REGISTRATION");

        TextField name = new TextField();
        name.setPromptText("Name");

        TextField reg = new TextField();
        reg.setPromptText("Reg No");

        ComboBox<String> game = new ComboBox<>();
        game.getItems().addAll("Football", "Cricket", "Basketball");

        Button save = new Button("Register");

        TextArea output = new TextArea();

        save.setOnAction(e -> {

            if (name.getText().isEmpty() || reg.getText().isEmpty() || game.getValue() == null) {
                output.setText("Fill all fields!");
                return;
            }

            String data =
                    "Name: " + name.getText()
                    + "\nReg: " + reg.getText()
                    + "\nGame: " + game.getValue()
                    + "\n----------------";

            FileStorage.saveData("students.txt", data);

            output.setText("Saved!");
        });

        root.getChildren().addAll(title, name, reg, game, save, output);
    }

    public Parent getView() {
        return root;
    }
}