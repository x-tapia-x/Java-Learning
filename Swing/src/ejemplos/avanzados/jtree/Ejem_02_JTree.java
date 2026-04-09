package ejemplos.avanzados.jtree;

import javax.swing.*;  
import javax.swing.tree.DefaultMutableTreeNode;  
import javax.swing.tree.DefaultTreeModel;  
import java.awt.event.*;  

public class Ejem_02_JTree {  
    JFrame frame;  
    DefaultMutableTreeNode nodoRaiz;  
    DefaultTreeModel modeloArbol;  
    JTree arbol;  
    JTextField campoTexto;  

    Ejem_02_JTree() {  
        frame = new JFrame();   

        // Crear el nodo raíz y el modelo del árbol
        nodoRaiz = new DefaultMutableTreeNode("Opciones");  
        modeloArbol = new DefaultTreeModel(nodoRaiz);  

        // Crear el árbol con el modelo
        arbol = new JTree(modeloArbol);  
        arbol.setBounds(50, 50, 200, 300);  

        // Crear campo de texto y botón para agregar nodos
        campoTexto = new JTextField();  
        campoTexto.setBounds(270, 50, 100, 30);  
        JButton botonAgregar = new JButton("Agregar Nodo");  
        botonAgregar.setBounds(270, 100, 150, 30);  

        // Acción para agregar nodos
        botonAgregar.addActionListener(new ActionListener() {  
            public void actionPerformed(ActionEvent e) {  
                String texto = campoTexto.getText();  
                if (!texto.isEmpty()) {
                    DefaultMutableTreeNode nodoNuevo = new DefaultMutableTreeNode(texto);  
                    nodoRaiz.add(nodoNuevo);  
                    modeloArbol.reload();  // Actualizar el modelo
                }  
            }  
        });  

        // Añadir componentes al JFrame
        frame.add(campoTexto);  
        frame.add(botonAgregar);  
        frame.add(arbol);  

        // Configurar el JFrame
        frame.setSize(500, 400);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_02_JTree();  
    }  
}  