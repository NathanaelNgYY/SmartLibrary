/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JavaCA2;

import JavaCA2.Book;
import LibraryManagment2.SoundUtil_2;
import javax.swing.JOptionPane;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;


/**
 *
 * @author natha
 */
public class BookManagement {
   private Book[] books = new Book[100];
    private int bookCount = 5; // Start with 5 predefined books

    public BookManagement() {
        createBooks();
    }
public Book getBookAt(int index) {
    if (index >= 0 && index < bookCount) {
        return books[index];
    }
    return null;
}
public Book[] getBooks() {
    return books;
}
public void setBookCount(int count) {
    this.bookCount = count;
}

public int getBookCount() {
    return bookCount;
}
public Book getBookByTitle(String title) {
    for (int i = 0; i < this.getBookCount(); i++) {
        Book b = this.getBookAt(i);
        if (b.getTitle().equals(title)) {
            return b;
        }
    }
    return null;
}

    public void createBooks() {
        books[0] = new Book("Basic Java", "Peter Lim", "799111", 25.0, "Programming", true);
        books[1] = new Book("JavaScript Essentials", "Tim Stevens", "799112", 30.0, "Web", false);
        books[2] = new Book("ABC of Database", "Alice Long", "799113", 20.0, "Database", true);
        books[3] = new Book("Python Starter", "Ravi Tan", "799114", 28.0, "Programming", true);
        books[4] = new Book("Network Basics", "Mei Wong", "799115", 35.0, "Networking", false);
    }

    public void bookMenu() {
        int choice;
        do {
            String menu = "Book Management Menu\n"
                    + "1. Display all books\n"
                    + "2. Search book by title\n"
                    + "3. Add new book\n"
                    + "4. Display total book costs\n"
                    + "5. Exit\n";
            String input = JOptionPane.showInputDialog(menu);
            if (input == null) return; // user cancel
            choice = Integer.parseInt(input);

            switch (choice) {
                case 1:
                    displayBooks();
                    break;
                case 2:
                    String title = JOptionPane.showInputDialog("Enter book title to search:");
                    searchBookByTitle(title);
                    break;
                case 3:
                    addNewBook();
                    break;
                case 4:
                    computeTotalCost();
                    break;
                case 5:
                    return;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Try again.");
            }
        } while (choice != 5);
    }

public void displayBooks() {
    StringBuilder sb = new StringBuilder();
    sb.append("<html><body>");
    sb.append("<h3>All Books in Library</h3>");
    sb.append("<table border='1' cellpadding='5' cellspacing='0'>");
    sb.append("<tr>")
      .append("<th>Title</th>")
      .append("<th>Author</th>")
      .append("<th>ISBN</th>")
      .append("<th>Price</th>")
      .append("<th>Category</th>")
      .append("<th>Available</th>")
      .append("</tr>");

    for (int i = 0; i < bookCount; i++) {
        Book b = books[i];
        sb.append("<tr>")
          .append("<td>").append(b.getTitle()).append("</td>")
          .append("<td>").append(b.getAuthor()).append("</td>")
          .append("<td>").append(b.getIsbn()).append("</td>")
          .append("<td>$").append(String.format("%.2f", b.getPrice())).append("</td>")
          .append("<td>").append(b.getCategory()).append("</td>")
          .append("<td>").append(b.isAvailable() ? "Yes" : "No").append("</td>")
          .append("</tr>");
    }

    sb.append("</table>");
    sb.append("</body></html>");

    JOptionPane.showMessageDialog(null, sb.toString());
}


