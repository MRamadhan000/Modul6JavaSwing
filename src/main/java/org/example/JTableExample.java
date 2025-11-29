package org.example;

import javax.swing.*;
import java.awt.*;

public class JTableExample {
    public static void main(String[] args) {
        // Create JFrame
        JFrame frame = new JFrame("JTable Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 350);
        frame.setLayout(new FlowLayout());

        // ***** 1. JTable with empty cells *****
        JTable table1 = new JTable() ; // empty table
        JScrollPane scroll1 = new JScrollPane(table1);
        scroll1.setPreferredSize(new Dimension(450, 50));

        // ***** 2. JTable with specific rows and columns *****
        JTable table2 = new JTable(3, 3); // empty table
        JScrollPane scroll2 = new JScrollPane(table2);
        scroll2.setPreferredSize(new Dimension(450, 50));

        // ***** 3. JTable with data and column names *****
        Object[][] data = {
                {"1", "Andi", "Male"},
                {"2", "Siti", "Female"},
                {"3", "Budi", "Male"}
        };
        String[] columns = {"ID", "Name", "Gender"};
        JTable table3 = new JTable(data, columns);
        JScrollPane scroll3 = new JScrollPane(table3);
        scroll3.setPreferredSize(new Dimension(450, 75));

        // Add tables to JFrame
        frame.add(new JLabel("Table 1: Empty Cells"));
        frame.add(scroll1);
        frame.add(new JLabel("Table 2: Rows & Columns"));
        frame.add(scroll2);
        frame.add(new JLabel("Table 3: Data & Column Names"));
        frame.add(scroll3);

        // Show frame
        frame.setVisible(true);
    }
}
