package Collections;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.TreeSet;
public class Task3 {
    public static void main(String[] args) {
        TreeSet<String> employees = new TreeSet<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    employees.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        System.out.println("Employees in alphabetical order (A to Z):");
        for (String employee : employees) {
            System.out.println(employee);
        }
    }
}