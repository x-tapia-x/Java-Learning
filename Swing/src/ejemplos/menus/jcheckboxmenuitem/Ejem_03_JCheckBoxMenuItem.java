package ejemplos.menus.jcheckboxmenuitem;

import javax.swing.*;  
import java.awt.event.*;  

public class Ejem_03_JCheckBoxMenuItem {  
    Ejem_03_JCheckBoxMenuItem() {  
        // Crear el frame
        JFrame frame = new JFrame("Preferencias del Sistema");  

        // Crear la barra de menú
        JMenuBar menuBar = new JMenuBar();  

        // Crear el menú "Preferencias"
        JMenu preferencias = new JMenu("Preferencias");  
        menuBar.add(preferencias);  

        // Crear los JCheckBoxMenuItem para las opciones
        JCheckBoxMenuItem notificaciones = new JCheckBoxMenuItem("Activar Notificaciones");  
        JCheckBoxMenuItem modoOscuro = new JCheckBoxMenuItem("Modo Oscuro");  
        JCheckBoxMenuItem actualizaciones = new JCheckBoxMenuItem("Descargar Actualizaciones Automáticamente");  

        // Añadir los JCheckBoxMenuItem al menú
        preferencias.add(notificaciones);  
        preferencias.add(modoOscuro);  
        preferencias.add(actualizaciones);  

        // Crear una etiqueta para mostrar las opciones seleccionadas
        JLabel etiqueta = new JLabel("Opciones seleccionadas: Ninguna");  
        etiqueta.setBounds(50, 150, 400, 30);  

        // Añadir ActionListener para mostrar los cambios
        ActionListener listener = e -> {
            String estado = "Opciones seleccionadas: ";
            estado += notificaciones.getState() ? "Notificaciones Activadas, " : "Notificaciones Desactivadas, ";
            estado += modoOscuro.getState() ? "Modo Oscuro Activado, " : "Modo Oscuro Desactivado, ";
            estado += actualizaciones.getState() ? "Actualizaciones Automáticas Activadas" : "Actualizaciones Automáticas Desactivadas";
            etiqueta.setText(estado);
        };

        // Asignar el listener a cada JCheckBoxMenuItem
        notificaciones.addActionListener(listener);  
        modoOscuro.addActionListener(listener);  
        actualizaciones.addActionListener(listener);  

        // Configuración del frame
        frame.add(etiqueta);  
        frame.setJMenuBar(menuBar);  
        frame.setLayout(null);  
        frame.setSize(500, 400);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_03_JCheckBoxMenuItem();  
    }  
}
