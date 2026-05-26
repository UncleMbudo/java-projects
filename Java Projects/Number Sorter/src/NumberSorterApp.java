/**
 * NumberSorterApp.java

 * A Swing GUI application that allows the user to enter numbers,
 * store them dynamically in an ArrayList, and display them in sorted order.

 * In-text reference:
 * - Schildt, H. (2021)
 * - Liang, Y.D. (2023)
 * - Horstmann, C.S. (2019)
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class NumberSorterApp extends JFrame {

    private JTextField numberField;
    private JTextArea displayArea;
    private JButton addButton, sortButton, clearButton;
    private ArrayList<Integer> numberList;

    public NumberSorterApp() {
        super("Number Sorter Application");

        // Initialize data structures and components
        numberList = new ArrayList<>();
        numberField = new JTextField(10);
        displayArea = new JTextArea(10, 25);
        displayArea.setEditable(false);

        addButton = new JButton("Add Number");
        sortButton = new JButton("Sort and Display");
        clearButton = new JButton("Clear All");

        // === Layout setup ===
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter Number:"));
        inputPanel.add(numberField);
        inputPanel.add(addButton);
        inputPanel.add(sortButton);
        inputPanel.add(clearButton);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Add Number button
        addButton.addActionListener(e -> {
            try {
                int number = Integer.parseInt(numberField.getText().trim());
                numberList.add(number);
                displayArea.append("Added: " + number + "\n");
                numberField.setText(""); // Clear text field
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid input! Please enter an integer number.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // Sort and Display button
        sortButton.addActionListener(e -> {
            if (numberList.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No numbers to sort.",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Sort numbers
            Collections.sort(numberList);

            // Clear display before showing sorted output
            displayArea.setText("");
            displayArea.append("Sorted Numbers:\n");

            for (int num : numberList) {
                displayArea.append(num + "\n");
            }
        });

        // Clear All button
        clearButton.addActionListener(e -> {
            numberList.clear();
            displayArea.setText("");
            JOptionPane.showMessageDialog(this,
                    "All entries cleared successfully.",
                    "Cleared",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        // === Frame properties ===
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setLocationRelativeTo(null); // Center the window
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NumberSorterApp::new);
    }
}
