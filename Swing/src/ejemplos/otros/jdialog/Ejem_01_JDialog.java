package ejemplos.otros.jdialog;

import javax.swing.*;  
import java.awt.*;  
import java.awt.event.*;  

public class Ejem_01_JDialog {  
    private static JDialog dialogo;  

    Ejem_01_JDialog() {  
        // Crear el marco principal
        JFrame frame = new JFrame();  

        // Crear el JDialog modal con un título
        dialogo = new JDialog(frame, "Ejemplo de JDialog", true);  
        dialogo.setLayout(new FlowLayout());  

        // Crear el botón para cerrar el diálogo
        JButton boton = new JButton("OK");  
        boton.addActionListener(new ActionListener() {  
            public void actionPerformed(ActionEvent e) {  
                // Hacer que el diálogo sea invisible al presionar el botón
                Ejem_01_JDialog.dialogo.setVisible(false);  
            }  
        });  

        // Añadir un mensaje y el botón al JDialog
        dialogo.add(new JLabel("Haga clic en el botón para continuar."));  
        dialogo.add(boton);   

        // Configurar el tamaño del diálogo y hacerlo visible
        dialogo.setSize(300, 200);    
        dialogo.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_01_JDialog();  
    }  
}
