import java.util.*;
import java.io.*;

public class Task3 {
    public static void main(String[] args) {
        TreeSet<String> employees = new TreeSet<>();

        try (Scanner input = new Scanner(new File("employees.txt"))) {
            while (input.hasNextLine()) {
                employees.add(input.nextLine());
            }
        } catch (IOException e) {
            System.out.println("Error reading file");
        }

        for (String emp : employees) {
            System.out.println(emp);
        }
    }
}