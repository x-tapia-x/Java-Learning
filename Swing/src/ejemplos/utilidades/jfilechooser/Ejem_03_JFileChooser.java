package ejemplos.utilidades.jfilechooser;

import javax.swing.*;
import javax.swing.filechooser.FileSystemView;

public class Ejem_03_JFileChooser {
    public static void main(String[] args) {
        JFileChooser jf = new JFileChooser("C:", FileSystemView.getFileSystemView());
        jf.showSaveDialog(null);
    }
}
