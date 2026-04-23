package gestoresDeDisposición.BoxLayout;

import java.awt.*;
import javax.swing.*;

public class BoxLayout_ejer02_X_AXIS extends Frame {
    Button botones[];

    public BoxLayout_ejer02_X_AXIS() {
        botones = new Button[5];

        // Crear botones y añadirlos al Frame
        for (int i = 0; i < 5; i++) {
            botones[i] = new Button("Botón " + (i + 1));
            add(botones[i]);
        }

        // Configurar BoxLayout para organizar horizontalmente (X_AXIS)
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        setSize(400, 400);
        setVisible(true);
    }

    public static void main(String args[]) {
        new BoxLayout_ejer02_X_AXIS();
    }
}
