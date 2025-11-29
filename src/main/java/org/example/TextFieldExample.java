package org.example;

import javax.swing.*;
import java.awt.*;

class TextFieldExample {
    public static void main(String[] args) {

        JFrame frame = new JFrame("TextField Example");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel using GridLayout to arrange components in 3 rows
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15)); // Add padding around panel

        // Create a text field with 20 columns width
        JTextField textField = new JTextField(20);

        // Create a button that will trigger the action
        JButton button = new JButton("Show Text");

        // Create a label to display the result text
        JLabel label = new JLabel("Text Entered:", SwingConstants.CENTER);

        // Event handler for button click
        button.addActionListener(e -> {
            String text = textField.getText(); // Get text from the input field
            label.setText("Text Entered: " + text);
        });

        // Add components to the panel in order
        panel.add(textField);
        panel.add(button);
        panel.add(label);

        // Add the panel to the frame
        frame.add(panel);

        // Make the frame visible
        frame.setVisible(true);
    }
}
