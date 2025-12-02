import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    Connection con = DBConnection.getConnection();

    public void addEmployee(Employee emp) {
        try {
            String sql = "INSERT INTO employee(emp_name, department, designation, salary, email, contact_no)"
                       + " VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getEmpName());
            ps.setString(2, emp.getDepartment());
            ps.setString(3, emp.getDesignation());
            ps.setDouble(4, emp.getSalary());
            ps.setString(5, emp.getEmail());
            ps.setString(6, emp.getContactNo());

            ps.executeUpdate();
            System.out.println("Employee added successfully!");

        } catch (Exception e) {
            System.out.println("Error inserting employee: " + e);
        }
    }

    public List<Employee> viewEmployees() {
        List<Employee> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM employee";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new Employee(
                    rs.getInt("emp_id"),
                    rs.getString("emp_name"),
                    rs.getString("department"),
                    rs.getString("designation"),
                    rs.getDouble("salary"),
                    rs.getString("email"),
                    rs.getString("contact_no")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error fetching employees: " + e);
        }

        return list;
    }

    public void deleteEmployee(int empId) {
        try {
            String sql = "DELETE FROM employee WHERE emp_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);
            ps.executeUpdate();
            System.out.println("Employee deleted successfully!");

        } catch (Exception e) {
            System.out.println("Error deleting: " + e);
        }
    }

    public void updateEmployeeSalary(int empId, double newSalary) {
        try {
            String sql = "UPDATE employee SET salary=? WHERE emp_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, newSalary);
            ps.setInt(2, empId);
            ps.executeUpdate();

            System.out.println("Salary updated successfully!");

        } catch (Exception e) {
            System.out.println("Error updating salary: " + e);
        }
    }
}
