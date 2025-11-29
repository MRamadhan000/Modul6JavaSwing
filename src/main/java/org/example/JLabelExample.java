package org.example;

import javax.swing.*;

public class JLabelExample {
    public static void main(String[] args) {
        // Create a JFrame
        JFrame frame = new JFrame("JLabel Usage Example");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Create a JLabel with text
        JLabel label = new JLabel("This is a text label.");

        // Set label alignment to center
        label.setHorizontalAlignment(JLabel.CENTER);

        // Add label to the JFrame
        frame.add(label);
    }
}