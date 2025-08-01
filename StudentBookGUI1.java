/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package JavaCA2;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 *
 * @author natha
 */

public class StudentBookGUI1 extends JFrame {

    
    private Student[] students = new Student[10]; // or however many students you want
private int studentCount = 0;

    private StudentManagement studentManager = new StudentManagement();
    private BookManagement bookManager = new BookManagement();

    private int currentStudentIndex = 0;
    private int currentBookIndex = 0;
    
    private Student lastSearchedStudent = null;

    
   public StudentBookGUI1() {
       initComponents();
       bookManager.readBooksFromFile("Books.txt"); 
       studentManager.readStudentsFromFile("students.txt");  // Load students from file
        displayStudent(currentStudentIndex); 
        displayBook(currentBookIndex);

}
   
private void displayStudent(int index) {
    Student s = studentManager.getStudentAt(index);
    if (s != null) {
        txtStudentName.setText(s.getName());
        txtStudentID.setText(s.getAdminNumber());
        lblStudentCounter.setText("Student " + (index + 1) + " of " + studentManager.getStudentCount());
    }
}
private void displayBook(int index) {
    int totalBooks = bookManager.getBookCount(); // get total books loaded

    // Check index bounds
    if (index < 0 || index >= totalBooks) {
        // Clear the fields if no book available at this index
        txtTitle.setText("");
        txtAuthor.setText("");
        txtISBN.setText("");
        txtPrice.setText("");
        txtCategory.setText("");
        Availability.setText("");
        lblBookCounter.setText("No books available");
        return;
    }

    // Get the book directly from bookManager
    Book b = bookManager.getBookAt(index);

    if (b != null) {
        txtTitle.setText(b.getTitle());
        txtAuthor.setText(b.getAuthor());
        txtISBN.setText(b.getIsbn());
        txtPrice.setText(String.valueOf(b.getPrice()));
        txtCategory.setText(b.getCategory());
        Availability.setText(String.valueOf(b.isAvailable()));
        lblBookCounter.setText("Book " + (index + 1) + " of " + totalBooks);
    } else {
        // Just in case book is null (shouldn't happen if index is valid)
        txtTitle.setText("Unknown");
        txtAuthor.setText("Unknown");
        txtISBN.setText("Unknown");
        txtPrice.setText("Unknown");
        txtCategory.setText("Unknown");
        Availability.setText("Unknown");
        lblBookCounter.setText("Book " + (index + 1) + " of " + totalBooks);
    }
}

private void updateBookCounter() {
    int totalBooks = bookManager.getBookCount();

    if (totalBooks > 0 && currentBookIndex >= 0 && currentBookIndex < totalBooks) {
        lblBookCounter.setText("Book " + (currentBookIndex + 1) + " of " + totalBooks);
    } else {
        lblBookCounter.setText("No books available");
    }
}


private void clearStudentDetails() {
    txtStudentName.setText("");
    txtStudentID.setText("");
    // Clear other student fields if any
}

private void displayStudentAtIndex(int index) {
    if (index >= 0 && index < studentManager.getStudentCount()) {
        Student student = studentManager.getStudentAt(index);
        txtStudentName.setText(student.getName());
       txtStudentID.setText(student.getAdminNumber());
        // You can also update the book list for the student here if needed
    } else {
        txtStudentName.setText("");
        txtStudentID.setText("");
        // Clear book-related fields if necessary
    }
}
private void clearStudentFields() {
    txtStudentName.setText("");
    txtStudentID.setText("");
    // Clear other fields if any
}
private void deleteStudentAtIndex(int index) {
    if (index < 0 || index >= studentManager.getStudentCount()) {
        JOptionPane.showMessageDialog(this, "Invalid student index.");
        return;
    }

    Student studentToDelete = studentManager.getStudentAt(index);

    // Step 1: Mark all borrowed books as available
    for (int i = 0; i < studentToDelete.getBookCount(); i++) {
        String title = studentToDelete.getBookAt(i); // you store by title
        Book borrowedBook = bookManager.getBookByTitle(title);
        if (borrowedBook != null) {
            borrowedBook.setAvailable(true); // mark it available again
        }
    }

    // Step 2: Remove student from the manager
    studentManager.removeStudent(index);

    // Step 3: Save changes to file
    studentManager.saveStudentsToFile("students.txt", bookManager); 
    bookManager.saveBooksToFile("Books.txt"); // optional if you save book state

    // Step 4: Adjust index and refresh UI
    if (studentManager.getStudentCount() == 0) {
        currentStudentIndex = 0;
    } else if (index >= studentManager.getStudentCount()) {
        currentStudentIndex = studentManager.getStudentCount() - 1; // last one
    } else {
        currentStudentIndex = index;
    }

    displayStudent(currentStudentIndex);
    displayBook(0);

    JOptionPane.showMessageDialog(this, "Student deleted successfully.");
    
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtStudentName = new javax.swing.JTextField();
        txtStudentID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        handleCreateStudent = new javax.swing.JButton();
        btnDeleteStudentActionPerformed = new javax.swing.JButton();
        btnPrevStudent = new javax.swing.JButton();
        btnNextStudentActionPerformed = new javax.swing.JButton();
        btnFirstStudent = new javax.swing.JButton();
        LastButton = new javax.swing.JButton();
        lblStudentCounter = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        searchByStudentRadio = new javax.swing.JRadioButton();
        searchByBookRadio = new javax.swing.JRadioButton();
        EnterFilterInput = new javax.swing.JTextField();
        SearchTextField = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txtTitle = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtAuthor = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtISBN = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtCategory = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        Availability = new javax.swing.JTextField();
        btnPrevBook = new javax.swing.JButton();
        btnNextBook = new javax.swing.JButton();
        btnFirstBook = new javax.swing.JButton();
        LastBookButton = new javax.swing.JButton();
        btnAddBookActionPerformed = new javax.swing.JButton();
        btnDeleteBook = new javax.swing.JButton();
        lblBookCounter = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        DisplayStudentInfoButton = new javax.swing.JButton();
        DisplayBookInfoButton = new javax.swing.JButton();
        ExitButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Name:");

        txtStudentName.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        txtStudentName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStudentNameActionPerformed(evt);
            }
        });

        txtStudentID.setToolTipText("");
        txtStudentID.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        txtStudentID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStudentIDActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("StudentID:");

        handleCreateStudent.setBackground(new java.awt.Color(204, 204, 204));
        handleCreateStudent.setText("Create");
        handleCreateStudent.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        handleCreateStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                handleCreateStudentActionPerformed(evt);
            }
        });

        btnDeleteStudentActionPerformed.setBackground(new java.awt.Color(204, 204, 204));
        btnDeleteStudentActionPerformed.setText("Delete");
        btnDeleteStudentActionPerformed.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnDeleteStudentActionPerformed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteStudentActionPerformedActionPerformed(evt);
            }
        });

        btnPrevStudent.setBackground(new java.awt.Color(204, 204, 204));
        btnPrevStudent.setText("Previous");
        btnPrevStudent.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnPrevStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrevStudentActionPerformed(evt);
            }
        });

        btnNextStudentActionPerformed.setBackground(new java.awt.Color(204, 204, 204));
        btnNextStudentActionPerformed.setText("Next");
        btnNextStudentActionPerformed.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnNextStudentActionPerformed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextStudentActionPerformedActionPerformed(evt);
            }
        });

        btnFirstStudent.setBackground(new java.awt.Color(204, 204, 204));
        btnFirstStudent.setText("First");
        btnFirstStudent.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnFirstStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFirstStudentActionPerformed(evt);
            }
        });

        LastButton.setBackground(new java.awt.Color(204, 204, 204));
        LastButton.setText("Last");
        LastButton.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        LastButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LastButtonActionPerformed(evt);
            }
        });

        lblStudentCounter.setText("Student 1 of 3");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGap(16, 16, 16)
                                    .addComponent(txtStudentName, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGap(18, 18, 18)
                                    .addComponent(txtStudentID, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGap(57, 57, 57)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(btnDeleteStudentActionPerformed, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(handleCreateStudent, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(btnPrevStudent, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(24, 24, 24)
                            .addComponent(btnNextStudentActionPerformed, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(btnFirstStudent, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(26, 26, 26)
                            .addComponent(LastButton, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblStudentCounter, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(318, 318, 318)))
                .addContainerGap(146, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(lblStudentCounter)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtStudentName, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(handleCreateStudent, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtStudentID, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(btnDeleteStudentActionPerformed, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPrevStudent, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNextStudentActionPerformed, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFirstStudent, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LastButton, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Search:");

        searchByStudentRadio.setText("By Student");
        searchByStudentRadio.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        searchByStudentRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchByStudentRadioActionPerformed(evt);
            }
        });

        searchByBookRadio.setText("By Book");

        EnterFilterInput.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        EnterFilterInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EnterFilterInputActionPerformed(evt);
            }
        });

        SearchTextField.setBackground(new java.awt.Color(255, 255, 51));
        SearchTextField.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        SearchTextField.setText("Search");
        SearchTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchTextFieldActionPerformed(evt);
            }
        });
        SearchTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                SearchTextFieldKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(EnterFilterInput, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(searchByStudentRadio, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(searchByBookRadio, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(SearchTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(88, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(searchByStudentRadio)
                    .addComponent(searchByBookRadio))
                .addGap(18, 18, 18)
                .addComponent(EnterFilterInput, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addComponent(SearchTextField)
                .addGap(24, 24, 24))
        );

        jPanel4.setBackground(new java.awt.Color(0, 255, 255));

        jPanel3.setBackground(new java.awt.Color(102, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Title: ");

        txtTitle.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        txtTitle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTitleActionPerformed(evt);
            }
        });

        jLabel6.setText("Author:");

        txtAuthor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAuthorActionPerformed(evt);
            }
        });

        jLabel7.setText("ISBN:");

        jLabel8.setText("Price:");

        jLabel9.setText("Category:");

        jLabel10.setText("Available:");

        btnPrevBook.setBackground(new java.awt.Color(153, 153, 153));
        btnPrevBook.setText("Previous");
        btnPrevBook.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnPrevBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrevBookActionPerformed(evt);
            }
        });

        btnNextBook.setBackground(new java.awt.Color(153, 153, 153));
        btnNextBook.setText("Next");
        btnNextBook.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnNextBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextBookActionPerformed(evt);
            }
        });

        btnFirstBook.setBackground(new java.awt.Color(153, 153, 153));
        btnFirstBook.setText("First");
        btnFirstBook.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnFirstBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFirstBookActionPerformed(evt);
            }
        });

        LastBookButton.setBackground(new java.awt.Color(153, 153, 153));
        LastBookButton.setText("Last");
        LastBookButton.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        LastBookButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LastBookButtonActionPerformed(evt);
            }
        });

        btnAddBookActionPerformed.setBackground(new java.awt.Color(153, 153, 153));
        btnAddBookActionPerformed.setText("Add New Book");
        btnAddBookActionPerformed.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnAddBookActionPerformed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddBookActionPerformedActionPerformed(evt);
            }
        });

        btnDeleteBook.setBackground(new java.awt.Color(153, 153, 153));
        btnDeleteBook.setText("Delete Book");
        btnDeleteBook.setToolTipText("");
        btnDeleteBook.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnDeleteBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteBookActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnPrevBook, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnNextBook, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(btnFirstBook, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(LastBookButton, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(80, 80, 80))
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtTitle, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                            .addComponent(txtAuthor)
                            .addComponent(txtISBN)
                            .addComponent(txtPrice)
                            .addComponent(txtCategory)
                            .addComponent(Availability))
                        .addGap(59, 59, 59)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnAddBookActionPerformed, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE)
                            .addComponent(btnDeleteBook, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(58, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(txtAuthor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(btnAddBookActionPerformed, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(txtISBN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(16, 16, 16))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnDeleteBook, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(Availability, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPrevBook, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNextBook, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFirstBook, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LastBookButton, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        lblBookCounter.setText("Book 1 of 3");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(lblBookCounter, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(lblBookCounter)
                .addGap(3, 3, 3)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 255));
        jLabel4.setText("Student and Book Management");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setText("Search Result:");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        DisplayStudentInfoButton.setBackground(new java.awt.Color(51, 51, 255));
        DisplayStudentInfoButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        DisplayStudentInfoButton.setForeground(new java.awt.Color(255, 255, 255));
        DisplayStudentInfoButton.setText("Display Student Information");
        DisplayStudentInfoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DisplayStudentInfoButtonActionPerformed(evt);
            }
        });

        DisplayBookInfoButton.setBackground(new java.awt.Color(51, 51, 255));
        DisplayBookInfoButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        DisplayBookInfoButton.setForeground(new java.awt.Color(255, 255, 255));
        DisplayBookInfoButton.setText("Display Book Information");
        DisplayBookInfoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DisplayBookInfoButtonActionPerformed(evt);
            }
        });

        ExitButton.setBackground(new java.awt.Color(51, 51, 255));
        ExitButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ExitButton.setForeground(new java.awt.Color(255, 255, 255));
        ExitButton.setText("Exit");
        ExitButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(488, 488, 488)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 384, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1)
                            .addComponent(DisplayBookInfoButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(DisplayStudentInfoButton, javax.swing.GroupLayout.DEFAULT_SIZE, 265, Short.MAX_VALUE)
                            .addComponent(ExitButton, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(578, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(DisplayStudentInfoButton)
                        .addGap(18, 18, 18)
                        .addComponent(DisplayBookInfoButton)
                        .addGap(18, 18, 18)
                        .addComponent(ExitButton))
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(561, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtStudentNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStudentNameActionPerformed

    private void txtStudentIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStudentIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStudentIDActionPerformed

    private void handleCreateStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_handleCreateStudentActionPerformed
  String name = txtStudentName.getText().trim();
    String adminNumber = txtStudentID.getText().trim();

    // 🧼 Step 1: Validate inputs
    if (name.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Student name cannot be empty!", "Input Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    if (adminNumber.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Admin number cannot be empty!", "Input Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // 🔍 Step 2: Check for duplicate Admin Number
    for (int i = 0; i < studentManager.getStudentCount(); i++) {
        Student s = studentManager.getStudentAt(i);
        if (s != null && s.getAdminNumber().equalsIgnoreCase(adminNumber)) {
            JOptionPane.showMessageDialog(this, "A student with this Admin Number already exists.", "Duplicate Entry", JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    // ✅ Step 3: Add student to manager
    boolean added = studentManager.addStudent(adminNumber, name);

    if (added) {
        // 💾 Step 4: Append to file
        try (PrintWriter writer = new PrintWriter(new FileWriter("students.txt", true))) {
            writer.println(name + ";" + adminNumber + ";");
            writer.println("0;"); // 0 books borrowed
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving student to file.", "File Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return;
        }

        // 🎉 Step 5: Success message and clear inputs
        JOptionPane.showMessageDialog(this, "Student created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        txtStudentName.setText("");
        txtStudentID.setText("");
    } else {
        JOptionPane.showMessageDialog(this, "Failed to add student. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_handleCreateStudentActionPerformed

    private void btnPrevStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrevStudentActionPerformed
        if (currentStudentIndex > 0) {
        currentStudentIndex--;
        currentBookIndex = 0; // Reset to first book of the new student
        displayStudent(currentStudentIndex); // Show previous student
        displayBook(currentBookIndex);       // Show their first book
    } else {
        JOptionPane.showMessageDialog(this, "This is the first student.");
    }
    }//GEN-LAST:event_btnPrevStudentActionPerformed

    private void btnNextStudentActionPerformedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextStudentActionPerformedActionPerformed
    // TODO add your handling code here:
if (currentStudentIndex < studentManager.getStudentCount() - 1) {
        currentStudentIndex++;
        displayStudent(currentStudentIndex);
    } else {
        JOptionPane.showMessageDialog(this, "This is the last student.");
    }
    }//GEN-LAST:event_btnNextStudentActionPerformedActionPerformed

    private void txtTitleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTitleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTitleActionPerformed

    private void DisplayStudentInfoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DisplayStudentInfoButtonActionPerformed
        // TODO add your handling code here:
        if (lastSearchedStudent == null) {
        jTextArea1.setText("No student selected. Please search first.");
        return;
    }

    StringBuilder info = new StringBuilder();
    info.append("=== Student Info ===\n");
    info.append("Name: ").append(lastSearchedStudent.getName()).append("\n");
    info.append("Admin Number: ").append(lastSearchedStudent.getAdminNumber()).append("\n");
    info.append("Books Borrowed (").append(lastSearchedStudent.getBookCount()).append("):\n");

    for (int i = 0; i < lastSearchedStudent.getBookCount(); i++) {
        info.append("- ").append(lastSearchedStudent.getBookAt(i)).append("\n");
    }

    jTextArea1.setText(info.toString());
    }//GEN-LAST:event_DisplayStudentInfoButtonActionPerformed

    private void txtAuthorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAuthorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAuthorActionPerformed

    private void btnAddBookActionPerformedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddBookActionPerformedActionPerformed
  String title = txtTitle.getText().trim();
    String author = txtAuthor.getText().trim();
    String isbn = txtISBN.getText().trim();
    String priceStr = txtPrice.getText().trim();
    String category = txtCategory.getText().trim();

    // Check for empty fields
    if (title.isEmpty() || author.isEmpty() || isbn.isEmpty() || priceStr.isEmpty() || category.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in all fields.");
        return;
    }

    // Validate price
    double price;
    try {
        price = Double.parseDouble(priceStr);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid price format.");
        return;
    }

    // Create book and add it
    Book newBook = new Book(title, author, isbn, price, category, true);

    boolean success = bookManager.addBook(newBook);

    if (success) {
        bookManager.saveBooksToFile("Books.txt");
        JOptionPane.showMessageDialog(this, "Book added successfully!");
        txtTitle.setText("");
        txtAuthor.setText("");
        txtISBN.setText("");
        txtPrice.setText("");
        txtCategory.setText("");
        Availability.setText("True"); // Default availability
    } else {
        JOptionPane.showMessageDialog(this, "Book storage full. Cannot add more books.");
    }
    }//GEN-LAST:event_btnAddBookActionPerformedActionPerformed

    private void btnDeleteStudentActionPerformedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteStudentActionPerformedActionPerformed
 if (currentStudentIndex < 0 || currentStudentIndex >= studentManager.getStudentCount()) {
        JOptionPane.showMessageDialog(this, "No student selected for deletion.", "Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    Student studentToDelete = studentManager.getStudentAt(currentStudentIndex);
    String message = "Are you sure you want to delete student:\n" +
                     studentToDelete.getName() + " (" + studentToDelete.getAdminNumber() + ")?";

    int confirm = JOptionPane.showConfirmDialog(this, message, "Confirm Deletion", JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        deleteStudentAtIndex(currentStudentIndex);  // No boolean
//        JOptionPane.showMessageDialog(this, "Student deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);

        // Optional cleanup
        jTextArea1.setText("");
        txtStudentName.setText("");
        txtStudentID.setText("");
        currentStudentIndex = -1;
    }    
    }//GEN-LAST:event_btnDeleteStudentActionPerformedActionPerformed

    private void btnDeleteBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteBookActionPerformed
     String title = txtTitle.getText().trim();

    if (title.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter the title of the book to delete.");
        return;
    }

    boolean success = bookManager.deleteBookByTitle(title, studentManager);

    if (success) {
        bookManager.saveBooksToFile("Books.txt");
        studentManager.saveStudentsToFile("Students.txt", bookManager);
        JOptionPane.showMessageDialog(this, "Book deleted successfully.");
        txtTitle.setText("");
        txtAuthor.setText("");
        txtISBN.setText("");
        txtPrice.setText("");
        txtCategory.setText("");
        Availability.setText("");
    } else {
        JOptionPane.showMessageDialog(this, "Book not found.");
    }
    }//GEN-LAST:event_btnDeleteBookActionPerformed

    private void SearchTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchTextFieldActionPerformed
     // TODO add your handling code here:
   String keyword = EnterFilterInput.getText().trim().toLowerCase();

    if (searchByStudentRadio.isSelected()) {
        boolean found = false;

        for (int i = 0; i < studentManager.getStudentCount(); i++) {
            Student s = studentManager.getStudentAt(i);
            if (s != null && s.getName().toLowerCase().contains(keyword)) {
                lastSearchedStudent = s; // Save the matched student

                StringBuilder result = new StringBuilder();
                result.append(s.getName()).append(" : ").append(s.getAdminNumber());
                jTextArea1.setText(result.toString());

                found = true;
                break;
            }
        }

        if (!found) {
            lastSearchedStudent = null;
            jTextArea1.setText("No matching student found.");
        }
    } 
    else if (searchByBookRadio.isSelected()) {
        boolean bookExists = false;
        boolean isBorrowed = false;
        String borrowerName = "";
        String adminNo = "";

        StringBuilder result = new StringBuilder();
        String keywordLower = keyword.toLowerCase();

        // Check if any student has borrowed the book
        for (int i = 0; i < studentManager.getStudentCount(); i++) {
            Student s = studentManager.getStudentAt(i);
            if (s != null) {
                for (int j = 0; j < s.getBookCount(); j++) {
                    String bookTitle = s.getBookAt(j);
                    if (bookTitle.toLowerCase().contains(keywordLower)) {
                        bookExists = true;
                        isBorrowed = true;
                        borrowerName = s.getName();
                        adminNo = s.getAdminNumber();
                        break;
                    }
                }
            }
            if (isBorrowed) break;
        }

        // Look for book details in the master book list
        for (int i = 0; i < bookManager.getBookCount(); i++) {
            Book b = bookManager.getBookAt(i);
            if (b != null && b.getTitle().toLowerCase().contains(keywordLower)) {
                bookExists = true;

                result.append("Book: ").append(b.getTitle()).append("\n");
                result.append("Author: ").append(b.getAuthor()).append("\n");

                if (isBorrowed) {
                    result.append("Availability: Borrowed by ").append(borrowerName)
                          .append(" (").append(adminNo).append(")");
                } else {
                    result.append("Availability: Available");
                }
                break;
            }
        }

        if (bookExists) {
            jTextArea1.setText(result.toString());
        } else {
            jTextArea1.setText("No matching book found.");
        }
    } 
    else {
        jTextArea1.setText("Please select a search option.");
    }
    }//GEN-LAST:event_SearchTextFieldActionPerformed

    private void SearchTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SearchTextFieldKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_SearchTextFieldKeyTyped

    private void btnPrevBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrevBookActionPerformed
        // TODO add your handling code here:
        if (currentBookIndex > 0) {
        currentBookIndex--;
        displayBook(currentBookIndex);
        updateBookCounter();
    } else {
        JOptionPane.showMessageDialog(this, "This is the first book.");
    }
    }//GEN-LAST:event_btnPrevBookActionPerformed

    private void btnFirstBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFirstBookActionPerformed
        // TODO add your handling code here:
        if (bookManager.getBookCount() > 0) {
        currentBookIndex = 0; // reset to first book
        displayBook(currentBookIndex);
        updateBookCounter();
    } else {
        JOptionPane.showMessageDialog(this, "No books available.");
    }
    }//GEN-LAST:event_btnFirstBookActionPerformed

    private void btnFirstStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFirstStudentActionPerformed
        // TODO add your handling code here:
        currentStudentIndex = 0;
    displayStudent(currentStudentIndex);
    }//GEN-LAST:event_btnFirstStudentActionPerformed

    private void btnNextBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextBookActionPerformed
        // TODO add your handling code here:
if (currentBookIndex < bookManager.getBookCount() - 1) {
        currentBookIndex++;
        displayBook(currentBookIndex);
        updateBookCounter();
    } else {
        JOptionPane.showMessageDialog(this, "This is the last book.");
    }
    }//GEN-LAST:event_btnNextBookActionPerformed

    private void LastBookButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LastBookButtonActionPerformed
          if (bookManager.getBookCount() > 0) {
        currentBookIndex = bookManager.getBookCount() - 1;
        displayBook(currentBookIndex);
        updateBookCounter();
    } else {
        JOptionPane.showMessageDialog(this, "No books available.");
    }
    }//GEN-LAST:event_LastBookButtonActionPerformed

    private void LastButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LastButtonActionPerformed
        // TODO add your handling code here:
        currentStudentIndex = studentManager.getStudentCount() - 1;
    displayStudent(currentStudentIndex);
    }//GEN-LAST:event_LastButtonActionPerformed

    private void ExitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitButtonActionPerformed
        // TODO add your handling code here:
