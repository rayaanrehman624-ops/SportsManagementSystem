package sportmanagementapp;

public class Student {

    private String name;
    private String regNo;
    private String game;

    public Student(String name, String regNo, String game) {
        this.name = name;
        this.regNo = regNo;
        this.game = game;
    }

    public String getData() {

        return "Student Name: " + name +
                "\nRegistration No: " + regNo +
                "\nSelected Game: " + game +
                "\n-------------------------\n";
    }
}