// base class 
public class Item {
    private String title;
    private int year;
    private boolean isAvailable;
    
    // default constructor based on conditions
    public Item() {
        this.title = "";
        this.year = 0;
        this.isAvailable = true;
    }
    // overloading the constructor for stability
    public Item(String title, int year, boolean isAvailable) {
        this.title = title;
        this.year = year;
        this.isAvailable = isAvailable;
    }

    public boolean getTitle() {
        return title;
    }
    public boolean getYear() {
        return year;
    }
    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void checkout() {
        if (!isAvailable) {throw new Exception("Already checked out!");}
        isAvailable = false;
    }

    public void returnItem() {
        if (!isAvailable) {isAvailable = true;}
    }

    public abstract String getDetails() {
    }

}