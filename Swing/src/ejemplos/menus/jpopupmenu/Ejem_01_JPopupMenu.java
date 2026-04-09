package ejemplos.menus.jpopupmenu;

import javax.swing.*;  
import java.awt.event.*;  

public class Ejem_01_JPopupMenu {  
    Ejem_01_JPopupMenu() {  
        // Crear un frame
        JFrame frame = new JFrame("Ejemplo Básico de PopupMenu");  

        // Crear un menú emergente
        JPopupMenu popupMenu = new JPopupMenu("Opciones");  

        // Crear elementos de menú
        JMenuItem cortar = new JMenuItem("Cortar");  
        JMenuItem copiar = new JMenuItem("Copiar");  
        JMenuItem pegar = new JMenuItem("Pegar");  

        // Añadir elementos al menú emergente
        popupMenu.add(cortar);  
        popupMenu.add(copiar);  
        popupMenu.add(pegar);  

        // Añadir un listener para mostrar el menú emergente al hacer clic
        frame.addMouseListener(new MouseAdapter() {  
            public void mouseClicked(MouseEvent e) {  
                if (e.getButton() == MouseEvent.BUTTON3) {  // Clic derecho
                    popupMenu.show(frame, e.getX(), e.getY());  
                }  
            }  
        });  

        // Configuración del frame
        frame.setSize(300, 300);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_01_JPopupMenu();  
    }  
}