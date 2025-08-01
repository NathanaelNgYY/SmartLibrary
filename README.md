📚 Mini Library System – Student and Book Management

🧠 Objective
To enhance the Mini Library System developed in Assignment 1 by implementing features related to student and book management, including GUI functionality, file I/O, search operations, and create/delete functionalities using Java Swing and arrays.

🖥️ System Overview
This application is a Java-based GUI program developed using NetBeans IDE, which simulates a Mini Library System that allows managing student and book records with file persistence.

🔧 Features Implemented (Member B Scope)
✅ GUI Functionality
Designed intuitive user interfaces using JLabel, JTextField, JTextArea, JButton, JRadioButton, JCheckBox, and JPanel.

Implemented navigation features to browse student and book data independently:

First, Previous, Next, Last for Students

First, Previous, Next, Last for Books

✅ File Input / Output
Reads from:

students.txt → Loads student info and borrowed books at program start.

books.txt → Loads complete book inventory and availability.

Writes to:

students.txt and books.txt before program exit to persist updates.

✅ Student and Book Operations
Create New Student

Input: Student name and ID

Action: Initializes a new student with no books, adds to student array.

Create New Book

Input: Title, Author, ISBN, Price, Category

Action: Adds new book to inventory with Available = true.

Delete Student

Action:

Returns all borrowed books (sets their availability to true).

Removes the student from the array.

Delete Book

Action:

Updates any student who borrowed the book.

Removes book from book array.

Search Functionality

Search by Student Name or ID.

Search by Book Title or ISBN.

Displays relevant details if found, or “not found” message if invalid.

Display Info

Student Info: Name, ID, borrowed books.

Book Info: Title, Author, ISBN, Price, Category, Availability.

Exit Program

Saves current state of students and books to text files.

Shows termination message: “Program Terminate. Thank You!”

