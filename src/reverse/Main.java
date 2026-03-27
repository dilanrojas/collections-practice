package reverse;

import java.util.List;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    List<Integer> nums = new ArrayList<>();

    nums.add(1);
    nums.add(2);
    nums.add(3);
    nums.add(4);

    print("Original");
    print("" + nums);

    for (int i = 0; i < nums.size(); i++) {
      nums.set(i, nums.size() - i);
    }

    print("\nInvertida");
    print("" + nums);
  }

  public static void print(String msg) {
    System.out.println(msg);
  }
}
