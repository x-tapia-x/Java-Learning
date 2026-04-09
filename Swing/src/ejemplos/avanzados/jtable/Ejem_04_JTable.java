package ejemplos.avanzados.jtable;

import javax.swing.*;    
import javax.swing.table.DefaultTableModel;    
import java.awt.event.*;    

public class Ejem_04_JTable {    
    JFrame frame;    
    JTable tabla;    
    DefaultTableModel modelo;    

    Ejem_04_JTable() {    
        frame = new JFrame("Tabla Dinámica");    

        modelo = new DefaultTableModel();    
        modelo.addColumn("ID");    
        modelo.addColumn("Nombre");    
        modelo.addColumn("Edad");    

        tabla = new JTable(modelo);    
        JScrollPane sp = new JScrollPane(tabla);    
        frame.add(sp);          

        // Panel para añadir nuevas filas
        JPanel panel = new JPanel();    
        JTextField idField = new JTextField(5);    
        JTextField nombreField = new JTextField(10);    
        JTextField edadField = new JTextField(5);    
        JButton btnAgregar = new JButton("Agregar");    
        JButton btnEliminar = new JButton("Eliminar");    

        panel.add(new JLabel("ID:"));    
        panel.add(idField);    
        panel.add

(new JLabel("Nombre:"));    
        panel.add(nombreField);    
        panel.add(new JLabel("Edad:"));    
        panel.add(edadField);    
        panel.add(btnAgregar);    
        panel.add(btnEliminar);    
        frame.add(panel, "South");    

        // Acción para agregar una nueva fila
        btnAgregar.addActionListener(new ActionListener() {    
            public void actionPerformed(ActionEvent e) {    
                String[] nuevaFila = { idField.getText(), nombreField.getText(), edadField.getText() };    
                modelo.addRow(nuevaFila);    
            }    
        });    

        // Acción para eliminar una fila seleccionada
        btnEliminar.addActionListener(new ActionListener() {    
            public void actionPerformed(ActionEvent e) {    
                int filaSeleccionada = tabla.getSelectedRow();    
                if (filaSeleccionada >= 0) {    
                    modelo.removeRow(filaSeleccionada);    
                } else {    
                    JOptionPane.showMessageDialog(frame, "Por favor selecciona una fila para eliminar.");    
                }    
            }    
        });    

        frame.setSize(600, 400);    
        frame.setVisible(true);    
    }    

    public static void main(String[] args) {    
        new Ejem_04_JTable();    
    }    
}