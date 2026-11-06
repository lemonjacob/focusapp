package org.example;
import javax.swing.*;
public class Main {
    static void main() {
        SwingUtilities.invokeLater( () -> {
            JFrame frame = new JFrame();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400,300);
            JPanel panel = new JPanel();
            JLabel enter = new JLabel("Enter your goal here");
            JTextField goal = new JTextField(20);
            panel.add(enter);
            panel.add(goal);
            JButton start = new JButton("Start Work");
            panel.add(start);
            frame.add(panel);
            frame.setVisible(true);
        });
    }
}
