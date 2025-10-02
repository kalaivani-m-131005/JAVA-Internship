import java.io.*;

public class FileHandling {
    public static void main(String[] args) {
        String filename = "sample.txt";

        // Write
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Hello, Java Internship!\nThis is File Handling Task.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Read
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("File content:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Append
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.newLine();
            writer.write("Added new line to file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
