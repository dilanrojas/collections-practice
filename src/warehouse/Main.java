package warehouse;

public class Main {
  public static void main(String[] args) {
    // ELECTRONICS WAREHOUSE
    WarehouseImpl<Electronic> electronics = new WarehouseImpl<>();

    Electronic laptop = new Electronic("ThinkPad T480", "Lenovo", 300);
    Electronic phone = new Electronic("Redmi 9", "Xiaomi", 200);

    electronics.save(laptop);
    electronics.save(phone);

    print(electronics.get(0).toString());

    // FOOD WAREHOUSE
    WarehouseImpl<Food> foods = new WarehouseImpl<>();

    Food apple = new Food("Apple", "20/08/2026", 2);
    Food hamburguer = new Food("Hamburguer", "31/12/2028", 5);

    foods.save(apple);
    foods.save(hamburguer);

    print(foods.get(0).toString());

    print("Items on electronics warehouse: " + electronics.quantity());
    print("Items on foods warehouse: " + foods.quantity());
  }

  public static void print(String msg) {
    System.out.println(msg);
  }
}
