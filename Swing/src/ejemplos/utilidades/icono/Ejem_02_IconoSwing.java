package ejemplos.utilidades.icono;

import javax.swing.*;  
import java.awt.*;  

class Ejem_02_IconoSwing {   
    Ejem_02_IconoSwing(){   
        // Crear un JFrame
        JFrame frame = new JFrame();   

        // Obtener la imagen del icono utilizando Toolkit
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/Directorio/images.png"));  

        // Establecer el icono en la barra de título
        frame.setIconImage(icono);  

        // Configuración del JFrame
        frame.setLayout(null);   
        frame.setSize(200, 200);   
        frame.setVisible(true);   
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
    }   

    public static void main(String args[]){   
        new Ejem_02_IconoSwing();   
    }   
}