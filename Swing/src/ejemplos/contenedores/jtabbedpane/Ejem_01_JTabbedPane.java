package ejemplos.contenedores.jtabbedpane;

import javax.swing.*;  

public class Ejem_01_JTabbedPane {  
    JFrame marco;  

    Ejem_01_JTabbedPane() {  
        // Crear el marco de la ventana
        marco = new JFrame();  

        // Crear los paneles
        JPanel panelPrincipal = new JPanel();  
        panelPrincipal.add(new JTextArea("Área de texto principal", 5, 20));  

        JPanel panelVisitar = new JPanel();  
        panelVisitar.add(new JLabel("Contenido de la pestaña Visitar"));  

        JPanel panelAyuda = new JPanel();  
        panelAyuda.add(new JLabel("Contenido de la pestaña Ayuda"));  

        // Crear el JTabbedPane
        JTabbedPane tabbedPane = new JTabbedPane();  
        tabbedPane.setBounds(50, 50, 300, 200);  

        // Añadir los paneles como pestañas
        tabbedPane.add("Principal", panelPrincipal);  
        tabbedPane.add("Visitar", panelVisitar);  
        tabbedPane.add("Ayuda", panelAyuda);  

        // Añadir el JTabbedPane al marco
        marco.add(tabbedPane);  
        marco.setSize(400, 300);  
        marco.setLayout(null);  
        marco.setVisible(true);  
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  

    public static void main(String[] args) {  
        new Ejem_01_JTabbedPane();  
    }  
}