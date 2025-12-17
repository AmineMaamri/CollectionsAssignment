import java.util.*;
import java.io.*;

public class Task1 {
    public static void main(String[] args) {
        ArrayList<String> employees = new ArrayList<>();

        try (Scanner s = new Scanner(new File("employees.txt"))) {
            while (s.hasNextLine()) {
                employees.add(s.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }

        System.out.println("Size: " + employees.size());

        for (int i = 0; i < employees.size(); i++) {
            System.out.println(employees.get(i));
        }

        for (String name : employees) {
            System.out.println(name);
        }

        Iterator<String> it = employees.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}