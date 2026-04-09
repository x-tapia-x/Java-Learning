package ejemplos.avanzados.jtree;

import javax.swing.*;  
import javax.swing.tree.DefaultMutableTreeNode;  

public class Ejem_01_JTree {  
    JFrame frame;  

    Ejem_01_JTree() {  
        frame = new JFrame();   

        // Crear el nodo raíz
        DefaultMutableTreeNode estilo = new DefaultMutableTreeNode("Estilo");  

        // Crear nodos principales
        DefaultMutableTreeNode color = new DefaultMutableTreeNode("Color");  
        DefaultMutableTreeNode fuente = new DefaultMutableTreeNode("Fuente");  

        // Añadir los nodos principales al nodo raíz
        estilo.add(color);  
        estilo.add(fuente);  

        // Crear nodos hijos
        DefaultMutableTreeNode rojo = new DefaultMutableTreeNode("Rojo");  
        DefaultMutableTreeNode azul = new DefaultMutableTreeNode("Azul");  
        DefaultMutableTreeNode negro = new DefaultMutableTreeNode("Negro");  
        DefaultMutableTreeNode verde = new DefaultMutableTreeNode("Verde");  

        // Añadir nodos hijos a "Color"
        color.add(rojo);  
        color.add(azul);  
        color.add(negro);  
        color.add(verde);  

        // Crear el árbol con el nodo raíz
        JTree arbol = new JTree(estilo);  

        // Añadir el árbol al JFrame
        frame.add(arbol);  

        // Configurar el JFrame
        frame.setSize(300, 300);  
        frame.setVisible(true);  
    }  

    public static void main(String[] args) {  
        new Ejem_01_JTree();  
    }  
} 