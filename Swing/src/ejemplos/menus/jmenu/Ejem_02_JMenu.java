package ejemplos.menus.jmenu;

import javax.swing.*;    
import java.awt.event.*;    

public class Ejem_02_JMenu implements ActionListener {    
    JFrame frame;    
    JMenuBar menuBar;    
    JMenu archivo, editar, ayuda;    
    JMenuItem cortar, copiar, pegar, seleccionarTodo;    
    JTextArea areaTexto;    

    Ejem_02_JMenu() {    
        frame = new JFrame();    

        // Crear elementos de menú
        cortar = new JMenuItem("Cortar");    
        copiar = new JMenuItem("Copiar");    
        pegar = new JMenuItem("Pegar");    
        seleccionarTodo = new JMenuItem("Seleccionar Todo");    

        // Añadir ActionListener a los elementos de menú
        cortar.addActionListener(this);    
        copiar.addActionListener(this);    
        pegar.addActionListener(this);    
        seleccionarTodo.addActionListener(this);    

        // Crear barra de menú
        menuBar = new JMenuBar();    

        // Crear menús
        archivo = new JMenu("Archivo");    
        editar = new JMenu("Editar");    
        ayuda = new JMenu("Ayuda");     

        // Añadir elementos al menú "Editar"
        editar.add(cortar);  
        editar.add(copiar);  
        editar.add(pegar);  
        editar.add(seleccionarTodo);    

        // Añadir menús a la barra de menú
        menuBar.add(archivo);    
        menuBar.add(editar);    
        menuBar.add(ayuda);    

        // Crear área de texto
        areaTexto = new JTextArea();    
        areaTexto.setBounds(5, 5, 360, 320);    

        // Añadir componentes al frame
        frame.add(menuBar);  
        frame.add(areaTexto);    
        frame.setJMenuBar(menuBar);  
        frame.setLayout(null);    
        frame.setSize(400, 400);    
        frame.setVisible(true);    
    }     

    // Manejo de eventos para los elementos de menú
    public void actionPerformed(ActionEvent e) {    
        if (e.getSource() == cortar)    
            areaTexto.cut();    
        if (e.getSource() == copiar)    
            areaTexto.copy();    
        if (e.getSource() == pegar)    
            areaTexto.paste();    
        if (e.getSource() == seleccionarTodo)    
            areaTexto.selectAll();    
    }     

    public static void main(String[] args) {    
        new Ejem_02_JMenu();    
    }    
}