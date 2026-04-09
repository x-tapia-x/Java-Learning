package ejemplos.menus.jcheckboxmenuitem;

import javax.swing.*;  
import java.awt.event.*;  

public class Ejem_02_JCheckBoxMenuItem {  
    Ejem_02_JCheckBoxMenuItem() {  
        // Crear el frame
        JFrame frame = new JFrame("Ejemplo de JCheckBoxMenuItem con Listener");  

        // Crear la barra de menú
        JMenuBar menuBar = new JMenuBar();  

        // Crear el menú
        JMenu menu = new JMenu("Configuración");  
        menuBar.add(menu);  

        // Crear los JCheckBoxMenuItem
        JCheckBoxMenuItem wifi = new JCheckBoxMenuItem("WiFi Activado");  
        JCheckBoxMenuItem bluetooth = new JCheckBoxMenuItem("Bluetooth Activado");  

        // Agregar los elementos al menú
        menu.add(wifi);  
        menu.add(bluetooth);  

        // Crear una etiqueta para mostrar los estados seleccionados
        JLabel etiqueta = new JLabel("Estado actual: ");  
        etiqueta.setBounds(50, 100, 300, 30);  

        // Añadir listeners a los JCheckBoxMenuItem
        wifi.addActionListener(e -> {
            if (wifi.getState()) {
                etiqueta.setText("WiFi Activado");
            } else {
                etiqueta.setText("WiFi Desactivado");
            }
        });  

        bluetooth.addActionListener(e -> {
            if (bluetooth.getState()) {
                etiqueta.setText("Bluetooth Activado");
            } else {
                etiqueta.setText("Bluetooth Desactivado");
            }
        });  

        // Configurar el frame
        frame.add(etiqueta);  
        frame.setJMenuBar(menuBar);  
        frame.setLayout(null);  
        frame.setSize(400, 300);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_02_JCheckBoxMenuItem();  
    }  
}