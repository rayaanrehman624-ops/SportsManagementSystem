package sportmanagementapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class GameManager {

    private ObservableList<String> games =
            FXCollections.observableArrayList();

    public GameManager() {

        games.addAll(
                "Football",
                "Cricket",
                "Basketball"
        );
    }

    public void addGame(String game) {

        games.add(game);
    }

    public void removeGame(String game) {

        games.remove(game);
    }

    public ObservableList<String> getGames() {

        return games;
    }
}