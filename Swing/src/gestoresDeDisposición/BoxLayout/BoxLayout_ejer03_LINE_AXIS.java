package gestoresDeDisposición.BoxLayout;

import java.awt.*;
import javax.swing.*;

public class BoxLayout_ejer03_LINE_AXIS extends Frame {
    Button botones[];

    public BoxLayout_ejer03_LINE_AXIS() {
        botones = new Button[5];

        // Configurar la orientación para que los botones se alineen de derecha a izquierda
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        // Crear botones y añadirlos al Frame
        for (int i = 0; i < 5; i++) {
            botones[i] = new Button("Botón " + (i + 1));
            add(botones[i]);
        }

        // Configurar BoxLayout con LINE_AXIS
        setLayout(new BoxLayout(this, BoxLayout.LINE_AXIS));
        setSize(400, 400);
        setVisible(true);
    }

    public static void main(String argvs[]) {
        new BoxLayout_ejer03_LINE_AXIS();
    }
}