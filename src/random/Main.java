package random;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {
  public static void main(String[] args) {
    List<Integer> nums = new ArrayList<>();
    Random rand = new Random();
    int pairsSum = 0;
    int oddsSum = 0;
    int maxInPairs = -1;
    int maxInOdds = -1;

    for (int i = 0; i < 10; i++) {
      nums.add(rand.nextInt(1000));
    }

    for (int num : nums) {
      if (num % 2 == 0) {
        pairsSum += num;
        if (num > maxInPairs)
          maxInPairs = num;
      } else {
        oddsSum += num;
        if (num > maxInOdds)
          maxInOdds = num;
      }
    }

    print("Pairs: " + pairsSum);
    print("Odds: " + oddsSum);
    print("------------");
    print("Max num in pairs: " + maxInPairs);
    print("Max num in odds: " + maxInOdds);
  }

  public static void print(String msg) {
    System.out.println(msg);
  }
}
