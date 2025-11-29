package org.example;

import javax.swing.*;
import java.awt.*;

public class JButtonExample {
    public static void main(String[] args) {

        // Create frame
        JFrame frame = new JFrame("Styled Button Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        // Create panel for adjust position
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 50));

        // Create button
        JButton button = new JButton("Click Me");

        // Styling button
        button.setPreferredSize(new Dimension(150, 40));
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Add action when clicked
        button.addActionListener(e ->
                JOptionPane.showMessageDialog(frame, "Button clicked!")
        );

        // Add button ke panel
        panel.add(button);

        // Add panel ke frame
        frame.add(panel);

        // Show frame
        frame.setVisible(true);
    }
}
