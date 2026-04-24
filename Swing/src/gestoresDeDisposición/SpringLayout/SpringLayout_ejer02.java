package gestoresDeDisposición.SpringLayout;

import javax.swing.*;
import java.awt.*;

public class SpringLayout_ejer02 {
    public static void main(String[] args) {
        JFrame.setDefaultLookAndFeelDecorated(true);
        JFrame frame = new JFrame("Ejemplo de SpringLayout Complejo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(310, 210);

        Container contentPane = frame.getContentPane();
        SpringLayout layout = new SpringLayout();
        frame.setLayout(layout);

        JButton btn1 = new JButton("C++");
        JButton btn2 = new JButton("Python");
        JButton btn3 = new JButton("Java");
        JButton btn4 = new JButton("Redes");

        frame.add(btn1);
        frame.add(btn2);
        frame.add(btn3);
        frame.add(btn4);

        // Restricciones para los botones
        layout.putConstraint(SpringLayout.WEST, btn1, 24, SpringLayout.WEST, contentPane);
        layout.putConstraint(SpringLayout.NORTH, btn1, 9, SpringLayout.NORTH, contentPane);

        layout.putConstraint(SpringLayout.WEST, btn2, 49, SpringLayout.WEST, contentPane);
        layout.putConstraint(SpringLayout.NORTH, btn2, 10, SpringLayout.SOUTH, btn1);

        layout.putConstraint(SpringLayout.WEST, btn3, 74, SpringLayout.WEST, contentPane);
        layout.putConstraint(SpringLayout.NORTH, btn3, 9, SpringLayout.SOUTH, btn2);

        layout.putConstraint(SpringLayout.WEST, btn4, 14, SpringLayout.EAST, btn1);
        layout.putConstraint(SpringLayout.NORTH, btn4, 9, SpringLayout.NORTH, contentPane);

        frame.setVisible(true);
    }
}