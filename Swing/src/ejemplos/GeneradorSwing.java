package ejemplos;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class GeneradorSwing {

    public static void main(String[] args) {

        generar("Swing", 4);
        generar("JButton", 5);
        generar("JLabel", 4);
        generar("JTextField", 4);
        generar("JTextArea", 5);
        generar("JPasswordField", 4);
        generar("JCheckBox", 4);
        generar("JRadioButton", 4);
        generar("JComboBox", 5);
        generar("JTable", 5);
        generar("JList", 4);
        generar("JOptionPane", 5);
        generar("JScrollBar", 4);
        generar("JMenu", 3);
        generar("JPopupMenu", 3);
        generar("JCheckBoxMenuItem", 3);
        generar("JSeparator", 3);
        generar("JProgressBar", 3);
        generar("JTree", 3);
        generar("JColorChooser", 3);
        generar("JTabbedPane", 3);
        generar("JSlider", 4);
        generar("JSpinner", 4);
        generar("JDialog", 3);
        generar("JPanel", 3);
        generar("JFileChooser", 6);
        generar("JToggleButton", 3);
        generar("JToolBar", 2);
        generar("JViewport", 2);
        generar("JFrame", 2);
        generar("JComponent", 2);
        generar("JLayeredPane", 2);
        generar("JDesktopPane", 2);
        generar("JEditorPane", 2);
        generar("JScrollPane", 3);
        generar("JSplitPane", 2);
        generar("JTextPane", 2);
        generar("JRootPane", 2);
        generar("ToolTip", 3);
        generar("Icono", 2);
        generar("JAR", 1);
    }

    public static void generar(String tema, int cantidad) {

        String grupo = obtenerGrupo(tema);
        String subpaquete = tema.toLowerCase().replace(" ", "_");

        String paquete = "ejemplos." + grupo + "." + subpaquete;
        String rutaBase = "src/" + paquete.replace(".", "/");

        File dir = new File(rutaBase);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        for (int i = 1; i <= cantidad; i++) {

            String numero = String.format("%02d", i);
            String nombreClase = "Ejem_" + numero + "_" + tema.replace(" ", "_");

            File archivo = new File(dir, nombreClase + ".java");

            try (FileWriter writer = new FileWriter(archivo)) {

                // 🔹 Package
                writer.write("package " + paquete + ";\n\n");

                System.out.println("Creado: " + archivo.getPath());

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static String obtenerGrupo(String tema) {

        switch (tema) {

            // 🔹 Básicos
            case "Swing":
            case "JFrame":
            case "JPanel":
            case "JComponent":
            case "JLayeredPane":
            case "JDesktopPane":
            case "JRootPane":
                return "basicos";

            // 🔹 Controles
            case "JButton":
            case "JLabel":
            case "JTextField":
            case "JTextArea":
            case "JPasswordField":
            case "JCheckBox":
            case "JRadioButton":
            case "JComboBox":
            case "JToggleButton":
            case "JSpinner":
            case "JSlider":
                return "controles";

            // 🔹 Contenedores
            case "JScrollPane":
            case "JSplitPane":
            case "JTabbedPane":
            case "JViewport":
                return "contenedores";

            // 🔹 Menús
            case "JMenu":
            case "JPopupMenu":
            case "JCheckBoxMenuItem":
            case "JSeparator":
            case "JToolBar":
                return "menus";

            // 🔹 Avanzados
            case "JTable":
            case "JTree":
            case "JList":
            case "JEditorPane":
            case "JTextPane":
                return "avanzados";

            // 🔹 Utilidades
            case "JFileChooser":
            case "JOptionPane":
            case "JColorChooser":
            case "JProgressBar":
            case "JScrollBar":
            case "ToolTip":
            case "Icono":
            case "JAR":
                return "utilidades";

            // 🔹 Otros
            default:
                return "otros";
        }
    }
}