package ejemplos.otros.jdialog;

import javax.swing.*;  
import java.awt.*;  
import java.awt.event.*;  

public class Ejem_03_JDialog {  
    private static JDialog dialogo;  
    private static JTextField campoTexto;  

    Ejem_03_JDialog() {  
        JFrame frame = new JFrame("Ventana Principal");  
        frame.setLayout(new FlowLayout());  
        frame.setSize(400, 200);  

        // Crear el botón para abrir el cuadro de diálogo
        JButton botonAbrir = new JButton("Solicitar Nombre");  
        botonAbrir.addActionListener(e -> abrirDialogoConEntradas(frame));  

        // Añadir el botón al marco principal
        frame.add(botonAbrir);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
        frame.setVisible(true);  
    }  

    // Método para abrir el cuadro de diálogo con entradas
    private void abrirDialogoConEntradas(JFrame frame) {  
        dialogo = new JDialog(frame, "Ingresar Nombre", true);  
        dialogo.setLayout(new FlowLayout());  

        // Crear campo de texto y botones
        campoTexto = new JTextField(20);  
        JButton botonAceptar = new JButton("Aceptar");  
        JButton botonCancelar = new JButton("Cancelar");  

        // Acción del botón Aceptar
        botonAceptar.addActionListener(e -> {  
            String nombre = campoTexto.getText();  
            JOptionPane.showMessageDialog(dialogo, "Nombre ingresado: " + nombre);  
            dialogo.dispose();  
        });  

        // Acción del botón Cancelar
        botonCancelar.addActionListener(e -> dialogo.dispose());  

        // Añadir componentes al cuadro de diálogo
        dialogo.add(new JLabel("Ingrese su nombre:"));  
        dialogo.add(campoTexto);  
        dialogo.add(botonAceptar);  
        dialogo.add(botonCancelar);  

        // Configurar el cuadro de diálogo
        dialogo.setSize(300, 150);  
        dialogo.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_03_JDialog();  
    }  
}