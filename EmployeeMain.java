import java.util.ArrayList;
import java.util.List;

class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

public class EmployeeMain {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Monika", 50000));
        employees.add(new Employee(102, "Bhavya", 60000));
        employees.add(new Employee(103, "Soniya", 55000));
        System.out.println("Employees details are:");
        
        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }
}


