package ejemplos.avanzados.jtable;

import javax.swing.*;    
import javax.swing.table.*;    
import javax.swing.event.*;    

public class Ejem_05_JTable {    
    JFrame frame;    
    JTable tabla;    
    TableRowSorter<TableModel> sorter;    

    Ejem_05_JTable() {    
        frame = new JFrame("Tabla con Filtrado");    

        String data[][] = { {"101", "Amit", "670000"},    
                            {"102", "Jai", "780000"},    
                            {"103", "Sachin", "700000"} };    

        String columnas[] = {"ID", "Nombre", "Salario"};         

        DefaultTableModel modelo = new DefaultTableModel(data, columnas);    
        tabla = new JTable(modelo);    

        // Habilitar la funcionalidad de filtrado
        sorter = new TableRowSorter<>(modelo);    
        tabla.setRowSorter(sorter);    

        JScrollPane sp = new JScrollPane(tabla);    
        frame.add(sp);    

        // Campo de texto para filtrar
        JTextField filtroField = new JTextField(15);    
        filtroField.setBounds(30, 10, 200, 30);    
        frame.add(filtroField, "North");    

        filtroField.getDocument().addDocumentListener(new DocumentListener() {    
            public void insertUpdate(DocumentEvent e) { filtro(); }    
            public void removeUpdate(DocumentEvent e) { filtro(); }    
            public void changedUpdate(DocumentEvent e) { filtro(); }    

            public void filtro() {    
                String texto = filtroField.getText();    
                if (texto.trim().length() == 0) {    
                    sorter.setRowFilter(null);    
                } else {    
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto));    
                }    
            }    
        });    

        frame.setSize(400, 400);    
        frame.setVisible(true);    
    }    

    public static void main(String[] args) {    
        new Ejem_05_JTable();    
    }    
}