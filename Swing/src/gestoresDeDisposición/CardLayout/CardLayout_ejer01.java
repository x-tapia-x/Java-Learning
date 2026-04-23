package gestoresDeDisposición.CardLayout;

import java.awt.*;    
import javax.swing.*;   
import java.awt.event.*;    

public class CardLayout_ejer01 extends JFrame implements ActionListener {    

    CardLayout cardLayout;    
    JButton btn1, btn2, btn3;    
    Container contenedor;   

    // Constructor
    CardLayout_ejer01() {    
        contenedor = getContentPane();    
        cardLayout = new CardLayout();    
        contenedor.setLayout(cardLayout);    

        // Creando los botones
        btn1 = new JButton("Apple");    
        btn2 = new JButton("Boy");    
        btn3 = new JButton("Cat");    

        // Añadiendo los botones al contenedor
        contenedor.add("a", btn1);  
        contenedor.add("b", btn2);  
        contenedor.add("c", btn3);  

        // Añadiendo ActionListener a los botones
        btn1.addActionListener(this);    
        btn2.addActionListener(this);    
        btn3.addActionListener(this);   
    }    

    public void actionPerformed(ActionEvent e) {    
        cardLayout.next(contenedor);  // Cambia a la siguiente tarjeta  
    }    

    public static void main(String[] args) {     
        CardLayout_ejer01 ventana = new CardLayout_ejer01();    
        ventana.setSize(300, 300);    
        ventana.setVisible(true);    
        ventana.setDefaultCloseOperation(EXIT_ON_CLOSE);    
    }    
}