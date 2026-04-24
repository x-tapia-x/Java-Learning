package gestoresDeDisposición.ScrollPaneLayout;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;

public class ScrollPaneLayout_ejer02 extends JFrame {
    JScrollPane scrollPane;

    public ScrollPaneLayout_ejer02() {
        super("Visualización de Ratings con JScrollPane");

        // Configurar el tamaño de la ventana
        setSize(310, 210);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        crearPanelInterno(); // Método que crea los componentes internos

        setVisible(true); // Mostrar la ventana
    }

    // Método que crea el panel interno con botones y etiquetas
    public void crearPanelInterno() {
        JRadioButton[][] botonesRadio = new JRadioButton[12][5];
        String[] etiquetas = {"RATING ", "  *", " * * ", "* * * ", " * * * * ", " * * * * * "};
        String[] categorias = {"CCNA", "Patrones de Diseño", "Java", "Python", "Algoritmos",
                "JavaScript", "Sistemas Operativos", "Estructuras de Datos", "PHP", "C#", "Concurrencia"};

        JPanel panel = new JPanel();
        panel.setSize(610, 410);
        panel.setLayout(new GridLayout(12, 6, 10, 0));

        // Crear los botones de radio y etiquetas
        for (int fila = 0; fila < 12; fila++) {
            ButtonGroup grupoBotones = new ButtonGroup();
            for (int col = 0; col < 6; col++) {
                if (fila == 0) {
                    panel.add(new JLabel(etiquetas[col]));
                } else {
                    if (col == 0) {
                        panel.add(new JLabel(categorias[fila - 1]));
                    } else {
                        botonesRadio[fila - 1][col - 1] = new JRadioButton();
                        grupoBotones.add(botonesRadio[fila - 1][col - 1]);
                        panel.add(botonesRadio[fila - 1][col - 1]);
                    }
                }
            }
        }

        // Crear el JScrollPane con el panel
        scrollPane = new JScrollPane(panel);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        new ScrollPaneLayout_ejer02();
    }
}