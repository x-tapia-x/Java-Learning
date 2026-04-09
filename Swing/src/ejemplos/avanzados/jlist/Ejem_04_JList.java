package ejemplos.avanzados.jlist;

import javax.swing.*;
import java.awt.event.*;

public class Ejem_04_JList {
    JFrame frame;
    DefaultListModel<String> modelo;
    JList<String> lista;
    JTextField campoTexto;
    JButton agregar, eliminar;

    Ejem_04_JList() {
        frame = new JFrame("JList Dinámica");

        // Crear modelo de lista vacío
        modelo = new DefaultListModel<>();
        lista = new JList<>(modelo);
        lista.setBounds(50, 50, 150, 100);
        frame.add(lista);

        // Campo de texto para añadir nuevos elementos
        campoTexto = new JTextField();
        campoTexto.setBounds(50, 170, 150, 30);
        frame.add(campoTexto);

        // Botón para agregar elementos
        agregar = new JButton("Agregar");
        agregar.setBounds(50, 210, 80, 30);
        frame.add(agregar);

        // Botón para eliminar elementos seleccionados
        eliminar = new JButton("Eliminar");
        eliminar.setBounds(150, 210, 80, 30);
        frame.add(eliminar);

        // Acción para agregar un nuevo elemento
        agregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nuevoElemento = campoTexto.getText();
                if (!nuevoElemento.isEmpty()) {
                    modelo.addElement(nuevoElemento);
                    campoTexto.setText("");
                }
            }
        });

        // Acción para eliminar el elemento seleccionado
        eliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int seleccionado = lista.getSelectedIndex();
                if (seleccionado != -1) {
                    modelo.remove(seleccionado);
                }
            }
        });

        frame.setSize(300, 300);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new Ejem_04_JList();
    }
}