Library Management System (Java)
A simple console-based Library Management System written in Java. It uses core OOP concepts and an ArrayList to store books in memory.

Features
Add a new book

View all books with status (Available / Issued)

Issue a book

Return a book

Search books by title keyword

Project Structure
text
LibraryManagement/
|-- Book.java      # Book model (id, title, author, issued status)
|-- Library.java   # Library logic (add, show, issue, return, search)
|-- Main.java      # Menu-driven entry point
|-- README.md
Requirements
JDK 8 or higher

Any editor or terminal (VS Code, IntelliJ, Eclipse, etc.)

How to Run
From the terminal
bash
javac *.java
java Main
From VS Code
Install the Extension Pack for Java.

Open the project folder (File > Open Folder).

Open Main.java and click Run above the main() method (or press F5).

Menu Options
Option	Action
1	Add Book
2	Show Books
3	Issue Book
4	Return Book
5	Search Book
0	Exit
Sample Output
text
--- Library Menu ---
1. Add Book
2. Show Books
3. Issue Book
4. Return Book
5. Search Book
0. Exit
Enter choice:
Concepts Used
Classes and objects

Encapsulation basics

ArrayList collection

Scanner for user input

switch and do-while loops

Limitations
Data is stored in memory only and is lost when the program exits.

No input validation for non-numeric entries.

Future Improvements
Save data to a file or database (JDBC / MySQL)

Add user/member management

Add due dates and fine calculation

Build a GUI with Swing or JavaFX

Author
 Aditya singh from abesec ghaziabad
