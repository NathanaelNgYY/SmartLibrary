/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JavaCA2;
/**
 *
 * @author User
 */
public class Student {
    private String adminNumber;
    private String name;
    private final String[] books; // Books borrowed by student
    private int bookCount;
    
    // Constructor
    public Student(String adminNumber, String name) {
        this.adminNumber = adminNumber;
        this.name = name;
        this.books = new String[10]; // Maximum 10 books per student
        this.bookCount = 0;
    }
    public String getBookAt(int index) {
    if (index >= 0 && index < bookCount) {
        return books[index];
    }
    return null;
}
    
public void returnBook(String title) {
    for (int i = 0; i < bookCount; i++) {
        if (books[i] != null && books[i].equalsIgnoreCase(title)) {
            books[i] = null;

            // Shift remaining books to avoid gaps
            for (int j = i; j < bookCount - 1; j++) {
                books[j] = books[j + 1];
            }

            books[bookCount - 1] = null;
            bookCount--;
            break;
        }
    }
}


    // Getter methods
    public String getAdminNumber() {
        return adminNumber;
    }
    
    public String getName() {
        return name;
    }
    
    public String[] getBooks() {
        return books;
    }
    
    public int getBookCount() {
        return bookCount;
    }
    
    // Setter methods
    public void setAdminNumber(String adminNumber) {
        this.adminNumber = adminNumber;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    // Method to add a book to student's borrowed books
    public void addBook(String bookTitle) {
        if (bookCount < books.length) {
            books[bookCount] = bookTitle;
            bookCount++;
        }
    }
    
public void borrowBook(Book book) {
    if (bookCount < books.length) {
        books[bookCount] = book.getTitle();  // Only storing title because books[] is String[]
        bookCount++;
    }
}

    // Method to display student information
    @Override
    public String toString() {
        return "Admin Number: " + adminNumber + ", Name: " + name;
    }
}

