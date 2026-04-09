package ejemplos.controles.jcheckbox;

import javax.swing.*;  
import java.awt.event.*;  

public class Ejem_04_JCheckBox extends JFrame implements ActionListener {  
    JCheckBox cb1, cb2, cb3;  
    JButton botonMostrar;  

    Ejem_04_JCheckBox() {  
        cb1 = new JCheckBox("Programación");  
        cb1.setBounds(100, 100, 150, 20);  

        cb2 = new JCheckBox("Diseño Gráfico");  
        cb2.setBounds(100, 150, 150, 20);  

        cb3 = new JCheckBox("Marketing Digital");  
        cb3.setBounds(100, 200, 150, 20);  

        botonMostrar = new JButton("Mostrar");  
        botonMostrar.setBounds(100, 250, 100, 30);  
        botonMostrar.addActionListener(this);  

        add(cb1);  
        add(cb2);  
        add(cb3);  
        add(botonMostrar);  

        setSize(400, 400);  
        setLayout(null);  
        setVisible(true);  
        setDefaultCloseOperation(EXIT_ON_CLOSE);  
    }  

    public void actionPerformed(ActionEvent e) {  
        String habilidades = "Habilidades seleccionadas:\n";  

        if (cb1.isSelected()) {  
            habilidades += "Programación\n";  
        }  


 if (cb2.isSelected()) {  
            habilidades += "Diseño Gráfico\n";  
        }  
        if (cb3.isSelected()) {  
            habilidades += "Marketing Digital\n";  
        }  

        JOptionPane.showMessageDialog(this, habilidades);  
    }  

    public static void main(String[] args) {  
        new Ejem_04_JCheckBox();  
    }  
}
