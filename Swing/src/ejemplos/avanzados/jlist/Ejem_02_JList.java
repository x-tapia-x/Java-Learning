package ejemplos.avanzados.jlist;

import javax.swing.*;
import javax.swing.event.*;

public class Ejem_02_JList {
    JFrame frame;
    JList<String> lista;
    JLabel etiqueta;

    Ejem_02_JList() {
        frame = new JFrame("JList con ListSelectionListener");

        // Crear modelo de lista con algunos lenguajes de programación
        DefaultListModel<String> modelo = new DefaultListModel<>();
        modelo.addElement("Java");
        modelo.addElement("Python");
        modelo.addElement("C++");
        modelo.addElement("JavaScript");

        // Crear la lista y asociar el modelo
        lista = new JList<>(modelo);
        lista.setBounds(50, 50, 100, 75);
        frame.add(lista);

        // Crear etiqueta para mostrar la selección
        etiqueta = new JLabel("Selecciona un lenguaje");
        etiqueta.setBounds(50, 150, 200, 30);
        frame.add(etiqueta);

        // Añadir un ListSelectionListener
        lista.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    String seleccionado = lista.getSelectedValue();
                    etiqueta.setText("Lenguaje seleccionado: " + seleccionado);
                }
            }
        });

        frame.setSize(300, 300);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new Ejem_02_JList();
    }
}