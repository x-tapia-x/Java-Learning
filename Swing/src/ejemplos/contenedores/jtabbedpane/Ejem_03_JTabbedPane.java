package ejemplos.contenedores.jtabbedpane;

import javax.swing.*;  

public class Ejem_03_JTabbedPane {  
    public static void main(String[] args) {  
        JFrame marco = new JFrame("Ejemplo JTabbedPane Inferior");  

        // Crear paneles
        JPanel panel1 = new JPanel();  
        panel1.add(new JLabel("Pestaña 1 - Contenido"));  

        JPanel panel2 = new JPanel();  
        panel2.add(new JLabel("Pestaña 2 - Contenido"));  

        JPanel panel3 = new JPanel();  
        panel3.add(new JLabel("Pestaña 3 - Contenido"));  

        // Crear el JTabbedPane y cambiar la posición de las pestañas a la parte inferior
        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.BOTTOM);  
        tabbedPane.add("Tab 1", panel1);  
        tabbedPane.add("Tab 2", panel2);  
        tabbedPane.add("Tab 3", panel3);  

        // Añadir el JTabbedPane al JFrame
        marco.add(tabbedPane);  
        marco.setSize(400, 300);  
        marco.setVisible(true);  
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  
}