package index_multiplication;

import java.util.List;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    List<Integer> nums = new ArrayList<>();

    nums.add(4);
    nums.add(3);
    nums.add(1);

    int sum = 0;

    for (int i = 0; i < nums.size(); i++) {
      sum += nums.get(i) * i;
    }

    System.out.println(sum);
  }
}
