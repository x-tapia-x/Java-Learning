package ejemplos.avanzados.jtable;

import javax.swing.*;    
import javax.swing.event.*;    

public class Ejem_02_JTable {    
    JFrame frame;    
    JTable tabla;    
    JLabel etiqueta;    

    Ejem_02_JTable() {    
        frame = new JFrame("JTable con ListSelectionListener");    

        // Datos de la tabla: ID de producto, nombre y precio
        String data[][] = { {"P001", "Laptop", "850"},    
                            {"P002", "Teléfono", "500"},    
                            {"P003", "Teclado", "20"},    
                            {"P004", "Monitor", "150"}};    

        // Nombres de las columnas
        String columnas[] = {"ID Producto", "Nombre", "Precio"};         

        // Creación de JTable
        tabla = new JTable(data, columnas);    
        JScrollPane sp = new JScrollPane(tabla);    
        frame.add(sp);          

        // Crear JLabel para mostrar la selección
        etiqueta = new JLabel("Selecciona un producto");
        etiqueta.setBounds(30, 230, 300, 30);
        frame.add(etiqueta);

        // Habilitar la selección de celdas y añadir un ListSelectionListener
        ListSelectionModel seleccion = tabla.getSelectionModel();
        seleccion.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        seleccion.addListSelectionListener(new ListSelectionListener() {    
            public void valueChanged(ListSelectionEvent e) {    
                // Verificar si la selección está ajustada
                if (!e.getValueIsAdjusting()) {
                    int filaSeleccionada = tabla.getSelectedRow();
                    if (filaSeleccionada != -1) {
                        String producto = (String) tabla.getValueAt(filaSeleccionada, 1);
                        String precio = (String) tabla.getValueAt(filaSeleccionada, 2);
                        etiqueta.setText("Producto: " + producto + ", Precio: $" + precio);
                    }
                }
            }    
        });

        frame.setLayout(null);
        frame.setSize(400, 300);    
        frame.setVisible(true);    
    }    

    public static void main(String[] args) {    
        new Ejem_02_JTable();    
    }    
}