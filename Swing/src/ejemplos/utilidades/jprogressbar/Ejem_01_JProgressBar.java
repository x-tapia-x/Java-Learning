package ejemplos.utilidades.jprogressbar;

import javax.swing.*;    

public class Ejem_01_JProgressBar extends JFrame {    
    JProgressBar barraProgreso;    
    int i = 0; // Valor inicial de la barra

    Ejem_01_JProgressBar(){    
        // Crear la barra de progreso con un rango de 0 a 100
        barraProgreso = new JProgressBar(0, 100);    
        barraProgreso.setBounds(40, 40, 160, 30);     
        barraProgreso.setValue(0);  // Valor inicial de la barra   
        barraProgreso.setStringPainted(true);  // Mostrar el texto del progreso

        // Añadir la barra de progreso al JFrame
        add(barraProgreso);    

        // Configurar el JFrame
        setSize(250, 150);    
        setLayout(null);    
    }    

    // Método para simular el progreso
    public void iniciarProgreso(){    
        while(i <= 100){    
            barraProgreso.setValue(i);    
            i += 10; // Aumentar el valor de la barra

            try {
                Thread.sleep(200);  // Simular un retardo en el progreso
            } catch(Exception e) {
                e.printStackTrace();
            }    
        }    
    }    

    public static void main(String[] args) {    
        Ejem_01_JProgressBar ventana = new Ejem_01_JProgressBar();    
        ventana.setVisible(true);    
        ventana.iniciarProgreso();    
    }    
} 