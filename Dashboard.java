package sportmanagementapp;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Dashboard {

    private BorderPane root = new BorderPane();

    public Dashboard(Stage stage, boolean isAdmin) {

        // ================= TOP BAR =================

        Label heading =
                new Label("SPORTS MANAGEMENT DASHBOARD");

        heading.getStyleClass()
                .add("dashboard-title");

        HBox topBar =
                new HBox(heading);

        topBar.setPadding(
                new Insets(20)
        );

        topBar.getStyleClass()
                .add("top-bar");

        // ================= SIDE MENU =================

        VBox menu =
                new VBox(20);

        menu.setPadding(
                new Insets(20)
        );

        menu.getStyleClass()
                .add("side-menu");

        // ================= BUTTONS =================

        Button dashboardBtn =
                new Button("Dashboard Home");

        Button gamesBtn =
                new Button("Games Section");

        Button manageGamesBtn =
                new Button("Manage Games");

        Button studentBtn =
                new Button("Student Registration");

        Button eventsBtn =
                new Button("Sports Events");

        Button facultyBtn =
                new Button("Sports Faculty");

        Button addEventBtn =
                new Button("Add Event");

        Button addFacultyBtn =
                new Button("Add Faculty");

        Button chartBtn =
                new Button("Analytics Charts");

        Button logoutBtn =
                new Button("Logout");

        // ================= BUTTON WIDTH =================

        dashboardBtn.setMaxWidth(Double.MAX_VALUE);
        gamesBtn.setMaxWidth(Double.MAX_VALUE);
        manageGamesBtn.setMaxWidth(Double.MAX_VALUE);
        studentBtn.setMaxWidth(Double.MAX_VALUE);
        eventsBtn.setMaxWidth(Double.MAX_VALUE);
        facultyBtn.setMaxWidth(Double.MAX_VALUE);
        addEventBtn.setMaxWidth(Double.MAX_VALUE);
        addFacultyBtn.setMaxWidth(Double.MAX_VALUE);
        chartBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setMaxWidth(Double.MAX_VALUE);

        // ================= ADMIN ACCESS =================

        if(isAdmin) {

            menu.getChildren().addAll(

                    dashboardBtn,
                    gamesBtn,
                    manageGamesBtn,

                    addEventBtn,
                    eventsBtn,

                    addFacultyBtn,
                    facultyBtn,

                    chartBtn,

                    studentBtn,
                    logoutBtn
            );
        }

        // ================= STUDENT ACCESS =================

        else {

            menu.getChildren().addAll(

                    dashboardBtn,

                    eventsBtn,

                    facultyBtn,

                    studentBtn,

                    logoutBtn
            );
        }

        // ================= CONTENT AREA =================

        VBox content =
                new VBox(20);

        content.setPadding(
                new Insets(25)
        );

        Label welcome =
                new Label(
                        "Welcome to Professional Sports Portal"
                );

        TextArea details =
                new TextArea();

        details.setEditable(false);

        details.setPrefHeight(500);

        content.getChildren().addAll(
                welcome,
                details
        );

        // ================= DASHBOARD BUTTON =================

        dashboardBtn.setOnAction(e -> {

            details.setText(

                    "DASHBOARD OVERVIEW\n\n" +

                    "Total Sports: 8\n" +
                    "Registered Players: 350\n" +
                    "Upcoming Events: 5\n" +
                    "Professional Coaches: 10\n\n" +

                    "Latest Activities:\n" +
                    "- Football Tournament Registration Open\n" +
                    "- Cricket Trials Starting Monday\n" +
                    "- Basketball Training Camp Active"
            );

            root.setCenter(content);
        });

        // ================= GAMES SECTION =================

        gamesBtn.setOnAction(e -> {

            details.setText(

                    "AVAILABLE SPORTS GAMES\n\n" +

                    "1. FOOTBALL\n" +
                    "Coach: Sir Ahmed Khan\n" +
                    "Training Time: 4 PM - 6 PM\n\n" +

                    "2. CRICKET\n" +
                    "Coach: Sir Bilal Hassan\n" +
                    "Training Time: 3 PM - 5 PM\n\n" +

                    "3. BASKETBALL\n" +
                    "Coach: Miss Sana Ali\n" +
                    "Training Time: 5 PM - 7 PM\n\n" +

                    "4. VOLLEYBALL\n" +
                    "Coach: Sir Fahad Raza\n" +
                    "Training Time: 2 PM - 4 PM\n\n" +

                    "5. BADMINTON\n" +
                    "Coach: Miss Hina Noor\n" +
                    "Training Time: 1 PM - 3 PM"
            );

            root.setCenter(content);
        });

        // ================= MANAGE GAMES =================

        manageGamesBtn.setOnAction(e -> {

            GameDashboard gameDashboard =
                    new GameDashboard();

            root.setCenter(
                    gameDashboard.getView()
            );
        });

        // ================= STUDENT REGISTRATION =================

        studentBtn.setOnAction(e -> {

            StudentDashboard studentDashboard =
                    new StudentDashboard();

            root.setCenter(
                    studentDashboard.getView()
            );
        });

        // ================= EVENTS SECTION =================

        eventsBtn.setOnAction(e -> {

            details.setText(

                    "UPCOMING SPORTS EVENTS\n\n" +

                    "1. Inter University Football Cup\n" +
                    "Date: 15 July 2026\n" +
                    "Venue: Main Football Ground\n\n" +

                    "2. National Cricket Championship\n" +
                    "Date: 20 July 2026\n" +
                    "Venue: Cricket Stadium\n\n" +

                    "3. Annual Sports Gala\n" +
                    "Date: 5 August 2026\n" +
                    "Venue: University Sports Complex\n\n" +

                    "4. Basketball Premier League\n" +
                    "Date: 10 August 2026\n" +
                    "Venue: Indoor Court"
            );

            root.setCenter(content);
        });

        // ================= FACULTY SECTION =================

        facultyBtn.setOnAction(e -> {

            details.setText(

                    "SPORTS FACULTY MEMBERS\n\n" +

                    "Director Sports: Sir Hamza Malik\n\n" +

                    "Football Coach: Sir Ahmed Khan\n" +
                    "Qualification: AFC Certified Coach\n\n" +

                    "Cricket Coach: Sir Bilal Hassan\n" +
                    "Qualification: PCB Level 2 Coach\n\n" +

                    "Basketball Coach: Miss Sana Ali\n" +
                    "Qualification: National Basketball Trainer\n\n" +

                    "Fitness Trainer: Sir Daniyal Shah\n" +
                    "Qualification: Professional Fitness Expert"
            );

            root.setCenter(content);
        });

        // ================= ADD EVENT =================

        addEventBtn.setOnAction(e -> {

            AddEventPage page =
                    new AddEventPage();

            root.setCenter(
                    page.getView()
            );
        });

        // ================= ADD FACULTY =================

        addFacultyBtn.setOnAction(e -> {

            AddFacultyPage page =
                    new AddFacultyPage();

            root.setCenter(
                    page.getView()
            );
        });

        // ================= ANALYTICS CHARTS =================

        chartBtn.setOnAction(e -> {

            VBox charts =
                    createChartSection();

            root.setCenter(charts);
        });
        

        // ================= LOGOUT =================

        logoutBtn.setOnAction(e -> {

            LoginPage login =
                    new LoginPage(stage);

            Scene scene =
                    new Scene(
                            login.getView(),
                            1200,
                            700
                    );

            scene.getStylesheets().add(

                    getClass()
                    .getResource("style.css")
                    .toExternalForm()
            );

            stage.setScene(scene);
        });

        // ================= DEFAULT VIEW =================

        root.setTop(topBar);

        root.setLeft(menu);

        root.setCenter(content);
    }

    // ================= CHART METHOD =================

    private VBox createChartSection() {

        VBox chartBox =
                new VBox(20);

        chartBox.setPadding(
                new Insets(20)
        );

        Label chartTitle =
                new Label("EVENT ENROLLMENT ANALYTICS");

        chartTitle.getStyleClass()
                .add("title-text");

        // ================= BAR CHART =================

        CategoryAxis xAxis =
                new CategoryAxis();

        xAxis.setLabel("Sports Events");

        NumberAxis yAxis =
                new NumberAxis();

        yAxis.setLabel("Students");

        BarChart<String, Number> barChart =
                new BarChart<>(xAxis, yAxis);

        barChart.setTitle(
                "Students Enrolled in Events"
        );

        XYChart.Series<String, Number> series =
                new XYChart.Series<>();

        series.setName(
                "Enrollment Growth"
        );

        series.getData().add(
                new XYChart.Data<>(
                        "Football",
                        120
                )
        );

        series.getData().add(
                new XYChart.Data<>(
                        "Cricket",
                        150
                )
        );

        series.getData().add(
                new XYChart.Data<>(
                        "Basketball",
                        80
                )
        );

        series.getData().add(
                new XYChart.Data<>(
                        "Volleyball",
                        60
                )
        );

        series.getData().add(
                new XYChart.Data<>(
                        "Badminton",
                        95
                )
        );

        barChart.getData().add(series);

        // ================= PIE CHART =================

        PieChart pieChart =
                new PieChart();

        pieChart.setTitle(
                "Participation Percentage"
        );

        pieChart.getData().add(
                new PieChart.Data(
                        "Football",
                        120
                )
        );

        pieChart.getData().add(
                new PieChart.Data(
                        "Cricket",
                        150
                )
        );

        pieChart.getData().add(
                new PieChart.Data(
                        "Basketball",
                        80
                )
        );

        pieChart.getData().add(
                new PieChart.Data(
                        "Volleyball",
                        60
                )
        );

        pieChart.getData().add(
                new PieChart.Data(
                        "Badminton",
                        95
                )
        );

        chartBox.getChildren().addAll(

                chartTitle,
                barChart,
                pieChart
        );

        return chartBox;
    }

    // ================= GET VIEW =================

    public Parent getView() {

        return root;
    }
}