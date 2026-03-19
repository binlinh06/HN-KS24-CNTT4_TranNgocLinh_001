package ra.entity;

import java.util.Scanner;

import ra.helper.InputHelper;
import ra.helper.ValidateStudentInput;

public class Student {
    private String studentId;
    private String studentName;
    private int age;
    private double gpa;

    public Student() {}
    public Student(String studentId, String studentName, int age, double gpa) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.gpa = gpa;
    }
    public String getStudentId() {
        return studentId;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void inputData(Scanner scanner) {
        System.out.print("ID: ");
        this.studentId = ValidateStudentInput.validateId(scanner.nextLine());
        System.out.print("Name: ");
        this.studentName = scanner.nextLine();
        System.out.print("Age: ");
        this.age = ValidateStudentInput.validateAge(InputHelper.inputInteger(scanner));
        System.out.print("GPA: ");
        this.gpa = ValidateStudentInput.validateGpa(InputHelper.inputDouble(scanner));
    }
    public void displayData() {
        System.out.printf("| %-12s | %-12s | %3d | %5.2f |%n",
                this.studentId,
                this.studentName,
                this.age,
                this.gpa);
    }
}
