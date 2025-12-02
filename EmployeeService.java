import java.util.List;
import java.util.Scanner;

public class EmployeeService {

    EmployeeDAO dao = new EmployeeDAO();
    Scanner sc = new Scanner(System.in);

    public void menu() {
        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> updateSalary();
                case 4 -> deleteEmployee();
                case 5 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    void addEmployee() {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Department: ");
        String dept = sc.nextLine();

        System.out.print("Designation: ");
        String desig = sc.nextLine();

        System.out.print("Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Contact No: ");
        String contact = sc.nextLine();

        Employee emp = new Employee(name, dept, desig, salary, email, contact);
        dao.addEmployee(emp);
    }

    void viewEmployees() {
        List<Employee> list = dao.viewEmployees();
        System.out.println("\n--- Employee List ---");

        for (Employee e : list) {
            System.out.println(e.getEmpId() + " | " + e.getEmpName() + " | " +
                               e.getDepartment() + " | " + e.getDesignation() +
                               " | " + e.getSalary());
        }
    }

    void updateSalary() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        System.out.print("New Salary: ");
        double salary = sc.nextDouble();

        dao.updateEmployeeSalary(id, salary);
    }

    void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();
        dao.deleteEmployee(id);
    }
}
