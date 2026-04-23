package gestoresDeDisposición.BorderLayout;
import java.awt.*;    
import javax.swing.*;    

public class BorderLayout_SinEspecificarRegiones {    
    JFrame marco;    

    BorderLayout_SinEspecificarRegiones() {    
        marco = new JFrame();    

        // Creando botones
        JButton botonNorte = new JButton("NORTE");
        JButton botonSur = new JButton("SUR");
        JButton botonEste = new JButton("ESTE");
        JButton botonOeste = new JButton("OESTE");
        JButton botonCentro = new JButton("CENTRO");

        // Agregando los botones sin especificar regiones
        marco.add(botonNorte);    
        marco.add(botonSur);    
        marco.add(botonEste);    
        marco.add(botonOeste);    
        marco.add(botonCentro);    

        // Configurando el marco
        marco.setSize(300, 300);    
        marco.setVisible(true);    
    }    

    public static void main(String[] args) {    
        new BorderLayout_SinEspecificarRegiones();    
    }    
}