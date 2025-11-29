package org.example;

import javax.swing.*;

public class JFrameExample {
    public static void main(String[] args) {
        // Create a new JFrame Instance
       JFrame frame = new JFrame("My First JFrame");

       // Set the size of the frame (width, height)
       frame.setSize(400,300);

       // Make the frame visible
       frame.setVisible(true);

       // Specify what happens when the user closes the windows
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