// Save student and book data before exiting
    studentManager.saveStudentsToFile("students.txt", bookManager);
    bookManager.saveBooksToFile("books.txt");

    // Show termination message
    JOptionPane.showMessageDialog(this, "Program Terminate Thank you");

    // Exit the program
    System.exit(0);
    }//GEN-LAST:event_ExitButtonActionPerformed

    private void searchByStudentRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchByStudentRadioActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_searchByStudentRadioActionPerformed

    private void EnterFilterInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EnterFilterInputActionPerformed
  
    }//GEN-LAST:event_EnterFilterInputActionPerformed

    private void DisplayBookInfoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DisplayBookInfoButtonActionPerformed
        // TODO add your handling code here:
         String keyword = EnterFilterInput.getText().trim().toLowerCase();

    if (keyword.isEmpty()) {
        jTextArea1.setText("Please enter a book title to display.");
        return;
    }

    boolean bookFound = false;
    boolean isBorrowed = false;
    String borrowerName = "";
    String adminNo = "";
    Book foundBook = null;

    // Check if any student has borrowed the book
    for (int i = 0; i < studentManager.getStudentCount(); i++) {
        Student s = studentManager.getStudentAt(i);
        if (s != null) {
            for (int j = 0; j < s.getBookCount(); j++) {
                String bookTitle = s.getBookAt(j);
                if (bookTitle.toLowerCase().contains(keyword)) {
                    isBorrowed = true;
                    borrowerName = s.getName();
                    adminNo = s.getAdminNumber();
                    break;
                }
            }
        }
        if (isBorrowed) break;
    }

    // Find book in master list
    for (int i = 0; i < bookManager.getBookCount(); i++) {
        Book b = bookManager.getBookAt(i);
        if (b != null && b.getTitle().toLowerCase().contains(keyword)) {
            foundBook = b;
            bookFound = true;
            break;
        }
    }

    if (bookFound && foundBook != null) {
        StringBuilder result = new StringBuilder();
        result.append("Book: ").append(foundBook.getTitle()).append("\n");
        result.append("Author: ").append(foundBook.getAuthor()).append("\n");
        result.append("ISBN: ").append(foundBook.getIsbn()).append("\n");
        result.append("Price: ").append(foundBook.getPrice()).append("\n");
        result.append("Category: ").append(foundBook.getCategory()).append("\n");

        if (isBorrowed) {
            result.append("Availability: Borrowed by ").append(borrowerName)
                  .append(" (").append(adminNo).append(")");
        } else {
            result.append("Availability: Available");
        }

        jTextArea1.setText(result.toString());
    } else {
        jTextArea1.setText("Book not found.");
    }
    }//GEN-LAST:event_DisplayBookInfoButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(StudentBookGUI1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StudentBookGUI1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StudentBookGUI1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentBookGUI1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentBookGUI1().setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Availability;
    private javax.swing.JButton DisplayBookInfoButton;
    private javax.swing.JButton DisplayStudentInfoButton;
    private javax.swing.JTextField EnterFilterInput;
    private javax.swing.JButton ExitButton;
    private javax.swing.JButton LastBookButton;
    private javax.swing.JButton LastButton;
    private javax.swing.JButton SearchTextField;
    private javax.swing.JButton btnAddBookActionPerformed;
    private javax.swing.JButton btnDeleteBook;
    private javax.swing.JButton btnDeleteStudentActionPerformed;
    private javax.swing.JButton btnFirstBook;
    private javax.swing.JButton btnFirstStudent;
    private javax.swing.JButton btnNextBook;
    private javax.swing.JButton btnNextStudentActionPerformed;
    private javax.swing.JButton btnPrevBook;
    private javax.swing.JButton btnPrevStudent;
    private javax.swing.JButton handleCreateStudent;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel lblBookCounter;
    private javax.swing.JLabel lblStudentCounter;
    private javax.swing.JRadioButton searchByBookRadio;
    private javax.swing.JRadioButton searchByStudentRadio;
    private javax.swing.JTextField txtAuthor;
    private javax.swing.JTextField txtCategory;
    private javax.swing.JTextField txtISBN;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtStudentID;
    private javax.swing.JTextField txtStudentName;
    private javax.swing.JTextField txtTitle;
    // End of variables declaration//GEN-END:variables
}
