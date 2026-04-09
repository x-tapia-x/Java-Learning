package ejemplos.basicos.jlayeredpane;

import javax.swing.*;  
import java.awt.*;  

public class Ejem_02_JLayeredPane extends JFrame {  
  public Ejem_02_JLayeredPane() {  
    super("Ejemplo de JLayeredPane con Imágenes");  
    setSize(400, 400);  

    JLayeredPane pane = getLayeredPane();  

    // Crear etiquetas con íconos
    JLabel etiqueta1 = new JLabel(new ImageIcon("imagen1.png"));
    etiqueta1.setBounds(30, 30, 150, 150);

    JLabel etiqueta2 = new JLabel(new ImageIcon("imagen2.png"));
    etiqueta2.setBounds(60, 60, 150, 150);

    JLabel etiqueta3 = new JLabel(new ImageIcon("imagen3.png"));
    etiqueta3.setBounds(90, 90, 150, 150);

    // Agregar las etiquetas al pane en diferentes capas
    pane.add(etiqueta1, new Integer(1));  // Capa inferior
    pane.add(etiqueta2, new Integer(2));  // Capa media
    pane.add(etiqueta3, new Integer(3));  // Capa superior
  }  

  public static void main(String[] args) {  
      Ejem_02_JLayeredPane panel = new Ejem_02_JLayeredPane();  
      panel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
      panel.setVisible(true);  
  }  
}