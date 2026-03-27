package index_by_next;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {
  public static void main(String[] args) {
    List<Integer> nums = new ArrayList<>();
    int mult = 0;
    Random rand = new Random();

    for (int i = 0; i < 10; i++) {
      nums.add(rand.nextInt(1000));
    }

    for (int i = 0; i < nums.size() - 1; i++) {
      mult += nums.get(i) * nums.get(i + 1);
    }

    print("Index by next index: " + mult);
  }

  public static void print(String msg) {
    System.out.println(msg);
  }
}
