package warehouse;

public class Food {
  private String name;
  private String expirationDate;
  private int quantity;

  public Food(String name, String expirationDate, int quantity) {
    this.name = name;
    this.expirationDate = expirationDate;
    this.quantity = quantity;
  }

  public String getName() {
    return name;
  }

  public String getExpirationDate() {
    return expirationDate;
  }

  public int getQuantity() {
    return quantity;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setExpirationDate(String expirationDate) {
    this.expirationDate = expirationDate;
  }

  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }

  @Override
  public String toString() {
    return getName() + " " + getExpirationDate();
  }
}
