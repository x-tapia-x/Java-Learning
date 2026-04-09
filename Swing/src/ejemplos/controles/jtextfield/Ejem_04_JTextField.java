package ejemplos.controles.jtextfield;

import javax.swing.*;  

public class Ejem_04_JTextField {  
    public static void main(String[] args) {  
        JFrame frame = new JFrame("Ejemplo de JTextField No Editable");  
        JTextField campoTexto = new JTextField("No puedes editar este texto");  
        campoTexto.setBounds(50, 100, 250, 30);  
        campoTexto.setEditable(false);  // Deshabilitar la edición

        frame.add(campoTexto);  
        frame.setSize(400, 300);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  
}
