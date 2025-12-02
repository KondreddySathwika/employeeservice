public class Employee {

    private int empId;
    private String empName;
    private String department;
    private String designation;
    private double salary;
    private String email;
    private String contactNo;

    // Constructor without ID (auto-generated)
    public Employee(String empName, String department, String designation, double salary,
                    String email, String contactNo) {

        this.empName = empName;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.email = email;
        this.contactNo = contactNo;
    }

    // Constructor with ID
    public Employee(int empId, String empName, String department, String designation,
                    double salary, String email, String contactNo) {

        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.email = email;
        this.contactNo = contactNo;
    }

    // Getters
    public int getEmpId() { return empId; }
    public String getEmpName() { return empName; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public double getSalary() { return salary; }
    public String getEmail() { return email; }
    public String getContactNo() { return contactNo; }
}
