class Employee{
    String name;
    double salary;
    double allowence;
    double pf;
    double netSalary;
    // default constructor
    public Employee(){
        name = "Unknown";
        salary = 0.0;
    }
    // copy constructor
    public Employee(Employee e){
        this.name = e.name;
        this.salary = e.salary;
    }

    public Employee calculate(){
        Employee result = new Employee(this);
        result.pf = 0.12 * salary;
        result.allowence = 0.2 *salary;
        result.netSalary = salary + result.allowence - result.pf;

        return result;
    }

        void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Allowance: " + allowence);
        System.out.println("PF: " + pf);
        System.out.println("Net Salary: " + netSalary);
    }
}

public class PF {

    public static void main(String[] args) {
        Employee emp1 = new Employee();
        emp1.name = "Kaushik";
        emp1.salary = 300000;
        Employee e2 = emp1.calculate();
        e2.display();
    }
}

// with normal constructor
// class Employee {
//     String name;
//     double salary;
//     double pf;
//     double allowance;
//     double netSalary;

//     // Default constructor
//     Employee() {
//         name = "Unknown";
//         salary = 0.0;
//     }

//     // Parameterized constructor
//     Employee(String name, double salary) {
//         this.name = name;
//         this.salary = salary;
//     }

//     // Method to calculate PF, Allowances, and Net Salary
//     public void calculateSalary() {
//         pf = 0.12 * salary;       // 12% of salary
//         allowance = 0.2 * salary; // 20% of salary
//         netSalary = salary + allowance - pf;
//     }

//     // Method to display details
//     public void display() {
//         System.out.println("Employee: " + name);
//         System.out.println("Base Salary: " + salary);
//         System.out.println("PF Deduction: " + pf);
//         System.out.println("Allowance: " + allowance);
//         System.out.println("Net Salary: " + netSalary);
//     }
// }

// public class PF {
//     public static void main(String[] args) {
//         // Using parameterized constructor
//         Employee emp1 = new Employee("Kaushik", 30000);

//         emp1.calculateSalary(); // first calculate
//         emp1.display();         // then display
//     }
// }
