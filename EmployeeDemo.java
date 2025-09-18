// Abstract class Employee
abstract class Employee {
    String name;
    int empId;
    double basicSalary;

    // Constructor
    Employee(String name, int empId, double basicSalary) {
        this.name = name;
        this.empId = empId;
        this.basicSalary = basicSalary;
    }

    // Abstract method for calculating net salary
    abstract double calculateNetSalary();

    // Abstract method for displaying info
    abstract void display();
}

// Manager class derived from Employee
class Manager extends Employee {
    double allowance;

    Manager(String name, int empId, double basicSalary, double allowance) {
        super(name, empId, basicSalary);
        this.allowance = allowance;
    }

    @Override
    double calculateNetSalary() {
        return basicSalary + allowance;
    }

    @Override
    void display() {
        System.out.println("Manager Details:");
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + empId);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Allowance: " + allowance);
        System.out.println("Net Salary: " + calculateNetSalary());
    }
}

// Clerk class derived from Employee
class Clerk extends Employee {
    double overtimePay;

    Clerk(String name, int empId, double basicSalary, double overtimePay) {
        super(name, empId, basicSalary);
        this.overtimePay = overtimePay;
    }

    @Override
    double calculateNetSalary() {
        return basicSalary + overtimePay;
    }

    @Override
    void display() {
        System.out.println("Clerk Details:");
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + empId);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Overtime Pay: " + overtimePay);
        System.out.println("Net Salary: " + calculateNetSalary());
    }
}

// Main class to test
public class EmployeeDemo {
    public static void main(String[] args) {
        Manager m1 = new Manager("Alice", 101, 50000, 20000);
        Clerk c1 = new Clerk("Bob", 102, 20000, 5000);

        m1.display();
        System.out.println();
        c1.display();
    }
}
