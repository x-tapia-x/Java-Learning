package ejemplos.avanzados.jtree;

import javax.swing.*;  
import javax.swing.tree.DefaultMutableTreeNode;  
import javax.swing.event.*;  

public class Ejem_03_JTree {  
    JFrame frame;  
    JLabel etiqueta;  

    Ejem_03_JTree() {  
        frame = new JFrame();   

        // Crear nodo raíz
        DefaultMutableTreeNode nodoRaiz = new DefaultMutableTreeNode("Raíz");  

        // Crear nodos hijos
        DefaultMutableTreeNode nodoA = new DefaultMutableTreeNode("A");  
        DefaultMutableTreeNode nodoB = new DefaultMutableTreeNode("B");  
        DefaultMutableTreeNode nodoC = new DefaultMutableTreeNode("C");  

        nodoRaiz.add(nodoA);  
        nodoRaiz.add(nodoB);  
        nodoRaiz.add(nodoC);  

        // Crear el árbol con el nodo raíz
        JTree arbol = new JTree(nodoRaiz);  
        arbol.setBounds(50, 50, 150, 200);  

        // Crear una etiqueta para mostrar el nodo seleccionado
        etiqueta = new JLabel();  
        etiqueta.setBounds(220, 100, 200, 30);  

        // Añadir un listener de selección
        arbol.addTreeSelectionListener(new TreeSelectionListener() {  
            public void valueChanged(TreeSelectionEvent e) {  
                DefaultMutableTreeNode nodoSeleccionado = (DefaultMutableTreeNode) arbol.getLastSelectedPathComponent();  
                if (nodoSeleccionado != null) {
                    etiqueta.setText("Nodo seleccionado: " + nodoSeleccionado.getUserObject().toString());  
                }  
            }  
        });  

        // Añadir componentes al JFrame
        frame.add(arbol);  
        frame.add(etiqueta);  

        // Configurar el JFrame
        frame.setSize(400, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {


        new Ejem_03_JTree();  
    }  
}  
