package sportmanagementapp;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class GameDashboard {

    private VBox root = new VBox(15);

    private GameManager manager = new GameManager();

    public GameDashboard() {

        root.setPadding(new Insets(20));

        Label title = new Label("GAME MANAGEMENT");

        // INPUT FIELDS
        TextField gameField = new TextField();
        gameField.setPromptText("Enter Game Name");

        TextField coachField = new TextField();
        coachField.setPromptText("Enter Coach Name");

        // BUTTONS
        Button addBtn = new Button("Add Game");
        Button removeBtn = new Button("Remove Game");

        // LIST
        ListView<String> gameList = new ListView<>();
        gameList.setItems(manager.getGames());

        // ================= ADD GAME =================
        addBtn.setOnAction(e -> {

            String game = gameField.getText();
            String coach = coachField.getText();

            if (game.isEmpty() || coach.isEmpty()) {
                return;
            }

            String entry = game + " | Coach: " + coach;

            manager.addGame(entry);

            String data =
                    "Game: " + game +
                    "\nCoach: " + coach +
                    "\n-------------------";

            FileStorage.saveData("games.txt", data);

            gameField.clear();
            coachField.clear();
        });

        // ================= REMOVE GAME =================
        removeBtn.setOnAction(e -> {

            String selected =
                    gameList.getSelectionModel().getSelectedItem();

            if (selected != null) {
                manager.removeGame(selected);
            }
        });

        // UI
        root.getChildren().addAll(
                title,
                gameField,
                coachField,
                addBtn,
                removeBtn,
                gameList
        );
    }

    public Parent getView() {
        return root;
    }
}
