package ejemplos.otros.jdialog;

import javax.swing.*;  
import java.awt.*;  

public class Ejem_02_JDialog {  
    private static JDialog dialogo;  

    Ejem_02_JDialog() {  
        // Crear el marco principal
        JFrame frame = new JFrame("Ventana Principal");  
        frame.setLayout(new FlowLayout());  
        frame.setSize(400, 200);  

        // Crear el botón para abrir el diálogo
        JButton botonAbrir = new JButton("Abrir Diálogo");  
        botonAbrir.addActionListener(e -> abrirDialogoNoModal(frame));  

        // Añadir el botón al marco principal
        frame.add(botonAbrir);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
        frame.setVisible(true);  
    }  

    // Método para abrir un diálogo no modal
    private void abrirDialogoNoModal(JFrame frame) {  
        dialogo = new JDialog(frame, "Diálogo No Modal", false);  
        dialogo.setLayout(new FlowLayout());  
        dialogo.add(new JLabel("Este es un diálogo no modal."));  
        dialogo.setSize(250, 150);  
        dialogo.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_02_JDialog();  
    }  
}
