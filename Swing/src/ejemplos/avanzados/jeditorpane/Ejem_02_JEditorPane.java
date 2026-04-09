package ejemplos.avanzados.jeditorpane;

import javax.swing.JEditorPane;
import javax.swing.JFrame;

public class Ejem_02_JEditorPane {
    JFrame miFrame = null;

    public static void main(String[] args) {
        new Ejem_02_JEditorPane().mostrar();
    }

    private void mostrar() {
        miFrame = new JFrame("Ejemplo JEditorPane con HTML");
        miFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        miFrame.setSize(400, 200);

        JEditorPane miPane = new JEditorPane();
        miPane.setContentType("text/html");
        miPane.setText("<h1>Importancia del Sueño</h1>"
                + "<p>Dormir es fundamental para una buena salud."
                + " Sin embargo, hacerlo en momentos inapropiados puede perjudicar tu rendimiento y bienestar.</p>");

        miFrame.setContentPane(miPane);
        miFrame.setVisible(true);
    }
}