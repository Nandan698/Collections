package Collections;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
public class Task4 {
    public static void main(String[] args) {
        ArrayList<String> employees = new ArrayList<>();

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
        Collections.sort(employees);
        System.out.println("Sorted A to Z (with duplicates):");
        for (String employee : employees) {
            System.out.println(employee);
        }
        Collections.sort(employees, Collections.reverseOrder());
        System.out.println("\nSorted Z to A (with duplicates):");
        for (String employee : employees) {
            System.out.println(employee);
        }
    }
}
