package ejemplos.menus.jpopupmenu;

import javax.swing.*;  
import java.awt.event.*;  
import java.awt.*;  

public class Ejem_03_JPopupMenu {  
    JFrame frame;  

    Ejem_03_JPopupMenu() {  
        frame = new JFrame("Menú Emergente para Cambiar Color");  

        // Crear un menú emergente
        JPopupMenu menuColores = new JPopupMenu("Colores");  

        // Crear elementos de menú
        JMenuItem rojo = new JMenuItem("Rojo");  
        JMenuItem verde = new JMenuItem("Verde");  
        JMenuItem azul = new JMenuItem("Azul");  

        // Añadir elementos al menú emergente
        menuColores.add(rojo);  
        menuColores.add(verde);  
        menuColores.add(azul);  

        // Mostrar el menú emergente al hacer clic derecho
        frame.addMouseListener(new MouseAdapter() {  
            public void mouseClicked(MouseEvent e) {  
                if (e.getButton() == MouseEvent.BUTTON3) {  // Clic derecho
                    menuColores.show(frame, e.getX(), e.getY());  
                }  
            }  
        });  

        // `ActionListener` para cambiar el color de fondo del frame
        rojo.addActionListener(e -> frame.getContentPane().setBackground(Color.RED));  
        verde.addActionListener(e -> frame.getContentPane().setBackground(Color.GREEN));  
        azul.addActionListener(e -> frame.getContentPane().setBackground(Color.BLUE));  

        // Configurar el frame
        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_03_JPopupMenu();  
    }  
}