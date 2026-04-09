package ejemplos.basicos.jframe;

import javax.swing.*;

public class Ejem_02_JFrame {
    public static void main(String[] args) {
        // Crear un nuevo JFrame
        JFrame frame = new JFrame("JFrame con Barra de Menú");

        // Crear una barra de menú
        JMenuBar menuBar = new JMenuBar();

        // Crear el menú "Archivo"
        JMenu archivo = new JMenu("Archivo");
        menuBar.add(archivo);

        // Crear y añadir elementos al menú
        JMenuItem nuevo = new JMenuItem("Nuevo");
        JMenuItem abrir = new JMenuItem("Abrir");
        JMenuItem salir = new JMenuItem("Salir");
        archivo.add(nuevo);
        archivo.add(abrir);
        archivo.addSeparator();  // Separador
        archivo.add(salir);

        // Añadir la barra de menú al JFrame
        frame.setJMenuBar(menuBar);

        // Configurar el JFrame
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Acción para cerrar la aplicación
        salir.addActionListener(e -> System.exit(0));
    }
}