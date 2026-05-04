import java.util.ArrayList;

public class Library {
    private ArrayList<Item> catalog = new ArrayList<>();

    public void addItem(Item item) {
        catalog.add(item);
    }

    public void removeItem(Item item) {
        catalog.remove(item);
    }

    public Item findByTitle(String title) {
        while (catalog.hasNext()) {
            Item item = catalog.next();
            if (item.getTitle() == title) {
                return item;
            }
        }
        return null;
    }

    public void listAvailable() {
        ArrayList<Item> la = new ArrayList<>();
        while(catalog.hasNext()) {
            Item item = catalog.next();
            if (item.isAvailable()) {
                la.add(item);
            }
        }
        return la;
    }

    public void checkout(String title) {
        while(catalog.hasNext()) {
            Item item = catalog.next();
            if (item.isAvailable()) {
                item.checkout();
            }
        }
        return null;
    }
}