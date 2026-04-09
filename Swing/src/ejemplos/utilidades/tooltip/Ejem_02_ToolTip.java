package ejemplos.utilidades.tooltip;

import javax.swing.*;    

public class Ejem_02_ToolTip {  
    public static void main(String[] args) {    
        JFrame frame = new JFrame("Ejemplo de múltiples ToolTips");    

        // Crear componentes con ToolTips
        JTextField campoTexto = new JTextField();   
        campoTexto.setBounds(100, 50, 150, 30);    
        campoTexto.setToolTipText("Ingrese su nombre aquí");

        JButton boton = new JButton("Enviar");  
        boton.setBounds(100, 100, 100, 30);    
        boton.setToolTipText("Haga clic para enviar los datos");

        String[] opciones = {"Opción 1", "Opción 2", "Opción 3"};
        JComboBox<String> comboBox = new JComboBox<>(opciones);
        comboBox.setBounds(100, 150, 100, 30);
        comboBox.setToolTipText("Seleccione una opción");

        // Añadir los componentes al frame
        frame.add(campoTexto);  
        frame.add(boton);  
        frame.add(comboBox);

        // Configuraciones del frame
        frame.setSize(350, 250);    
        frame.setLayout(null);    
        frame.setVisible(true);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  
}
