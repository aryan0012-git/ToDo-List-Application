import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * To-Do List Application
 * Concepts: Java Swing, AWT, event handling, and layout managers.
 */
public class ToDoListApp extends JFrame {

    private final JTextField taskField;
    private final DefaultListModel<String> taskModel;
    private final JList<String> taskList;
    private final JLabel statusLabel;

    public ToDoListApp() {
        setTitle("To-Do List Application");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // AWT layout manager: BorderLayout
        setLayout(new BorderLayout(10, 10));

        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
        mainPanel.setBorder(new EmptyBorder(18, 18, 18, 18));
        mainPanel.setBackground(new Color(245, 248, 252));
        add(mainPanel, BorderLayout.CENTER);

        JLabel heading = new JLabel("MY TO-DO LIST", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(new Color(35, 65, 105));
        mainPanel.add(heading, BorderLayout.NORTH);

        // Input area uses FlowLayout.
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        inputPanel.setOpaque(false);

        taskField = new JTextField(23);
        taskField.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton addButton = new JButton("Add Task");
        styleButton(addButton);

        inputPanel.add(taskField);
        inputPanel.add(addButton);

        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);
        taskList.setFont(new Font("Arial", Font.PLAIN, 15));
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskList.setFixedCellHeight(32);

        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Your Tasks"));

        // Center area uses BorderLayout.
        JPanel centerPanel = new JPanel(new BorderLayout(5, 10));
        centerPanel.setOpaque(false);
        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new GridLayout(1, 3, 8, 8));
        actionPanel.setOpaque(false);

        JButton completeButton = new JButton("Mark Completed");
        JButton editButton = new JButton("Edit Task");
        JButton deleteButton = new JButton("Delete Task");

        styleButton(completeButton);
        styleButton(editButton);
        styleButton(deleteButton);

        actionPanel.add(completeButton);
        actionPanel.add(editButton);
        actionPanel.add(deleteButton);

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 8));
        bottomPanel.setOpaque(false);
        bottomPanel.add(actionPanel, BorderLayout.CENTER);

        statusLabel = new JLabel("Enter a task and click Add Task.");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setForeground(Color.DARK_GRAY);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        centerPanel.add(bottomPanel, BorderLayout.SOUTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Event handling using action listeners.
        addButton.addActionListener(e -> addTask());
        taskField.addActionListener(e -> addTask());
        completeButton.addActionListener(e -> markCompleted());
        editButton.addActionListener(e -> editTask());
        deleteButton.addActionListener(e -> deleteTask());

        setVisible(true);
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBackground(new Color(220, 232, 247));
    }

    private void addTask() {
        String task = taskField.getText().trim();

        if (task.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a task first.",
                    "Empty Task",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        taskModel.addElement(task);
        taskField.setText("");
        statusLabel.setText("Task added successfully. Total tasks: " + taskModel.size());
    }

    private void markCompleted() {
        int index = taskList.getSelectedIndex();

        if (index == -1) {
            showSelectionMessage();
            return;
        }

        String task = taskModel.getElementAt(index);
        if (!task.startsWith("[Completed] ")) {
            taskModel.set(index, "[Completed] " + task);
            statusLabel.setText("Task marked as completed.");
        } else {
            statusLabel.setText("This task is already completed.");
        }
    }

    private void editTask() {
        int index = taskList.getSelectedIndex();

        if (index == -1) {
            showSelectionMessage();
            return;
        }

        String oldTask = taskModel.getElementAt(index);
        String editableTask = oldTask.replaceFirst("^\\[Completed\\] ", "");

        String updatedTask = JOptionPane.showInputDialog(
                this, "Edit your task:", editableTask);

        if (updatedTask != null && !updatedTask.trim().isEmpty()) {
            String prefix = oldTask.startsWith("[Completed] ") ? "[Completed] " : "";
            taskModel.set(index, prefix + updatedTask.trim());
            statusLabel.setText("Task updated successfully.");
        } else if (updatedTask != null) {
            JOptionPane.showMessageDialog(this,
                    "Task cannot be empty.",
                    "Invalid Task",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteTask() {
        int index = taskList.getSelectedIndex();

        if (index == -1) {
            showSelectionMessage();
            return;
        }

        taskModel.remove(index);
        statusLabel.setText("Task deleted. Remaining tasks: " + taskModel.size());
    }

    private void showSelectionMessage() {
        JOptionPane.showMessageDialog(this,
                "Please select a task from the list.",
                "No Task Selected",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        // Start Swing GUI on the Event Dispatch Thread.
        SwingUtilities.invokeLater(ToDoListApp::new);
    }
}
