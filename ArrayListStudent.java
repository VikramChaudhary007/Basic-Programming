
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create ArrayList
        ArrayList<String> students = new ArrayList<>();

        // Store 5 student names
        students.add("Rahul");
        students.add("Amit");
        students.add("Neha");
        students.add("Priya");
        students.add("Karan");

        // Print all names
        System.out.println("Student Names:");
        for (String name : students) {
            System.out.println(name);
        }

        // Search student name
        System.out.print("Enter name to search: ");
        String searchName = sc.nextLine();

        if (students.contains(searchName)) {
            System.out.println("Student Found");
        } else {
            System.out.println("Student Not Found");
        }

        sc.close();
    }
}