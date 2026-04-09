package ejemplos.utilidades.jfilechooser;

import javax.swing.*;

public class Ejem_01_JFileChooser {
    public static void main(String[] args) {
        JFileChooser jf = new JFileChooser(); // Constructor por defecto
        jf.showSaveDialog(null); // Muestra el cuadro de diálogo para guardar
    }
}
