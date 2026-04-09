package ejemplos.utilidades.jprogressbar;

import javax.swing.*;    

public class Ejem_02_JProgressBar extends JFrame {    
    JProgressBar barraProgreso;    
    int i = 0;    

    Ejem_02_JProgressBar(){    
        // Crear una barra de progreso con orientación vertical
        barraProgreso = new JProgressBar(SwingConstants.VERTICAL, 0, 100);    
        barraProgreso.setBounds(40, 40, 30, 160);  // Establecer el tamaño en vertical
        barraProgreso.setValue(0);    
        barraProgreso.setStringPainted(true);  // Mostrar el texto del progreso

        // Añadir la barra de progreso al JFrame
        add(barraProgreso);    

        // Configurar el JFrame
        setSize(150, 250);    
        setLayout(null);    
    }    

    // Método para simular el progreso
    public void iniciarProgreso(){    
        while(i <= 100){    
            barraProgreso.setValue(i);    
            i += 10;    

            try {
                Thread.sleep(200);    
            } catch(Exception e) {
                e.printStackTrace();
            }    
        }    
    }    

    public static void main(String[] args) {    
        Ejem_02_JProgressBar ventana = new Ejem_02_JProgressBar();    
        ventana.setVisible(true);    
        ventana.iniciarProgreso();    
    }    
} 