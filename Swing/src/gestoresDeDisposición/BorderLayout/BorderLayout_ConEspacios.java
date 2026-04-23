package gestoresDeDisposición.BorderLayout;

import java.awt.*;
import javax.swing.*;    

public class BorderLayout_ConEspacios {    
    JFrame marco;    

    BorderLayout_ConEspacios() {    
        marco = new JFrame();    

        // Creando botones
        JButton botonNorte = new JButton("NORTE");
        JButton botonSur = new JButton("SUR");
        JButton botonEste = new JButton("ESTE");
        JButton botonOeste = new JButton("OESTE");
        JButton botonCentro = new JButton("CENTRO");

        // Añadiendo botones a las regiones correspondientes
        marco.add(botonNorte, BorderLayout.NORTH);    
        marco.add(botonSur, BorderLayout.SOUTH);    
        marco.add(botonEste, BorderLayout.EAST);    
        marco.add(botonOeste, BorderLayout.WEST);    
        marco.add(botonCentro, BorderLayout.CENTER);    

        // Configurando el marco
        marco.setSize(300, 300);    
        marco.setVisible(true);    
    }    

    public static void main(String[] args) {    
        new BorderLayout_ConEspacios();    
    }    
}