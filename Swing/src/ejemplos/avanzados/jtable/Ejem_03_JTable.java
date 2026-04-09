package ejemplos.avanzados.jtable;

import javax.swing.*;    
import javax.swing.table.*;    

public class Ejem_03_JTable {    
    JFrame frame;    

    Ejem_03_JTable() {    
        frame = new JFrame("Ejemplo de Tabla de Productos");    

        String data[][] = { {"001", "Laptop", "2", "750"},    
                            {"002", "Teléfono", "5", "300"},    
                            {"003", "Teclado", "10", "25"} };    

        String columnas[] = {"ID", "Producto", "Cantidad", "Precio Unitario", "Total"};         

        DefaultTableModel modelo = new DefaultTableModel(data, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column != 4; // La columna "Total" no es editable
            }

            @Override
            public void setValueAt(Object value, int row, int column) {
                super.setValueAt(value, row, column);
                // Recalcula el total cuando se cambia la cantidad o el precio unitario
                if (column == 2 || column == 3) {
                    int cantidad = Integer.parseInt((String) getValueAt(row, 2));
                    int precioUnitario = Integer.parseInt((String) getValueAt(row, 3));
                    setValueAt(String.valueOf(cantidad * precioUnitario), row, 4);
                }
            }
        };

        JTable tabla = new JTable(modelo);    
        JScrollPane sp = new JScrollPane(tabla);    
        frame.add(sp);          
        frame.setSize(500, 300);    
        frame.setVisible(true);    
    }     

    public static void main(String[] args) {    
        new Ejem_03_JTable();    
    }    
}
