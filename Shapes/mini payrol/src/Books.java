class Book {
    private String title;
    private String author;
    private double price;

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() { return title; }
    public String getAuthor() {return author; }
    public double getPrice() { return price; }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setPrice(double price) {
        if(price < 0) throw new IllegalArgumentException("price < 0");
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("Title: %s, Author: %s, Price: %.2f", title, author, price);
    }
}

class Counter {
    static int counter = 0;

    Counter() {
        counter++;
    }
}

public class Books {
    public static void main(String[] args){
        Book book1 = new Book("Book 1", "Author 1", 100.0);
        Book book2 = new Book("Book 2", "Author 2", 200.0);
        Book book3 = new Book("Book 3", "Author 3", 300.0);

        Object[] items = {book1, book2, book3};

        // 2. Loop through and print polymorphically
        for (Object item : items) {
            System.out.println(item);
        }

        System.out.println("TOTAL Counter Object Created: " + Counter.counter);
    }
}
