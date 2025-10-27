class Employee {
    int empId;
    String empName;
    float salary;

    // Default constructor
    public Employee() {
        System.out.println("This is default constructor");
        System.out.println("Employee ID = " + empId);
        System.out.println("Employee Name = " + empName);
        System.out.println("Employee Salary = " + salary);
    }

    // Parameterized constructor 1
    public Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    // Parameterized constructor 2
    public Employee(int empId, String empName, float salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }

    // Method to display employee details
    public void display() {
        System.out.println("Employee Details:");
        System.out.println("Employee ID = " + empId);
        System.out.println("Employee Name = " + empName);
        System.out.println("Employee Salary = " + salary);
    }
}

// Class demonstrating method overloading
class Mathoperation { 
    public void multiply(int a, int b) {
        System.out.println("Product of two integers = " + (a * b));
    }

    public void multiply(double a, double b) {
        System.out.println("Product of two doubles = " + (a * b));
    }

    public void multiply(int a, int b, int c) {
        System.out.println("Product of three integers = " + (a * b * c));
    }
}

public class Exp2 {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(101, "Dhruv");
        Employee e3 = new Employee(102, "Harsh", 6789f);

        e3.display();

        Mathoperation mobj = new Mathoperation();
        mobj.multiply(5, 6, 7);
        mobj.multiply(2, 10);
        mobj.multiply(52.1, 3.14);
    }
}
