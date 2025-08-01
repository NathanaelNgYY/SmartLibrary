/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JavaCA2;
import javax.swing.*;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;
/**
 *
 * @author natha
 */

public class StudentManagement {
    private final Student[] students;
    private int studentCount;
    private final int MAX_STUDENTS = 100;
    
    
    // Constructor
    public StudentManagement() {
     students = new Student[MAX_STUDENTS];
    studentCount = 0;
    
    }
    
    public Student[] getAllStudents(){
        return students;
    }
  
    // Initialize with at least 8 students as required
//    private void initializeStudents() {
//        students[studentCount++] = new Student("P111111", "John Tan");
//        students[studentCount++] = new Student("P222222", "Peter Goh");
//        students[studentCount++] = new Student("P333333", "Jack Lim");
//        students[studentCount++] = new Student("P345090", "Sarah Lee");
//        students[studentCount++] = new Student("P456789", "Michael Chen");
//        students[studentCount++] = new Student("P234567", "Lisa Ng");
//        students[studentCount++] = new Student("P123456", "Kevin Ong");
//        students[studentCount++] = new Student("P345890", "Rachel Teo");
//    }
//    
    // Display all students
//    public void displayAllStudents() {
//        if (studentCount == 0) {
//            JOptionPane.showMessageDialog(null, "No students found.");
//            return;
//        }
//        
//        StringBuilder studentList = new StringBuilder();
//        studentList.append("=== ALL STUDENTS ===\n\n");
//        studentList.append(String.format("%-15s %-20s\n", "Admin Number", "Name"));
//        studentList.append("=====================================\n");
//        
//        for (int i = 0; i < studentCount; i++) {
//            studentList.append(String.format("%-15s %-20s\n", 
//                students[i].getAdminNumber(), 
//                students[i].getName()));
//        }
//        
//        JOptionPane.showMessageDialog(null, studentList.toString());
//    }
//    
    // Search student by name
    public void searchStudentByName() {
        String searchName = JOptionPane.showInputDialog("Enter student name to search:");
        
        if (searchName == null || searchName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter a valid name.");
            return;
        }
        
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getName().equalsIgnoreCase(searchName.trim())) {
                String result = """
                                Student Found:
                                Admin Number: """  + " " + students[i].getAdminNumber() + "\n" +
                               "Name: " + students[i].getName();
                JOptionPane.showMessageDialog(null, result);
                return;
            }
        }
        
  
        
        JOptionPane.showMessageDialog(null, "Cannot find the student \"" + searchName + "\"." , "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    public Student getStudentByID(String id){
        for(Student s : students){
            if (s != null && s.getAdminNumber().equals(id)){
            return s;
            }
        }
        return null;
    }
    public int getStudentCount() {
    return studentCount;
}

public Student getStudentAt(int index) {
    if (index >= 0 && index < studentCount) {
        return students[index];
    }
    return null;
}

    public boolean deleteStudentID(String id){
        for(int i = 0; i < students.length; i++){
            if(students[i] != null && students[i].getAdminNumber().equals(id)){
                students[i] = null; 
                return true;
            }
        }
        return false;
    }
    // Add new student
public boolean addStudent(String adminNumber, String name) {
    if (studentCount >= MAX_STUDENTS) {
        JOptionPane.showMessageDialog(null, "Maximum number of students reached.");
        return false;
    }

    // Check if admin number already exists
    for (int i = 0; i < studentCount; i++) {
        if (students[i].getAdminNumber().equalsIgnoreCase(adminNumber.trim())) {
            JOptionPane.showMessageDialog(null, "Admin number already exists.");
            return false;
        }
    }

    students[studentCount] = new Student(adminNumber.trim(), name.trim());
    studentCount++;
    return true;
}

    
    // Display total number of students
    public void displayTotalStudents() {
        JOptionPane.showMessageDialog(null, "Total number of students: " + studentCount);
    }
    
    
    // Student Management Menu
