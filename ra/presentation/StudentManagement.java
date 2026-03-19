package ra.presentation;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import ra.business.StudentBusiness;
import ra.entity.Student;
import ra.helper.*;

public class StudentManagement {
    public static void main(String[] args) throws Exception {
        StudentBusiness studentBusiness = StudentBusiness.getInstance();
        Scanner scanner = new Scanner(System.in);
        int choice;
        do{
            System.out.println("************QUẢN LÝ SINH VIÊN************");
            System.out.println("1. Hiển thị danh sách toàn bộ sinh viên");
            System.out.println("2. Thêm mới sinh viên");
            System.out.println("3. Cập nhật sinh viên theo mã sinh viên");
            System.out.println("4. Xóa sinh viên theo mã sinh viên");
            System.out.println("5. Tìm kiếm sinh viên theo tên");
            System.out.println("6. Lọc danh sách sinh viên giỏi");
            System.out.println("7. Sắp xếp sinh viên giảm dần theo điểm");
            System.out.println("8. Thoát lựa chọn của bạn");
            System.out.print("Lựa chọn của bạn: ");
            choice = InputHelper.inputInteger(scanner);
            try {
                switch (choice) {
                    case 1:
                        studentBusiness.listAllStudents();
                        break;
                    case 2:
                        while(true) {
                            var student = new Student();
                            student.inputData(scanner);
                            studentBusiness.addStudent(student);
                            System.out.println("Thêm thành công");
                            System.out.print("Bạn có muốn thêm tiếp ko? (y/n): ");
                            String continueInput = scanner.nextLine();
                            if (!continueInput.equalsIgnoreCase("y")) {
                                break;
                            }
                        }
                        break;
                    case 3:
                        System.out.print("Nhập ID để cập nhật: ");
                        String id = scanner.nextLine();
                        Optional<Student> studentOpt = studentBusiness.findStudentById(id);
                        if (studentOpt.isPresent()) {
                            studentBusiness.updateStudent(studentOpt.get(), scanner);
                            System.out.println("Cập nhật thành công.");
                        } else {
                            System.out.println("không thấy.");
                        }
                        break;
                    case 4:
                        System.out.print("Nhập ID: ");
                        id = scanner.nextLine();
                        studentOpt = studentBusiness.findStudentById(id);
                        studentBusiness.deleteStudent(String.valueOf(studentOpt.get()), scanner);
                        break;
                    case 5:
                        System.out.print("Nhập tên: ");
                        String name = scanner.nextLine();
                        var students = studentBusiness.findStudentsByName(name);
                        if (students.isEmpty()) {
                            System.out.println("ko tìm thấy.");
                        } else {
                            studentBusiness.showStudentsTable(students);
                        }
                    break;
                    case 6:
                        break;
                    case 7:
                        studentBusiness.sortStudentsByGpaDescending();
                        break;
                    case 8:
                        System.out.println("Thoát thành công");
                        return;
                    default : System.out.println("ERROR");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }while (choice != 8);
    }
}
