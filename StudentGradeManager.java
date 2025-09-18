import java.util.Scanner;

class Student {
    private String name;
    private int[] grades;    // use array instead of ArrayList
    private int gradeCount;  // to track how many grades are stored

    // Constructor
    public Student(String name) {
        this.name = name;
        this.grades = new int[100]; // assume max 100 grades
        this.gradeCount = 0;
    }

    // Add grade
    public void addGrade(int grade) {
        if (gradeCount < grades.length) {
            grades[gradeCount] = grade;
            gradeCount++;
        } else {
            System.out.println("Grade list is full for student " + name);
        }
    }

    // Calculate average
    public double getAverage() {
        if (gradeCount == 0) return 0.0;
        int sum = 0;
        for (int i = 0; i < gradeCount; i++) {
            sum += grades[i];
        }
        return (double) sum / gradeCount;
    }

    // Display student info
    public void displayStudent() {
        System.out.println("Student: " + name);
        System.out.print("Grades: ");
        for (int i = 0; i < gradeCount; i++) {
            System.out.print(grades[i] + " ");
        }
        System.out.println();
        System.out.println("Average: " + getAverage());
        System.out.println();
    }

    // Override toString() for index selection
    @Override
    public String toString() {
        return name;
    }
}

public class StudentGradeManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100]; // max 100 students
        int studentCount = 0;

        while (true) {
            System.out.println("\n--- Student Grade Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Assign Grade");
            System.out.println("3. Display Students & Averages");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    students[studentCount] = new Student(name);
                    studentCount++;
                    break;

                case 2:
                    if (studentCount == 0) {
                        System.out.println("No students available.");
                        break;
                    }
                    System.out.println("Select student index:");
                    for (int i = 0; i < studentCount; i++) {
                        System.out.println(i + ". " + students[i].toString());
                    }
                    int index = sc.nextInt();
                    if (index >= 0 && index < studentCount) {
                        System.out.print("Enter grade: ");
                        int grade = sc.nextInt();
                        students[index].addGrade(grade);
                    } else {
                        System.out.println("Invalid index!");
                    }
                    break;

                case 3:
                    for (int i = 0; i < studentCount; i++) {
                        students[i].displayStudent();
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
