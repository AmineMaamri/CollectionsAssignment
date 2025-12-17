import java.util.*;
import java.io.*;

public class Task2 {
    public static void main(String[] args) {
        HashSet<String> employees = new HashSet<>();

        try (Scanner sc = new Scanner(new File("employees.txt"))) {
            while (sc.hasNextLine()) {
                employees.add(sc.nextLine());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Checking for Chiheb Maamri: " + employees.contains("Chiheb Maamri"));

        for (String name : employees) {
            System.out.println(name);
        }
    }
}