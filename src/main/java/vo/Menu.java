package vo;

public class Menu {

    private int id;
    private String name;
    private int price;
    private String category;
    private boolean isSale;

    public Menu(int id, String name, int price, String category, boolean isSale) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.isSale = isSale;
    }

    // getter / setter
    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public String getCategory() { return category; }
    public boolean isSale() { return isSale; }

    public void setName(String name) { this.name = name; }
    public void setPrice(int price) { this.price = price; }
    public void setCategory(String category) { this.category = category; }
    public void setSale(boolean sale) { isSale = sale; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + price + " | " + category + " | " + isSale;
    }
}