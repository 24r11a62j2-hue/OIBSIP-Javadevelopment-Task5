
public class Book {

    int bookId;
    String title;
    String author;
    String category;
    int quantity;

    public Book(int bookId, String title, String author,
                String category, int quantity) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.quantity = quantity;
    }
}