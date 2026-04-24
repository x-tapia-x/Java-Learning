package gestoresDeDisposición.GridBagLayout;

import java.awt.*;    
import javax.swing.*;    

public class GridBagLayout_ejer02_PesosDistribucion2 {  
    final static boolean shouldFill = true;  
    final static boolean shouldWeightX = true;  

    public static void addComponentsToPane(Container pane) {  
        JButton boton;  
        pane.setLayout(new GridBagLayout());  
        GridBagConstraints c = new GridBagConstraints();  

        if (shouldFill) {  
            c.fill = GridBagConstraints.HORIZONTAL;  
        }  

        // Primer botón
        boton = new JButton("Botón 1");  
        if (shouldWeightX) {  
            c.weightx = 0.5;  
        }  
        c.gridx = 0;  
        c.gridy = 0;  
        pane.add(boton, c);  

        // Segundo botón
        boton = new JButton("Botón 2");  
        c.gridx = 1;  
        c.gridy = 0;  
        pane.add(boton, c);  

        // Tercer botón
        boton = new JButton("Botón 3");  
        c.gridx = 2;  
        c.gridy = 0;  
        pane.add(boton, c);  

        // Cuarto botón largo
        boton = new JButton("Botón Largo");  
        c.fill = GridBagConstraints.HORIZONTAL;  
        c.ipady = 40;  
        c.weightx = 0.0;  
        c.gridwidth = 3;  
        c.gridx = 0;  
        c.gridy = 1;  
        pane.add(boton, c);  

        // Quinto botón
        boton = new JButton("5");  
        c.fill = GridBagConstraints.HORIZONTAL;  
        c.ipady = 0;  
        c.weighty = 1.0;  
        c.anchor = GridBagConstraints.PAGE_END;  
        c.insets = new Insets(10, 0, 0, 0);  
        c.gridx = 1;  
        c.gridwidth = 2;  
        c.gridy = 2;  
        pane.add(boton, c);  
    }  

    private static void crearYMostrarGUI() {  
        JFrame frame = new JFrame("Ejemplo de GridBagLayout");  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
        addComponentsToPane(frame.getContentPane());  
        frame.pack();  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        javax.swing.SwingUtilities.invokeLater(new Runnable() {  
            public void run() {  
                crearYMostrarGUI();  
            }  
        });  
    }  
}
