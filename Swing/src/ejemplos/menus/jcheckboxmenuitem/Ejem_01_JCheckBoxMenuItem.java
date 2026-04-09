package ejemplos.menus.jcheckboxmenuitem;

import javax.swing.*;  
import java.awt.event.*;  

public class Ejem_01_JCheckBoxMenuItem {  
    public static void main(String[] args) {  
        // Crear el frame
        JFrame frame = new JFrame("Ejemplo de JCheckBoxMenuItem");  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  

        // Crear la barra de menú
        JMenuBar menuBar = new JMenuBar();  

        // Crear el menú
        JMenu menu = new JMenu("Opciones");  
        menuBar.add(menu);  

        // Crear el JCheckBoxMenuItem
        JCheckBoxMenuItem menuItem1 = new JCheckBoxMenuItem("Opción 1");  
        JCheckBoxMenuItem menuItem2 = new JCheckBoxMenuItem("Opción 2");  

        // Agregar los JCheckBoxMenuItem al menú
        menu.add(menuItem1);  
        menu.add(menuItem2);  

        // Establecer la barra de menú en el frame
        frame.setJMenuBar(menuBar);  

        // Configurar el frame
        frame.setSize(300, 200);  
        frame.setVisible(true);  
    }  
}