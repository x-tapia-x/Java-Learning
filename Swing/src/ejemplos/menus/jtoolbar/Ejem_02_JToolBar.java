package ejemplos.menus.jtoolbar;

import java.awt.BorderLayout;  
import java.awt.Container;  
import java.awt.event.ActionEvent;  
import javax.swing.AbstractAction;  
import javax.swing.JButton;  
import javax.swing.JFrame;  
import javax.swing.JTextArea;  
import javax.swing.JToolBar;  

public class Ejem_02_JToolBar {  
    public static void main(final String args[]) {  
        // Crear el marco principal
        JFrame frame = new JFrame("Ejemplo de JToolBar con Acciones");  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  

        // Crear la barra de herramientas con orientación vertical
        JToolBar toolbar = new JToolBar(JToolBar.VERTICAL);  
        toolbar.setRollover(true);  

        // Añadir un botón con una acción personalizada
        toolbar.add(new JButton(new AbstractAction("Guardar") {  
            public void actionPerformed(ActionEvent e) {  
                System.out.println("Archivo Guardado");  
            }  
        }));  

        toolbar.addSeparator();  // Añadir un separador

        // Añadir otro botón con una acción
        toolbar.add(new JButton(new AbstractAction("Imprimir") {  
            public void actionPerformed(ActionEvent e) {  
                System.out.println("Archivo Impreso");  
            }  
        }));  

        // Añadir la barra de herramientas al contenido del marco
        Container contentPane = frame.getContentPane();  
        contentPane.add(toolbar, BorderLayout.WEST);  

        // Crear un área de texto
        JTextArea textArea = new JTextArea();  
        contentPane.add(textArea, BorderLayout.CENTER);  

        // Configurar el marco
        frame.setSize(500, 400);  
        frame.setVisible(true);  
    }  
}