package ejemplos.controles.jtogglebutton;

import java.awt.FlowLayout;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JFrame;
import javax.swing.JToggleButton;

public class Ejem_01_JToggleButton extends JFrame implements ItemListener {

    private JToggleButton toggleButton;

    public Ejem_01_JToggleButton() {
        setTitle("Ejemplo de JToggleButton");
        setLayout(new FlowLayout());

        toggleButton = new JToggleButton("ON");
        toggleButton.addItemListener(this);

        add(toggleButton);

        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (toggleButton.isSelected()) {
            toggleButton.setText("OFF");
        } else {
            toggleButton.setText("ON");
        }
    }

    public static void main(String[] args) {
        new Ejem_01_JToggleButton();
    }
}