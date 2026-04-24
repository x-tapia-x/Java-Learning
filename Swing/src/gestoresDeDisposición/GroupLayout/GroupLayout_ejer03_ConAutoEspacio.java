package gestoresDeDisposición.GroupLayout;

import java.awt.Container;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class GroupLayout_ejer03_ConAutoEspacio {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Ejemplo GroupLayout con Autoespaciado");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container panel = frame.getContentPane();
        GroupLayout layout = new GroupLayout(panel);

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);
        panel.setLayout(layout);

        JButton boton1 = new JButton("Botón A");
        JButton boton2 = new JButton("Botón B");
        JButton boton3 = new JButton("Botón C");

        // Definir el grupo horizontal
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addComponent(boton1)
                .addComponent(boton2)
                .addComponent(boton3)
        );

        // Definir el grupo vertical
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(boton1)
                .addComponent(boton2)
                .addComponent(boton3)
        );

        frame.pack();
        frame.setVisible(true);
    }
}