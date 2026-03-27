package binary_to_int;

import java.util.ArrayList;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    String binaryValues = "000100100011";

    System.out.println(intValues(binaryValues));
  }

  public static List<Integer> intValues(String binaryValues) {
    List<Integer> result = new ArrayList<>();

    for (int i = 0; i < binaryValues.length(); i += 4) {
      String chunk = binaryValues.substring(i, i + 4);

      int num = Integer.parseInt(chunk, 2);

      result.add(num);
    }

    return result;
  }
}
