import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    int id;
    String name;

    // Constructor
    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Display method
    void display() {
        System.out.println("ID: " + id + " | Name: " + name);
    }
}

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        while (true) {

            System.out.println("\n---- Employee Management System ----");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Delete Employee");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    employees.add(new Employee(id, name));
                    System.out.println("Employee Added Successfully");
                    break;

                case 2:
                    System.out.println("\nEmployee List:");
                    for (Employee e : employees) {
                        e.display();
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID to Delete: ");
                    int deleteId = sc.nextInt();

                    boolean found = false;

                    for (Employee e : employees) {
                        if (e.id == deleteId) {
                            employees.remove(e);
                            found = true;
                            System.out.println("Employee Deleted");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Employee Not Found");
                    }
                    break;

                case 4:
                    System.out.println("Exiting Program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}