package warehouse;

import java.util.ArrayList;
import java.util.List;

public class WarehouseImpl<T> implements Warehouse<T> {
  List<T> goods = new ArrayList<>();

  @Override
  public void save(T element) {
    if (element == null)
      return;
    goods.add(element);
  }

  @Override
  public T get(int index) {
    if (index < 0 || index > goods.size())
      return null;

    return goods.get(index);
  }

  @Override
  public int quantity() {
    return goods.size();
  }
}
