package ejemplos.menus.jseparator;

import javax.swing.*;    

public class Ejem_01_JSeparator {    
    Ejem_01_JSeparator() {    
        JFrame frame = new JFrame("Ejemplo de Separador en Menú");    
        JMenuBar menuBar = new JMenuBar();    

        // Crear un menú con algunos elementos
        JMenu menu = new JMenu("Archivo");    
        JMenuItem item1 = new JMenuItem("Nuevo");    
        JMenuItem item2 = new JMenuItem("Abrir");    

        // Añadir los elementos al menú
        menu.add(item1);  
        menu.addSeparator();  // Añadir separador entre los ítems
        menu.add(item2);  

        // Añadir el menú a la barra de menú
        menuBar.add(menu);    

        // Configurar el frame
        frame.setJMenuBar(menuBar);    
        frame.setSize(400, 300);    
        frame.setLayout(null);    
        frame.setVisible(true);    
    }    

    public static void main(String args[]) {    
        new Ejem_01_JSeparator();    
    }
}