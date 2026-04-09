package ejemplos.menus.jmenu;

import javax.swing.*;  

public class Ejem_01_JMenu {  
    JMenu menu, submenu;  
    JMenuItem item1, item2, item3, item4, item5;  

    Ejem_01_JMenu(){  
        JFrame frame = new JFrame("Ejemplo de Menú y Elementos de Menú");  

        // Crear barra de menú
        JMenuBar menuBar = new JMenuBar();  

        // Crear menús
        menu = new JMenu("Menú");  
        submenu = new JMenu("Submenú");  

        // Crear elementos de menú
        item1 = new JMenuItem("Elemento 1");  
        item2 = new JMenuItem("Elemento 2");  
        item3 = new JMenuItem("Elemento 3");  
        item4 = new JMenuItem("Elemento 4");  
        item5 = new JMenuItem("Elemento 5");  

        // Añadir elementos al menú
        menu.add(item1);  
        menu.add(item2);  
        menu.add(item3);  

        // Añadir elementos al submenú
        submenu.add(item4);  
        submenu.add(item5);  

        // Añadir submenú al menú principal
        menu.add(submenu);  

        // Añadir menú a la barra de menú
        menuBar.add(menu);  

        // Establecer la barra de menú en el frame
        frame.setJMenuBar(menuBar);  

        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_01_JMenu();  
    }  
}