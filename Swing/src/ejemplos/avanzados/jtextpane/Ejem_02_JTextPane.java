package ejemplos.avanzados.jtextpane;

import javax.swing.JEditorPane;
import javax.swing.JFrame;

public class Ejem_02_JTextPane {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Ejemplo JTextPane con HTML");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        // Crear un JTextPane que interprete HTML
        JEditorPane pane = new JEditorPane();
        pane.setContentType("text/html");
        pane.setText("<h1>Java</h1><p>Este es un ejemplo de texto con <b>negrita</b> y <i>cursiva</i>.</p>");

        frame.setContentPane(pane);
        frame.setVisible(true);
    }
}