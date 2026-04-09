package ejemplos.menus.jpopupmenu;

import javax.swing.*;  
import java.awt.event.*;  

public class Ejem_02_JPopupMenu {  
    Ejem_02_JPopupMenu() {  
        JFrame frame = new JFrame("PopupMenu con Listeners");  

        // Crear una etiqueta para mostrar mensajes
        JLabel etiqueta = new JLabel("Haz clic derecho para mostrar el menú");  
        etiqueta.setBounds(50, 50, 300, 30);  
        frame.add(etiqueta);  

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

        // Mostrar el menú emergente al hacer clic derecho
        frame.addMouseListener(new MouseAdapter() {  
            public void mouseClicked(MouseEvent e) {  
                if (e.getButton() == MouseEvent.BUTTON3) {  // Clic derecho
                    popupMenu.show(frame, e.getX(), e.getY());  
                }  
            }  
        });  

        // Añadir `ActionListener` a cada elemento del menú
        cortar.addActionListener(e -> etiqueta.setText("Seleccionaste Cortar"));  
        copiar.addActionListener(e -> etiqueta.setText("Seleccionaste Copiar"));  
        pegar.addActionListener(e -> etiqueta.setText("Seleccionaste Pegar"));  

        // Configurar el frame
        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_02_JPopupMenu();  
    }  
}