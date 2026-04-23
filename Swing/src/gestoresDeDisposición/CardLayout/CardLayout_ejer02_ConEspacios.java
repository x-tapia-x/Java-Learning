package gestoresDeDisposición.CardLayout;

import java.awt.*;    
import javax.swing.*;    
import java.awt.event.*;    

public class CardLayout_ejer02_ConEspacios extends JFrame implements ActionListener {    
    CardLayout cardLayout;    
    JButton btn1, btn2, btn3;    
    Container contenedor;    

    CardLayout_ejer02_ConEspacios() {    
        contenedor = getContentPane();    
        cardLayout = new CardLayout(40, 30);  // Espacio horizontal de 40 y vertical de 30 
        contenedor.setLayout(cardLayout);    

        // Creando botones
        btn1 = new JButton("Apple");    
        btn2 = new JButton("Boy");    
        btn3 = new JButton("Cat");    

        // Añadiendo ActionListener
        btn1.addActionListener(this);    
        btn2.addActionListener(this);    
        btn3.addActionListener(this);    

        // Añadiendo los botones al contenedor
        contenedor.add("a", btn1);  
        contenedor.add("b", btn2);  
        contenedor.add("c", btn3);  
    }    

    public void actionPerformed(ActionEvent e) {    
        cardLayout.next(contenedor);  // Cambia a la siguiente tarjeta  
    }    

    public static void main(String[] args) {    
        CardLayout_ejer02_ConEspacios ventana = new CardLayout_ejer02_ConEspacios();    
        ventana.setSize(400, 400);    
        ventana.setVisible(true);    
        ventana.setDefaultCloseOperation(EXIT_ON_CLOSE);    
    }    
}