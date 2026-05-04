public class Book extends Item {
    private String author;

    public Book () {
        super();
        this.author = "";
    }
    public Book (String author) {
        super();
        this.author = author;
    }

    @Override
    public String getDetails() {
        return String.format("Book: %s by %s (%d)", getTitle(), author, getYear());
    }

}