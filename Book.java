    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    package JavaCA2;

    /**
     *
     * @author natha
     */
    public class Book {
    private String title, author, isbn, category;
    public double price;
    private boolean available;

    public Book(String title, String author, String isbn, double price, String category, boolean available) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.category = category;
        this.available = available;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters (only if you want to allow modifying availability or price later)
    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Custom toString
    @Override
    public String toString() {
        return String.format("Title: %-20s Author: %-15s Price: $%-7.2f Available: %s",
            title, author, price, available ? "Yes" : "No");
    }
}

