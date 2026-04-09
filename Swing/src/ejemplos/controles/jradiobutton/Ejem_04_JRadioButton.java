package ejemplos.controles.jradiobutton;

import javax.swing.*;    
import java.awt.event.*;    

public class Ejem_04_JRadioButton extends JFrame implements ActionListener {    
    JRadioButton rb1, rb2, rb3;    
    JButton botonMostrar;    

    Ejem_04_JRadioButton() {      
        JLabel label = new JLabel("Selecciona tu tema de interés:");    
        label.setBounds(50, 50, 250, 20);    

        rb1 = new JRadioButton("Tecnología");    
        rb1.setBounds(50, 100, 150, 30);      

        rb2 = new JRadioButton("Deportes");    
        rb2.setBounds(50, 150, 150, 30);    

        rb3 = new JRadioButton("Música");    
        rb3.setBounds(50, 200, 150, 30);    

        ButtonGroup grupo = new ButtonGroup();    
        grupo.add(rb1);  
        grupo.add(rb2);  
        grupo.add(rb3);    

        botonMostrar = new JButton("Mostrar");    
        botonMostrar.setBounds(100, 250, 100, 30);    
        botonMostrar.addActionListener(this);    

        add(label);  
        add(rb1);  
        add(rb2);  
        add(rb3);  
        add(botonMostrar);    

        setSize(400, 400);    
        setLayout(null);


        setVisible(true);    
        setDefaultCloseOperation(EXIT_ON_CLOSE);  
    }    

    public void actionPerformed(ActionEvent e) {    
        if (rb1.isSelected()) {    
            JOptionPane.showMessageDialog(this, "Has seleccionado Tecnología.");    
        } else if (rb2.isSelected()) {    
            JOptionPane.showMessageDialog(this, "Has seleccionado Deportes.");    
        } else if (rb3.isSelected()) {    
            JOptionPane.showMessageDialog(this, "Has seleccionado Música.");    
        }    
    }    

    public static void main(String[] args) {    
        new Ejem_04_JRadioButton();    
    }    
}
