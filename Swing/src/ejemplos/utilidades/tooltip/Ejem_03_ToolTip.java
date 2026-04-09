package ejemplos.utilidades.tooltip;

import javax.swing.*;    

public class Ejem_03_ToolTip {  
    public static void main(String[] args) {    
        JFrame frame = new JFrame("Ejemplo de ToolTip con HTML");    

        // Crear un campo de texto con ToolTip HTML
        JTextField campoTexto = new JTextField();   
        campoTexto.setBounds(100, 50, 150, 30);    
        campoTexto.setToolTipText("<html><b>Ingrese su nombre:</b><br>Debe tener al menos 5 caracteres</html>");

        JButton boton = new JButton("Enviar");  
        boton.setBounds(100, 100, 100, 30);    
        boton.setToolTipText("<html><font color='red'>Presione aquí para enviar los datos</font></html>");

        // Añadir los componentes al frame
        frame.add(campoTexto);  
        frame.add(boton);  

        // Configuraciones del frame
        frame.setSize(350, 200);    
        frame.setLayout(null);    
        frame.setVisible(true);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  
}