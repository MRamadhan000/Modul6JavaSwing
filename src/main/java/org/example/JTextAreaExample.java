package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JTextAreaExample {
    public static void main(String[] args) {
        // Create JFrame
        JFrame frame = new JFrame("Simple JTextArea Example");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // Create JTextArea with 5 rows and 20 columns
        JTextArea textArea = new JTextArea(5, 20);
        textArea.setLineWrap(true); // Enable automatic line wrapping
        textArea.setWrapStyleWord(true); // Wrap at word boundaries
        JScrollPane scrollPane = new JScrollPane(textArea); // Add scroll pane for long text

        // Button to append text
        JButton appendButton = new JButton("Append Text");
        appendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.append(" Additional text.\n");
            }
        });

        // Button to clear text
        JButton clearButton = new JButton("Clear Text");
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.setText("");
            }
        });

        frame.add(scrollPane);
        frame.add(appendButton);
        frame.add(clearButton);

        frame.setVisible(true);
    }
}
