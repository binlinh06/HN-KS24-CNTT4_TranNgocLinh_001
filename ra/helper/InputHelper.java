package ra.helper;

import java.util.Scanner;

public class InputHelper {
  public static int inputInteger(Scanner scanner) {
    while (true) {
      try {
        return Integer.parseInt(scanner.nextLine());
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Lỗi.Vui lòng nhập lại");
      }
    }
  }

  public static double inputDouble(Scanner scanner) {
    while (true) {
      try {
        return Double.parseDouble(scanner.nextLine());
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Lỗi.Vui lòng nhập lại");
      }
    }
  }
}
