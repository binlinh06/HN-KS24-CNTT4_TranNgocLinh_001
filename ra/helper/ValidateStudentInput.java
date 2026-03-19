package ra.helper;

import java.util.List;

import ra.entity.Student;

public class ValidateStudentInput {
  public static String validateId(String studentId) {
    String STUDENT_ID_PATTERN = "^SV\\d{3}$";
    if (studentId == null || studentId.trim().isEmpty()) {
      throw new IllegalArgumentException("ID ko được để trống");
    }
    if (!studentId.matches(STUDENT_ID_PATTERN)) {
      throw new IllegalArgumentException("Lỗi ID");
    }
    return studentId;
  }

  public static int validateAge(int age) {
    if (age < 18 || age > 100) {
      throw new IllegalArgumentException("Tuổi phải từ 18 -> 100 ");
    }
    return age;
  }

  public static double validateGpa(double gpa) {
    if (gpa < 0.0 || gpa > 4.0) {
      throw new IllegalArgumentException("GPA phải từ 0.0 đến 4.0");
    }
    return gpa;
  }

  public static void checkUniqueId(String studentId, List<Student> students) {
    for (Student student : students) {
      if (student.getStudentId().equals(studentId)) {
        throw new IllegalArgumentException("Ko được trùng");
      }
    }
  }
}