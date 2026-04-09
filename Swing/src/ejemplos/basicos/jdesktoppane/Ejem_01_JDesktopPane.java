package ejemplos.basicos.jdesktoppane;

import java.awt.BorderLayout;  
import java.awt.Container;  
import javax.swing.JDesktopPane;  
import javax.swing.JFrame;  
import javax.swing.JInternalFrame;  
import javax.swing.JLabel;  

public class Ejem_01_JDesktopPane extends JFrame {  
    public Ejem_01_JDesktopPane() {  
        // Crear un JDesktopPane
        CustomDesktopPane desktopPane = new CustomDesktopPane();  
        Container contentPane = getContentPane();  
        contentPane.add(desktopPane, BorderLayout.CENTER);  
        desktopPane.mostrarVentanas(desktopPane);  

        setTitle("Ejemplo de JDesktopPane");  
        setSize(400, 400);  
        setVisible(true);  
        setDefaultCloseOperation(EXIT_ON_CLOSE);  
    }  

    public static void main(String args[]) {  
        new Ejem_01_JDesktopPane();  
    }  
}  

// Clase que extiende JDesktopPane para manejar ventanas internas
class CustomDesktopPane extends JDesktopPane {  
    int numFrames = 3, x = 30, y = 30;  

    public void mostrarVentanas(CustomDesktopPane dp) {  
        for (int i = 0; i < numFrames; ++i) {  
            // Crear una JInternalFrame
            JInternalFrame jframe = new JInternalFrame("Ventana Interna " + (i + 1), true, true, true, true);  
            jframe.setBounds(x, y, 250, 85);  

            // Agregar contenido a la ventana interna
            Container c1 = jframe.getContentPane();  
            c1.add(new JLabel("Este es el contenido de la ventana " + (i + 1)));  

            // Añadir la ventana interna al JDesktopPane
            dp.add(jframe);  
            jframe.setVisible(true);  

            // Cambiar la posición para la siguiente ventana
            y += 100;  
        }  
    }  
}