package ejemplos.controles.jradiobutton;

import javax.swing.*;    
import java.awt.event.*;    

public class Ejem_03_JRadioButton extends JFrame implements ActionListener {    
    JRadioButton r1, r2, r3;    
    JButton boton;    

    Ejem_03_JRadioButton() {      
        JLabel pregunta = new JLabel("¿Cuál es el lenguaje que usa JVM?");    
        pregunta.setBounds(50, 50, 250, 20);    

        r1 = new JRadioButton("A) C++");    
        r1.setBounds(50, 100, 150, 30);      

        r2 = new JRadioButton("B) Java");    
        r2.setBounds(50, 150, 150, 30);    

        r3 = new JRadioButton("C) Python");    
        r3.setBounds(50, 200, 150, 30);    

        ButtonGroup grupo = new ButtonGroup();    
        grupo.add(r1);  
        grupo.add(r2);  
        grupo.add(r3);    

        boton = new JButton("Verificar");    
        boton.setBounds(100, 250, 100, 30);    
        boton.addActionListener(this);    

        add(pregunta);  
        add(r1);  
        add(r2);  
        add(r3);  
        add(boton);    

        setSize(400, 400);    
        setLayout(null);    
        setVisible(true);    
        setDefaultCloseOperation(EXIT_ON_CLOSE);  
    }    

    public void actionPerformed(ActionEvent e) {    
        if (r2.isSelected()) {    
            JOptionPane.showMessageDialog(this, "¡Respuesta Correcta!");    
        } else {    
            JOptionPane.showMessageDialog(this, "Respuesta Incorrecta.");    
        }    
    }    

    public static void main(String[] args) {    
        new Ejem_03_JRadioButton();    
    }    
}