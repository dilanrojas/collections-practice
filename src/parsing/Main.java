package parsing;

import java.util.List;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    List<String> list = new ArrayList<>();

    list.add("1");
    list.add("2");
    list.add("3");
    list.add("4");
    list.add("5");
    // list.add("six");

    List<Integer> integers = checkInt(list);

    if (integers != null) {
      System.out.println(integers);
    } else {
      System.out.println("Not all elements are numbers");
    }
  }

  public static List<Integer> checkInt(List<String> list) {
    List<Integer> newList = new ArrayList<>();

    for (String str : list) {
      try {
        int num = Integer.parseInt(str);

        newList.add(num);
      } catch (NumberFormatException e) {
        return null;
      }
    }

    return newList;
  }
}
