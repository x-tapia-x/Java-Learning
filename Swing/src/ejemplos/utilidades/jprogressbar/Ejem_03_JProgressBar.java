package ejemplos.utilidades.jprogressbar;

import javax.swing.*;    

public class Ejem_03_JProgressBar extends JFrame {    
    JProgressBar barraProgreso;    
    int i = 0;    

    Ejem_03_JProgressBar(){    
        // Crear una barra de progreso
        barraProgreso = new JProgressBar(0, 100);    
        barraProgreso.setBounds(40, 40, 160, 30);    
        barraProgreso.setValue(0);    

        // Mostrar un texto personalizado
        barraProgreso.setString("Cargando...");    
        barraProgreso.setStringPainted(true);    

        // Añadir la barra de progreso al JFrame
        add(barraProgreso);    

        // Configurar el JFrame
        setSize(250, 150);    
        setLayout(null);    
    }    

    public void iniciarProgreso(){    
        while(i <= 100){    
            barraProgreso.setValue(i);    
            i += 10;    

            // Cambiar el texto cuando alcanza el 100%
            if(i > 100) {
                barraProgreso.setString("¡Completado!");    
            }

            try {
                Thread.sleep(200);    
            } catch(Exception e) {
                e.printStackTrace();
            }    
        }    
    }    

    public static void main(String[] args) {    
        Ejem_03_JProgressBar ventana = new Ejem_03_JProgressBar();    
        ventana.setVisible(true);    
        ventana.iniciarProgreso();    
    }    
} 