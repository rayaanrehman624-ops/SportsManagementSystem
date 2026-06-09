package sportmanagementapp;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class AddFacultyPage {

    private VBox root = new VBox(15);

    public AddFacultyPage() {

        root.setPadding(new Insets(20));

        TextField name = new TextField();
        name.setPromptText("Faculty Name");

        TextField dept = new TextField();
        dept.setPromptText("Department");

        TextField email = new TextField();
        email.setPromptText("Email");

        Button save = new Button("Save");

        TextArea output = new TextArea();

        save.setOnAction(e -> {

            String data =
                    "Name: " + name.getText()
                    + "\nDept: " + dept.getText()
                    + "\nEmail: " + email.getText()
                    + "\n----------------";

            FileStorage.saveData("faculty.txt", data);

            output.setText("Saved!");
        });

        root.getChildren().addAll(name, dept, email, save, output);
    }

    public Parent getView() {
        return root;
    }
}