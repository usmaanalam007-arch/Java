import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    int age;
    String department;
    double salary;

    Employee(int id, String name, int age, String department, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age +
                " | Dept: " + department + " | Salary: " + salary;
    }
}

public class EmployeeManagementSystem {
    ArrayList<Employee> list = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new EmployeeManagementSystem().menu();
    }

    void menu() {
        while (true) {
            System.out.println("\n=== SIMPLE EMPLOYEE MANAGEMENT ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Delete Employee");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) addEmployee();
            else if (choice == 2) viewAll();
            else if (choice == 3) searchById();
            else if (choice == 4) deleteEmployee();
            else if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    void addEmployee() {
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = Double.parseDouble(sc.nextLine());

        Employee e = new Employee(id, name, age, dept, salary);
        list.add(e);

        System.out.println("Employee Added!");
    }

    void viewAll() {
        if (list.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n--- EMPLOYEE LIST ---");
        for (Employee e : list) {
            System.out.println(e);
        }
    }

    void searchById() {
        System.out.print("Enter ID to search: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Employee e : list) {
            if (e.id == id) {
                System.out.println("Found: " + e);
                return;
            }
        }

        System.out.println("Employee not found.");
    }

    void deleteEmployee() {
        System.out.print("Enter ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id == id) {
                list.remove(i);
                System.out.println("Employee Deleted!");
                return;
            }
        }

        System.out.println("Employee not found.");
    }
}
