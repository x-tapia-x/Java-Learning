package ejemplos.controles.jcheckbox;

import javax.swing.*;  

public class Ejem_01_JCheckBox {  
    Ejem_01_JCheckBox() {  
        JFrame frame = new JFrame("Ejemplo de JCheckBox");  

        JCheckBox checkBox1 = new JCheckBox("C++");  
        checkBox1.setBounds(100, 100, 80, 50);  

        JCheckBox checkBox2 = new JCheckBox("Java", true);  
        checkBox2.setBounds(100, 150, 80, 50);  

        frame.add(checkBox1);  
        frame.add(checkBox2);  

        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_01_JCheckBox();  
    }  
}