    public void searchBookByTitle(String title) {
        boolean found = false;
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                Book book = books[i];
                String msg = "Book:\n"
                           + "Book Title: " + book.getTitle() + "\n"
                           + "Book Author: " + book.getAuthor() + "\n"
                           + "Available: " + (book.isAvailable() ? "true" : "false");
                JOptionPane.showMessageDialog(null, msg);
                found = true;
                break;
            }
        }
        if (!found) {
            SoundUtil_2.playSound("/LibraryManagment/error_message.wav");
            JOptionPane.showMessageDialog(null, "Cannot find the book \"" + title + "\".","Error", JOptionPane.ERROR_MESSAGE);
            
        }
    }

    public void addNewBook() {
        String msg = "<html><b><font color='green'>Book added successfully!</font></b></html>";

        String title = JOptionPane.showInputDialog("Enter Book Title:");
        String author = JOptionPane.showInputDialog("Enter Author Name:");
        String isbn = JOptionPane.showInputDialog("Enter the new book ISBN:");
        double price = Double.parseDouble(JOptionPane.showInputDialog("Enter the new book Price:"));
        String category = JOptionPane.showInputDialog("Enter the new book Category:");

        books[bookCount] = new Book(title, author, isbn, price, category, true);
        bookCount++;
        
        SoundUtil_2.playSound("/LibraryManagment/ding.wav");
        JOptionPane.showMessageDialog(null, msg);
        
    }
public boolean addBook(Book book) {
    if (bookCount < books.length) {
        books[bookCount] = book;
        bookCount++;
        return true;
    }
    return false; // Storage full
}

    public void computeTotalCost() {
        double total = 0;
        for (int i = 0; i < bookCount; i++) {
            total += books[i].price;
        }
        SoundUtil_2.playSound("/LibraryManagment/cash.wav");
        JOptionPane.showMessageDialog(null, "Total cost of books: $" + total);
    } 
public boolean deleteBookByTitle(String title, StudentManagement studentManager) {
    for (int i = 0; i < bookCount; i++) {
        if (books[i].getTitle().equalsIgnoreCase(title)) {
            // Step 1: Mark book as available
            books[i].setAvailable(true);

            // Step 2: Remove this book from all students' borrowed list
            studentManager.returnBookForAllStudents(title);

            // Step 3: Shift books in array
            for (int j = i; j < bookCount - 1; j++) {
                books[j] = books[j + 1];
            }
            books[bookCount - 1] = null;
            bookCount--;

            return true;
        }
    }
    return false; // Book not found
}

public void readBooksFromFile(String filename) {
    try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
        String line = br.readLine();
        if (line == null) return;

        int count = Integer.parseInt(line.replace(";", "").trim());
        bookCount = 0; // reset

        for (int i = 0; i < count; i++) {
            String bookLine = br.readLine();
            System.out.println("Reading line " + (i+1) + ": '" + bookLine + "'");
            if (bookLine == null) break;

            String[] parts = bookLine.split(";");
            System.out.println("Parts length: " + parts.length);
            if (parts.length >= 6) {
                String title = parts[0].trim();
                String author = parts[1].trim();
                String isbn = parts[2].trim();
                double price = Double.parseDouble(parts[3].trim());
                String category = parts[4].trim();
                boolean available = Boolean.parseBoolean(parts[5].trim());

                books[bookCount++] = new Book(title, author, isbn, price, category, available);
            }else {
        System.err.println("Invalid book line format: " + bookLine);
    }
        }
    } catch (IOException | NumberFormatException e) {
    JOptionPane.showMessageDialog(null, "Error reading book data: " + e.getMessage() + "\nCheck books.txt formatting.");
}

}

public void saveBooksToFile(String filename) {
    try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
        writer.println(bookCount + ";"); // ✅ Write the count as the first line

        for (int i = 0; i < bookCount; i++) {
            Book b = books[i];
            writer.println(b.getTitle() + ";" +
                           b.getAuthor() + ";" +
                           b.getIsbn() + ";" +
                           b.getPrice() + ";" +
                           b.getCategory() + ";" +
                           b.isAvailable());
        }
        System.out.println("Books saved to " + filename);
    } catch (IOException e) {
        System.out.println("Error writing to file: " + e.getMessage());
    }
}


}
