package ejemplos.avanzados.jeditorpane;

import javax.swing.JEditorPane;
import javax.swing.JFrame;

public class Ejem_01_JEditorPane {
    JFrame miFrame = null;

    public static void main(String[] args) {
        new Ejem_01_JEditorPane().mostrar();
    }

    private void mostrar() {
        miFrame = new JFrame("Ejemplo JEditorPane");
        miFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        miFrame.setSize(400, 200);

        JEditorPane miPane = new JEditorPane();
        miPane.setContentType("text/plain");
        miPane.setText("Dormir es necesario para mantener una buena salud."
                + " Sin embargo, dormir en momentos innecesarios puede afectar nuestra salud y productividad.");

        miFrame.setContentPane(miPane);
        miFrame.setVisible(true);
    }
}
