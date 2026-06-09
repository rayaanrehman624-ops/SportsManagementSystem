package sportmanagementapp;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import java.time.LocalDate;

public class AddEventPage {

    private VBox root = new VBox(15);

    public AddEventPage() {

        root.setPadding(new Insets(20));

        Label title = new Label("ADD EVENT");

        TextField eventName = new TextField();
        eventName.setPromptText("Event Name");

        DatePicker datePicker = new DatePicker();

        Button save = new Button("Save Event");

        TextArea output = new TextArea();

        save.setOnAction(e -> {

            LocalDate date = datePicker.getValue(); // ✅ correct

            if (eventName.getText().isEmpty() || date == null) {
                output.setText("Fill all fields!");
                return;
            }

            String data =
                    "Event: " + eventName.getText()
                    + "\nDate: " + date
                    + "\n----------------";

            FileStorage.saveData("events.txt", data);

            output.setText("Event Saved!");
        });

        root.getChildren().addAll(title, eventName, datePicker, save, output);
    }

    public Parent getView() {
        return root;
    }
}