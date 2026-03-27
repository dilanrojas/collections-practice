package average;

import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    ArrayList<Integer> grades = new ArrayList<>();
    grades.add(80);
    grades.add(100);
    grades.add(69);
    grades.add(76);

    print("Average: " + Average.getAverage(grades));
  }

  public static void print(String msg) {
    System.out.println(msg);
  }
}
