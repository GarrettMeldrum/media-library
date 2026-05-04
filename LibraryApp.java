public class LibraryApp {

    public static void main(String[] args) {

        Library testLibrary;

        Book book1 = Book("bookTitle1");
        Book book2 = Book("bookTitle2");
        Magazine mag1 = Magazine("magTitle1");
        Magazine mag2 = Magazine("magTitle2");

        testLibrary.add(book1);
        testLibrary.add(book2);
        testLibrary.add(mag1);
        testLibrary.add(mag2);

        testLibrary.listAvailable();

        testLibrary.checkout(book1);

        testLibrary.returnItem(book1);

        testLibrary.findByTitle("magTitle2");
    }
}
