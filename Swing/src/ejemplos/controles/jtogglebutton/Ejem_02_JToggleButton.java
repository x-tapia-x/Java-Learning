package ejemplos.controles.jtogglebutton;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JToggleButton;

public class Ejem_02_JToggleButton extends JFrame {

    private JToggleButton toggleButton;
    private JLabel label;

    public Ejem_02_JToggleButton() {
        setTitle("JToggleButton con ActionListener");
        setLayout(new FlowLayout());

        toggleButton = new JToggleButton("Encender");
        label = new JLabel("Estado: Apagado");

        toggleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (toggleButton.isSelected()) {
                    label.setText("Estado: Encendido");
                    toggleButton.setText("Apagar");
                } else {
                    label.setText("Estado: Apagado");
                    toggleButton.setText("Encender");
                }
            }
        });

        add(toggleButton);
        add(label);

        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Ejem_02_JToggleButton();
    }
}