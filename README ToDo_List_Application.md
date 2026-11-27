# To-Do List Application (Java GUI)

## 1. Project Overview
The To-Do List Application is a desktop GUI program developed using Java. It helps users manage everyday tasks through a simple graphical interface.

## 2. Objectives
- Add tasks to a list.
- View all added tasks.
- Mark tasks as completed.
- Edit an existing task.
- Delete a task.

## 3. Technologies Used
- Programming Language: Java
- GUI: Java Swing
- AWT: Layout managers, colors, fonts, and graphical components
- IDE: IntelliJ IDEA / Eclipse / NetBeans / VS Code (any Java-supported IDE)

## 4. Java GUI Concepts Used
- **Swing:** `JFrame`, `JPanel`, `JLabel`, `JTextField`, `JButton`, `JList`, `DefaultListModel`, `JScrollPane`, and `JOptionPane`.
- **AWT:** `BorderLayout`, `FlowLayout`, `GridLayout`, `Color`, and `Font`.
- **Event Handling:** `ActionListener` is used to respond to button clicks and Enter key presses.
- **Layout Managers:** `BorderLayout` arranges the main sections, `FlowLayout` arranges the task input controls, and `GridLayout` arranges action buttons.
- **Event Dispatch Thread:** `SwingUtilities.invokeLater()` starts the GUI safely on Swing's event thread.

## 5. Features
1. Add Task – adds the text entered in the input field.
2. Mark Completed – adds a `[Completed]` label to the selected task.
3. Edit Task – opens a dialog to update the selected task.
4. Delete Task – removes the selected task.
5. Input Validation – displays a warning if the task is empty or no task is selected.

## 6. Project Structure
```text
ToDo_List_Application/
├── ToDoListApp.java
└── README.md
```

## 7. Requirements
- JDK 8 or later
- Any Java IDE, or Command Prompt / Terminal

## 8. How to Compile and Run

### Using Command Prompt / Terminal
1. Open the folder containing `ToDoListApp.java`.
2. Compile the program:
   ```bash
   javac ToDoListApp.java
   ```
3. Run the program:
   ```bash
   java ToDoListApp
   ```

### Using an IDE
1. Create or open a Java project.
2. Add `ToDoListApp.java` to the source folder.
3. Run the `ToDoListApp` class.

## 9. Expected Output
A window titled **To-Do List Application** opens with:
- A heading: **MY TO-DO LIST**
- A text field to enter a task
- An **Add Task** button
- A task list area
- **Mark Completed**, **Edit Task**, and **Delete Task** buttons
- A status message at the bottom

Example interaction:
1. Enter `Complete Java assignment` and click **Add Task**.
2. Enter `Prepare project report` and click **Add Task**.
3. Select `Complete Java assignment` and click **Mark Completed**.
4. Select `Prepare project report` and click **Edit Task** or **Delete Task**.

Example task list:
```text
[Completed] Complete Java assignment
Prepare project report
```

## 10. Limitations
- Tasks are stored in memory only.
- Tasks are cleared when the application is closed.
- This version is designed for a single user on one computer.

## 11. Future Enhancements
- Save tasks to a file or database.
- Add due dates and priority levels.
- Add search and filter options.
- Add separate views for pending and completed tasks.

## 12. Conclusion
The To-Do List Application demonstrates the use of Java Swing and AWT to build a desktop GUI. It uses event handling to perform task operations and layout managers to organize the interface.
