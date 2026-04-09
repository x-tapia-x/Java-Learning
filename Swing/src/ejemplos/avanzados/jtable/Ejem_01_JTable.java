package ejemplos.avanzados.jtable;

import javax.swing.*;    

public class Ejem_01_JTable {    
    JFrame frame;    

    Ejem_01_JTable() {    
        frame = new JFrame("Ejemplo Básico de JTable");    

        // Datos de la tabla: ID de estudiante, nombre y calificación
        String data[][] = { {"001", "Carlos", "85"},    
                            {"002", "Marta", "90"},    
                            {"003", "Luis", "78"},    
                            {"004", "Ana", "88"}};    

        // Nombres de las columnas
        String columnas[] = {"ID", "Nombre", "Calificación"};         

        // Creación de JTable
        JTable tabla = new JTable(data, columnas);    
        JScrollPane sp = new JScrollPane(tabla);    
        frame.add(sp);          
        frame.setSize(400, 300);    
        frame.setVisible(true);    
    }     

    public static void main(String[] args) {    
        new Ejem_01_JTable();    
    }    
}
