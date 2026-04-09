package ejemplos.menus.jmenu;

import javax.swing.*;  

public class Ejem_03_JMenu {  
    JFrame frame;  
    JMenu menuPrincipal, submenuArchivos, submenuEdicion;  
    JMenuItem abrir, guardar, salir, copiar, pegar;  

    Ejem_03_JMenu() {  
        frame = new JFrame("Menú con Submenús");  

        // Crear barra de menú
        JMenuBar menuBar = new JMenuBar();  

        // Crear menú principal
        menuPrincipal = new JMenu("Archivo");  

        // Crear submenús
        submenuArchivos = new JMenu("Gestionar Archivos");  
        submenuEdicion = new JMenu("Opciones de Edición");  

        // Crear elementos de menú
        abrir = new JMenuItem("Abrir");  
        guardar = new JMenuItem("Guardar");  
        salir = new JMenuItem("Salir");  
        copiar = new JMenuItem("Copiar");  
        pegar = new JMenuItem("Pegar");  

        // Añadir elementos al submenú de archivos
        submenuArchivos.add(abrir);  
        submenuArchivos.add(guardar);  

        // Añadir elementos al submenú de edición
        submenuEdicion.add(copiar);  
        submenuEdicion.add(pegar);  

        // Añadir submenús al menú principal
        menuPrincipal.add(submenuArchivos);  
        menuPrincipal.add(submenuEdicion);  
        menuPrincipal.add(salir);  

        // Añadir menú a la barra de menú
        menuBar.add(menuPrincipal);  

        // Establecer barra de menú en el frame
        frame.setJMenuBar(menuBar);  
        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_03_JMenu();  
    }  
}