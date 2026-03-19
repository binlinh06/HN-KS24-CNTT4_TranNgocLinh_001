package ra.business;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import ra.entity.Student;
import ra.helper.ValidateStudentInput;

public class StudentBusiness {
  private static StudentBusiness instance;

  public static StudentBusiness getInstance() {
    if (instance == null) {
      instance = new StudentBusiness();
    }
    return instance;
  }

  private List<Student> students = new ArrayList<>();

  public void listAllStudents() {
    if (students.isEmpty()) {
      System.out.println("Ko tim thay.");
    } else {
      showStudentsTable(students);
    }
  }

  public void showStudentsTable(List<Student> students) {
    if (students.isEmpty()) {
      System.out.println("Ko tim thay.");
    } else {
      System.out.printf("| %-12s | %-12s | %3s | %-5s |%n",
        "Student ID", "Name", "Age", "GPA");
        System.out.println("------------------------------------------");
      for (Student student : students) {
        student.displayData();
      }
    }
  }

  public void addStudent(Student student) {
    students.add(student);
  }

  public Optional<Student> findStudentById(String studentId) {
    return students.stream()
      .filter(s -> s.getStudentId().equals(studentId))
      .findFirst();

  }

  public List<Student> findStudentsByName(String name) {
    List<Student> result = new ArrayList<>();
    for (Student student : students) {
      if (student.getStudentName().toLowerCase().contains(name.toLowerCase())) {
        result.add(student);
      }
    }
    return result;
  }

  public void updateStudent(Student student, Scanner scanner) {
    findStudentById(student.getStudentId()).ifPresent(existingStudent -> {
      interactivelyUpdateStudent(scanner, existingStudent);
    });
  }

  public void deleteStudent(String studentId,Scanner scanner) {
    if (!students.removeIf(s -> s.getStudentId().equals(studentId))) {
      students.removeIf(u -> u.getStudentId().equals(studentId));

    }else{
      throw new IllegalArgumentException("ID " + studentId + " không tìm thấy.");
    }
  }
  public void sortStudentsByGpaDescending() {
    students.sort((s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa()));
    System.out.println("Students sắp xếp giảm dần:");
    showStudentsTable(students);
  }

  static void interactivelyUpdateStudent(Scanner scanner, Student student) {
    System.out.println("ID: " + student.getStudentId());
    System.out.print("Name mới: ");
    String newName = scanner.nextLine();
    if (!newName.trim().isEmpty()) {
      student.setStudentName(newName);
    }
    System.out.print("Age mới: ");
    String ageInput = scanner.nextLine();
    if (!ageInput.trim().isEmpty()) {
      student.setAge(ValidateStudentInput.validateAge(Integer.parseInt(ageInput)));
    }
    System.out.print("GPA mới: ");
    String gpaInput = scanner.nextLine();
    if (!gpaInput.trim().isEmpty()) {
      student.setGpa(ValidateStudentInput.validateGpa(Double.parseDouble(gpaInput)));
    }
  }
}