//    public void showStudentManagementMenu() {
//        while (true) {
//            String menu = """
//                          === STUDENT MANAGEMENT ===
//                          
//                          Enter your option: 
//                          
//                          1. Display all students
//                          2. Search student by name
//                          3. Add new student
//                          4. Display total number of students
//                          5. Exit
//                          
//                          Please select an option:""";
//            
//            String choice = JOptionPane.showInputDialog(menu);
//            
//            if (choice == null) {
//                break; // User clicked cancel
//            }
//            
//            try {
//                int option = Integer.parseInt(choice);
//                
//                switch (option) {
////                    case 1 -> displayAllStudents();
//                    case 2 -> searchStudentByName();
//                   case 3 -> {
//    String adminNumber = JOptionPane.showInputDialog("Enter Admin Number:");
//    String name = JOptionPane.showInputDialog("Enter Student Name:");
//    addStudent(adminNumber, name);
//}
//
//                    case 4 -> displayTotalStudents();
//                    case 5 -> {
//                        return; // Exit to main menu
//                    }
//                    default -> JOptionPane.showMessageDialog(null, "Invalid option. Please select 1-5.");
//                }
//            } catch (NumberFormatException e) {
//                JOptionPane.showMessageDialog(null, "Please enter a valid number (1-5).");
//            }
//        }
//    
    public void removeStudent(int index) {
    if (index >= 0 && index < studentCount) {
        for (int i = index; i < studentCount - 1; i++) {
            students[i] = students[i + 1]; // Shift left
        }
        students[studentCount - 1] = null;
        studentCount--;
    }
}
public void returnBookForAllStudents(String title) {
    for (int i = 0; i < studentCount; i++) {
        students[i].returnBook(title); // Student class should handle book return
    }
}


public void readStudentsFromFile(String filename) {

    try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
        String line;

        // First line could be total students count or not used here, so skip if needed
        // But your format seems to start directly with student info, so no skip here

        while ((line = reader.readLine()) != null) {
            // Split student info line: "Name;AdminNumber;"
            String[] studentInfo = line.split(";");
            if (studentInfo.length < 2) continue;

            String name = studentInfo[0].trim();
            String admin = studentInfo[1].trim();

            Student student = new Student(admin, name);
System.out.println(name + admin);
            // Read next line for number of books, remove semicolon and trim
            line = reader.readLine();
            if (line == null) break;
            int bookCount = Integer.parseInt(line.replace(";", "").trim());

            // Read N books
            for (int i = 0; i < bookCount; i++) {
                line = reader.readLine();
                if (line == null) break;

                String[] bookData = line.split(";");
                if (bookData.length < 5) continue;

                // parse book data properly, category is last string, available set true for now
                Book book = new Book(
                    bookData[0].trim(),   // title
                    bookData[1].trim(),   // author
                    bookData[2].trim(),   // isbn
                    Double.parseDouble(bookData[3].trim()),  // price
                    bookData[4].trim(),   // category
                    true                  // available
                );

                student.borrowBook(book);
            }

            students[studentCount++] = student;
        }

    } catch (IOException | NumberFormatException e) {
        System.out.println("Error reading student file: " + e.getMessage());
    }
}


public void saveStudentsToFile(String filename,BookManagement bookManager ) {
    try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            if (s == null) continue;

            // Write student name and admin number separated by semicolon
            writer.println(s.getName() + ";" + s.getAdminNumber() + ";");
            
            // Write number of books borrowed by student
            writer.println(s.getBookCount() + ";");
            
            // Write each borrowed book's info (assume title only)
            for (int j = 0; j < s.getBookCount(); j++) {
    String bookTitle = s.getBookAt(j);
    Book b = bookManager.getBookByTitle(bookTitle);
    if (b != null) {
        writer.println(b.getTitle() + ";" + b.getAuthor() + ";" + b.getIsbn() + ";" + b.getPrice() + ";" + b.getCategory() + ";");
    }
}

        }
        System.out.println("Students saved to " + filename);
    } catch (IOException e) {
        System.out.println("Error writing students to file: " + e.getMessage());
    }
}


}
