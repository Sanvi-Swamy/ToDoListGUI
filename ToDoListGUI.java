package com.sanvi.projects.UI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import com.sanvi.projects.Task;




public class ToDoListGUI {
    private ArrayList<Task> tasks;
    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;
    private final String FILE_NAME = "tasks.txt"; //  saving/loading

    public ToDoListGUI() {
        tasks = new ArrayList<>();
        loadTasksFromFile(); // Load when app starts

        frame = new JFrame("To-Do List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 400);
        frame.setLayout(new BorderLayout());

        String[] columns = {"Task", "Description", "Due Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        // Add previously saved tasks into the table
        for (Task t : tasks) {
            tableModel.addRow(new Object[]{t.getName(), t.getDescription(), t.getDueDate(), t.getStatus()});
        }

        JScrollPane scrollPane = new JScrollPane(table);
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));

        JButton addButton = new JButton("Add Task");
        JButton removeButton = new JButton("Remove Selected Task");

        addButton.addActionListener(e -> {
            JTextField taskField = new JTextField();
            JTextField descField = new JTextField();
            JTextField dateField = new JTextField();
            JComboBox<String> statusBox = new JComboBox<>(new String[]{
                    "Not Started", "In Progress", "Completed"
            });

            JPanel inputPanel = new JPanel(new GridLayout(4, 2));
            inputPanel.add(new JLabel("Task:"));
            inputPanel.add(taskField);
            inputPanel.add(new JLabel("Description:"));
            inputPanel.add(descField);
            inputPanel.add(new JLabel("Due Date (YYYY-MM-DD):"));
            inputPanel.add(dateField);
            inputPanel.add(new JLabel("Status:"));
            inputPanel.add(statusBox);

            int result = JOptionPane.showConfirmDialog(frame, inputPanel,
                    "Add New Task", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                String task = taskField.getText().trim();
                String desc = descField.getText().trim();
                String date = dateField.getText().trim();
                String status = statusBox.getSelectedItem().toString();

                if (!task.isEmpty() && !date.isEmpty()) {
                    Task newTask = new Task(task, desc, date, status);
                    tasks.add(newTask);
                    tableModel.addRow(new Object[]{task, desc, date, status});
                } else {
                    JOptionPane.showMessageDialog(frame, "Task and date are required.");
                }
            }
        });

        removeButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                tasks.remove(row);
                tableModel.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(frame, "Select a task to remove.");
            }
        });

        panel.add(addButton);
        panel.add(removeButton);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(panel, BorderLayout.SOUTH);

        // Automatically save on app close
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                saveTasksToFile();
            }
        });

        frame.setVisible(true);
    }

    private void loadTasksFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            tasks.clear();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";", -1);
                if (parts.length == 4) {
                    tasks.add(new Task(parts[0], parts[1], parts[2], parts[3]));
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to load tasks: " + e.getMessage());
        }
    }

    private void saveTasksToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                bw.write(t.getName() + ";" + t.getDescription() + ";" +
                        t.getDueDate() + ";" + t.getStatus());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Failed to save tasks: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ToDoListGUI();
    }
}
