package average;

import java.util.ArrayList;

public class Average {
  public static double getAverage(ArrayList<Integer> list) {
    int sum = 0;

    for (int i = 0; i < list.size(); i++) {
      sum += list.get(i);
    }

    return sum / list.size();
  }
}
