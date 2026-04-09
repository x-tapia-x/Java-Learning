package ejemplos.contenedores.jscrollpane;

import javax.swing.*;

public class Ejem_02_JScrollPane {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Ejemplo de JScrollPane con Encabezados");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Área de texto desplazable
        JTextArea textArea = new JTextArea(20, 20);
        JScrollPane scrollPane = new JScrollPane(textArea);

        // Agregar un encabezado de columna
        JLabel columnHeader = new JLabel("Encabezado de Columna");
        scrollPane.setColumnHeaderView(columnHeader);

        // Agregar el JScrollPane al JFrame
        frame.add(scrollPane);
        frame.setVisible(true);
    }
}