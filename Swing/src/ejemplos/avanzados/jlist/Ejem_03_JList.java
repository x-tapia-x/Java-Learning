package ejemplos.avanzados.jlist;

import javax.swing.*;
import java.awt.event.*;

public class Ejem_03_JList {
    JFrame frame;
    JList<String> lista;
    JButton boton;

    Ejem_03_JList() {
        frame = new JFrame("JList con Múltiple Selección");

        // Crear modelo de lista con varias opciones
        DefaultListModel<String> modelo = new DefaultListModel<>();
        modelo.addElement("Manzana");
        modelo.addElement("Naranja");
        modelo.addElement("Plátano");
        modelo.addElement("Uvas");

        // Crear la lista y habilitar selección múltiple
        lista = new JList<>(modelo);
        lista.setBounds(50, 50, 150, 100);
        lista.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        frame.add(lista);

        // Crear botón para mostrar selección
        boton = new JButton("Mostrar Selección");
        boton.setBounds(50, 170, 150, 30);
        frame.add(boton);

        // Acción al hacer clic en el botón
        boton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                java.util.List<String> seleccionados = lista.getSelectedValuesList();
                JOptionPane.showMessageDialog(frame, "Seleccionaste: " + seleccionados);
            }
        });

        frame.setSize(300, 300);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new Ejem_03_JList();
    }
}
