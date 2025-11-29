package org.example.layoutManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CardLayoutExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("CardLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        JPanel panel = new JPanel(new CardLayout());
        JPanel card1 = new JPanel();
        card1.add(new JLabel("Card 1"));
        JPanel card2 = new JPanel();
        card2.add(new JLabel("Card 2"));

        panel.add(card1, "Card1");
        panel.add(card2, "Card2");

        JButton switchButton = new JButton("Switch Card");
        switchButton.addActionListener((ActionEvent e) -> {
            CardLayout cl = (CardLayout)(panel.getLayout());
            cl.next(panel);
        });

        frame.setLayout(new BorderLayout());
        frame.add(panel, BorderLayout.CENTER);
        frame.add(switchButton, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
