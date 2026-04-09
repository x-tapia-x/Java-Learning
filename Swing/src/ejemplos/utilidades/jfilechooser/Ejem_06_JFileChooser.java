package ejemplos.utilidades.jfilechooser;

import javax.swing.*;
import java.awt.event.*;
import java.io.File;

public class Ejem_06_JFileChooser extends JFrame implements ActionListener {

    JLabel label;

    Ejem_06_JFileChooser() {
        // Configuración del JFrame
        JFrame frame = new JFrame("Ejemplo JFileChooser");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Botones para abrir y guardar diálogos
        JButton openButton = new JButton("Abrir archivo");
        JButton saveButton = new JButton("Guardar archivo");

        // Etiqueta para mostrar el archivo seleccionado
        label = new JLabel("Ningún archivo seleccionado");

        // Añadir ActionListeners a los botones
        openButton.addActionListener(this);
        saveButton.addActionListener(this);

        // Panel para organizar los componentes
        JPanel panel = new JPanel();
        panel.add(openButton);
        panel.add(saveButton);
        panel.add(label);

        // Añadir el panel al marco
        frame.add(panel);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        // Crear JFileChooser
        JFileChooser fileChooser = new JFileChooser();
        int result;

        // Determinar qué botón se presionó
        if (e.getActionCommand().equals("Abrir archivo")) {
            result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                label.setText("Archivo seleccionado: " + selectedFile.getAbsolutePath());
            } else {
                label.setText("No se seleccionó ningún archivo.");
            }
        } else if (e.getActionCommand().equals("Guardar archivo")) {
            result = fileChooser.showSaveDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                label.setText("Archivo guardado en: " + selectedFile.getAbsolutePath());
            } else {
                label.setText("Operación cancelada.");
            }
        }
    }

    public static void main(String[] args) {
        new Ejem_06_JFileChooser();
    }
}