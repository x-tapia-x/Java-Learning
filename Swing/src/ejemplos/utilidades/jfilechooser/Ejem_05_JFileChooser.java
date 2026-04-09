package ejemplos.utilidades.jfilechooser;

import javax.swing.*;

public class Ejem_05_JFileChooser {
    public static void main(String[] args) {
        JFileChooser jf = new JFileChooser("C:/Archivos"); 
        jf.showSaveDialog(null);
    }
}