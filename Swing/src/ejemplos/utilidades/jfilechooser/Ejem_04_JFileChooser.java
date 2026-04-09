package ejemplos.utilidades.jfilechooser;

import javax.swing.*;
import javax.swing.filechooser.FileSystemView;

public class Ejem_04_JFileChooser {
    public static void main(String[] args) {
        JFileChooser jf = new JFileChooser(FileSystemView.getFileSystemView());
        jf.showSaveDialog(null);
    }
}
