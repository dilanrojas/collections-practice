package int_to_binary;

import java.util.List;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    List<Integer> list = new ArrayList<>();

    list.add(1);
    list.add(5);
    list.add(3);

    binaryValues(list);
  }

  public static void binaryValues(List<Integer> list) {
    StringBuilder sb = new StringBuilder();

    for (int num : list) {
      String binary = Integer.toBinaryString(num);

      String padded = String.format("%4s", binary).replace(' ', '0');

      sb.append(padded);
    }

    System.out.println("Result: " + sb.toString());
  }
}
