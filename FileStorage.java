package sportmanagementapp;

import java.io.FileWriter;

public class FileStorage {

    public static void saveData(String fileName, String data) {

        try {
            FileWriter fw = new FileWriter(fileName, true);
            fw.write(data + "\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}