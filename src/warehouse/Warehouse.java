package warehouse;

public interface Warehouse<T> {
  void save(T element);

  T get(int index);

  int quantity();
}
