package ejemplos.contenedores.jtabbedpane;

import javax.swing.*;  
import java.awt.event.*;  
import java.awt.*;  

public class Ejem_02_JTabbedPane extends JFrame implements ActionListener {  
    JTabbedPane tabbedPane;  
    JLabel label;  

    Ejem_02_JTabbedPane() {  
        // Crear el JTabbedPane
        tabbedPane = new JTabbedPane();  
        tabbedPane.setBounds(50, 50, 400, 200);  

        // Crear paneles
        JPanel panel1 = new JPanel();  
        panel1.add(new JLabel("Contenido en Pestaña 1"));  

        JPanel panel2 = new JPanel();  
        panel2.add(new JLabel("Contenido en Pestaña 2"));  

        JPanel panel3 = new JPanel();  
        panel3.add(new JLabel("Contenido en Pestaña 3"));  

        // Añadir paneles al JTabbedPane con iconos
        ImageIcon icono = new ImageIcon("ruta_del_icono.png");  
        tabbedPane.addTab("Pestaña 1", icono, panel1);  
        tabbedPane.addTab("Pestaña 2", icono, panel2);  
        tabbedPane.addTab("Pestaña 3", icono, panel3);  

        // Crear un JLabel para mostrar el índice de la pestaña seleccionada
        label = new JLabel();  
        label.setBounds(50, 300, 400, 30);  

        // Añadir ActionListener al JTabbedPane
        tabbedPane.addChangeListener(e -> {  
            int selectedIndex = tabbedPane.getSelectedIndex();  
            label.setText("Pestaña seleccionada: " + (selectedIndex + 1));  
        });  

        // Añadir componentes al JFrame
        add(tabbedPane);  
        add(label);  
        setSize(500, 400);  
        setLayout(null);  
        setVisible(true);  
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }  

    public static void main(String[] args) {  
        new Ejem_02_JTabbedPane();  
    }  

    @Override  
    public void actionPerformed(ActionEvent e) {  
        // Manejador de eventos si es necesario
    }  
}