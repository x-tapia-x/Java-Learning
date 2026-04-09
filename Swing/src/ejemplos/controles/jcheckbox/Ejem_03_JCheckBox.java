package ejemplos.controles.jcheckbox;

import javax.swing.*;  
import java.awt.event.*;  

public class Ejem_03_JCheckBox extends JFrame implements ActionListener {  
    JLabel label;  
    JCheckBox cb1, cb2, cb3;  
    JButton botonOrdenar;  

    Ejem_03_JCheckBox() {  
        label = new JLabel("Sistema de Pedido de Comida");  
        label.setBounds(50, 50, 300, 20);  

        cb1 = new JCheckBox("Pizza @ 100");  
        cb1.setBounds(100, 100, 150, 20);  

        cb2 = new JCheckBox("Burger @ 30");  
        cb2.setBounds(100, 150, 150, 20);  

        cb3 = new JCheckBox("Tea @ 10");  
        cb3.setBounds(100, 200, 150, 20);  

        botonOrdenar = new JButton("Ordenar");  
        botonOrdenar.setBounds(100, 250, 100, 30);  
        botonOrdenar.addActionListener(this);  

        add(label);  
        add(cb1);  
        add(cb2);  
        add(cb3);  
        add(botonOrdenar);  

        setSize(400, 400);  
        setLayout(null);  
        setVisible(true);  
        setDefaultCloseOperation(EXIT_ON_CLOSE);  
    }  

    public void actionPerformed(ActionEvent e) {  
        float total = 0;  
        String mensaje = "";  

        if (cb1.isSelected()) {  
            total += 100;  
            mensaje += "Pizza: 100\n";  
        }  
        if (cb2.isSelected()) {  
            total += 30;  
            mensaje += "Burger: 30\n";  
        }  
        if (cb3.isSelected()) {  
            total += 10;  
            mensaje += "Tea: 10\n";  
        }  

        mensaje += "-----------------\nTotal: " + total;  
        JOptionPane.showMessageDialog(this, mensaje);  
    }  

    public static void main(String[] args) {  
        new Ejem_03_JCheckBox();  
    }  
}