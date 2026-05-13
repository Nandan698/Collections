package Collections;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
public class Task2 {
    public static void main(String[] args) {
        HashSet<String> employees = new HashSet<>();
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
        System.out.println("Unique employees count: " + employees.size());
        System.out.println("\n--- All unique employees (no duplicates) ---");
        for (String employee : employees) {
            System.out.println(employee);
        }
        String searchName = "John Smith";
        System.out.println("\nDoes '" + searchName + "' exist? " + employees.contains(searchName));
        String searchName2 = "Bruce Wayne";
        System.out.println("Does '" + searchName2 + "' exist? " + employees.contains(searchName2));
    }
}