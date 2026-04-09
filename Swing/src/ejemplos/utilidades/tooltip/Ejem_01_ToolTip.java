package ejemplos.utilidades.tooltip;

import javax.swing.*;    

public class Ejem_01_ToolTip {  
    public static void main(String[] args) {    
        JFrame frame = new JFrame("Ejemplo de ToolTip");    

        // Crear un campo de contraseña y una etiqueta
        JPasswordField campoContraseña = new JPasswordField();   
        campoContraseña.setBounds(100, 100, 100, 30);    
        campoContraseña.setToolTipText("Ingrese su contraseña aquí");  // Agregar ToolTip

        JLabel etiqueta = new JLabel("Contraseña:");    
        etiqueta.setBounds(20, 100, 80, 30);    

        // Añadir los componentes al frame
        frame.add(campoContraseña);  
        frame.add(etiqueta);  

        // Configuraciones del frame
        frame.setSize(300, 300);    
        frame.setLayout(null);    
        frame.setVisible(true);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  
}