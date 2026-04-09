package ejemplos.utilidades.jfilechooser;

import javax.swing.*;

public class Ejem_02_JFileChooser {
    public static void main(String[] args) {
        JFileChooser jf = new JFileChooser("C:"); // Especifica un directorio
        jf.showSaveDialog(null); // Muestra el cuadro de diálogo para guardar
    }
}