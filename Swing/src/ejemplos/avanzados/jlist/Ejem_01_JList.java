package ejemplos.avanzados.jlist;

import javax.swing.*;

public class Ejem_01_JList {
    JFrame frame;

    Ejem_01_JList() {
        frame = new JFrame("Ejemplo Básico de JList");

        // Crear modelo de lista con elementos
        DefaultListModel<String> modelo = new DefaultListModel<>();
        modelo.addElement("Elemento 1");
        modelo.addElement("Elemento 2");
        modelo.addElement("Elemento 3");
        modelo.addElement("Elemento 4");

        // Crear la lista y asociar el modelo
        JList<String> lista = new JList<>(modelo);
        lista.setBounds(100, 100, 100, 75);

        // Agregar lista al frame
        frame.add(lista);
        frame.setSize(300, 300);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new Ejem_01_JList();
    }
}