import java.util.*;
import java.io.*;

public class Task4 {
    public static void main(String[] args) {
        ArrayList<String> employees = new ArrayList<>();

        try (Scanner reader = new Scanner(new File("employees.txt"))) {
            while (reader.hasNextLine()) {
                employees.add(reader.nextLine());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        Collections.sort(employees, Collections.reverseOrder());

        for (String name : employees) {
            System.out.println(name);
        }
    }
}