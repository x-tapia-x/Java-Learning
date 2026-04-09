package ejemplos.avanzados.jtextpane;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;

public class Ejem_01_JTextPane {
    public static void main(String args[]) throws BadLocationException {
        JFrame frame = new JFrame("Ejemplo JTextPane");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container cp = frame.getContentPane();

        // Crear el JTextPane
        JTextPane pane = new JTextPane();

        // Crear un conjunto de atributos para el texto
        SimpleAttributeSet attributeSet = new SimpleAttributeSet();
        StyleConstants.setBold(attributeSet, true); // Negrita

        // Aplicar el atributo al texto antes de insertarlo
        pane.setCharacterAttributes(attributeSet, true);
        pane.setText("Bienvenido");

        // Cambiar atributos para el siguiente texto
        attributeSet = new SimpleAttributeSet();
        StyleConstants.setItalic(attributeSet, true); // Cursiva
        StyleConstants.setForeground(attributeSet, Color.red); // Texto en rojo
        StyleConstants.setBackground(attributeSet, Color.blue); // Fondo azul

        // Obtener el documento asociado al JTextPane e insertar más texto
        Document doc = pane.getStyledDocument();
        doc.insertString(doc.getLength(), " a Java ", attributeSet);

        // Insertar texto sin atributos adicionales
        attributeSet = new SimpleAttributeSet();
        doc.insertString(doc.getLength(), "Mundo", attributeSet);

        // Agregar el JTextPane a un JScrollPane
        JScrollPane scrollPane = new JScrollPane(pane);
        cp.add(scrollPane, BorderLayout.CENTER);

        // Configurar el JFrame
        frame.setSize(400, 300);
        frame.setVisible(true);
    }
}